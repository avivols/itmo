
def tokenize_hcl(content):
    tokens = []
    i = 0
    length = len(content)
    while i < length:
        char = content[i]
        if char in ' \t\r': #skip tab and space
            i += 1
            continue
        if char == '\n': #newline
            tokens.append(('NEWLINE', '\n'))
            i += 1
            continue
        if char == '"': #double quotes
            i += 1
            start = i
            while i < length and content[i] != '"':
                i += 1
            tokens.append(('STRING', content[start:i]))
            i += 1
            continue
        if char.isalpha() or char == '_': #names
            start = i
            while i < length and (content[i].isalnum() or content[i] in '_-'):
                i += 1
            tokens.append(('IDENT', content[start:i]))
            continue
        if char.isdigit() or char == '.': #num, date, time
            start = i
            while i < length and (content[i].isdigit() or content[i] in '.:-'):
                i += 1
            tokens.append(('VALUE', content[start:i]))
            continue
        if char in '={}[],': #spec symbols
            tokens.append(('SYMBOL', char))
            i += 1
            continue
        #skip everything else
        i += 1
    return tokens

#PARSER
def parse_schedule(tokens):
    pos = 0
    result = []
    
    #"schedule = ["
    if pos >= len(tokens) or tokens[pos] != ('IDENT', 'schedule'):
        return result, pos
    pos += 1
    if pos >= len(tokens) or tokens[pos] != ('SYMBOL', '='):
        return result, pos
    pos += 1
    if pos >= len(tokens) or tokens[pos] != ('SYMBOL', '['):
        return result, pos
    pos += 1
    result.append('[Schedule]')
    #parse days
    day_num = 1
    while pos < len(tokens) and tokens[pos] != ('SYMBOL', ']'):
        if tokens[pos] == ('SYMBOL', '{'):
            day_result, new_pos = parse_day(tokens, pos, day_num)
            result.extend(day_result)
            pos = new_pos
            day_num += 1
            #skip comma
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', ','):
                pos += 1
        else:
            pos += 1
    #skip ]
    if pos < len(tokens) and tokens[pos] == ('SYMBOL', ']'):
        pos += 1
    return result, pos

def parse_day(tokens, start_pos, day_num):
    #prse one day
    pos = start_pos + 1  #skip "{"
    result = []
    result.append(f'\n[Day_{day_num}]')
    while pos < len(tokens) and tokens[pos] != ('SYMBOL', '}'):
        if tokens[pos][0] == 'IDENT':
            field_name = tokens[pos][1]
            pos += 1
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', '='):
                pos += 1
                if field_name == 'date':
                    if pos < len(tokens) and tokens[pos][0] == 'STRING':
                        date_value = tokens[pos][1]
                        result.append(f'date = "{date_value}"')
                        pos += 1
                elif field_name == 'day_of_week':
                    if pos < len(tokens) and tokens[pos][0] == 'STRING':
                        dow_value = tokens[pos][1]
                        result.append(f'day_of_week = "{dow_value}"')
                        pos += 1
                elif field_name == 'classes':
                    if pos < len(tokens) and tokens[pos] == ('SYMBOL', '['):
                        classes_result, new_pos = parse_classes(tokens, pos, day_num)
                        result.extend(classes_result)
                        pos = new_pos
            else:
                pos -= 1  #go back
        else:
            pos += 1
    #skip "}"
    if pos < len(tokens) and tokens[pos] == ('SYMBOL', '}'):
        pos += 1
    return result, pos

def parse_classes(tokens, start_pos, day_num):
    #parse classes
    pos = start_pos + 1  #skip "["
    result = []
    class_num = 1
    while pos < len(tokens) and tokens[pos] != ('SYMBOL', ']'):
        if tokens[pos] == ('SYMBOL', '{'):
            class_result, new_pos = parse_class(tokens, pos, day_num, class_num)
            result.extend(class_result)
            pos = new_pos
            class_num += 1
            #skip comma
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', ','):
                pos += 1
        else:
            pos += 1
    #skip "]"
    if pos < len(tokens) and tokens[pos] == ('SYMBOL', ']'):
        pos += 1
    return result, pos

def parse_class(tokens, start_pos, day_num, class_num):
    #prse one class
    pos = start_pos + 1  #skip "{"
    result = []
    result.append(f'\n[Day_{day_num}_Class_{class_num}]')
    #expected info
    while pos < len(tokens) and tokens[pos] != ('SYMBOL', '}'):
        if tokens[pos][0] == 'IDENT':
            field_name = tokens[pos][1]
            pos += 1
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', '='):
                pos += 1
                if pos < len(tokens) and tokens[pos][0] == 'STRING':
                    field_value = tokens[pos][1]
                    result.append(f'{field_name} = "{field_value}"')
                    pos += 1
            else:
                pos -= 1
        else:
            pos += 1
    
    #skip "}"
    if pos < len(tokens) and tokens[pos] == ('SYMBOL', '}'):
        pos += 1
    return result, pos


def convert_hcl_to_ini(hcl_text):
    #hcl to ini
    tokens = tokenize_hcl(hcl_text)
    result_lines, _ = parse_schedule(tokens)
    return '\n'.join(result_lines)


def read_hcl_file(filename):
    #read file
    try:
        with open(filename, 'r', encoding='utf-8') as f:
            return f.read()
    except:
        try:
            with open(filename, 'r') as f:
                return f.read()
        except Exception as e:
            print(f"Ошибка чтения файла: {e}")
            return ""
        


def main():
    input_file = "/Users/orina/Desktop/итмо/информатика/лабы/ЛР№4/schedule.hcl"
    hcl_content = read_hcl_file(input_file)
    if not hcl_content:
        print(f"Файл {input_file} не найден")
        print("Создайте файл с расписанием")
        return
    #convert hcl to ini
    ini_result = convert_hcl_to_ini(hcl_content)
    print(ini_result)
    #save in ini
    output_file = "/Users/orina/Desktop/итмо/информатика/лабы/ЛР№4/schedule.ini"
    try:
        with open(output_file, 'w', encoding='utf-8') as f:
            f.write(ini_result)  
    except Exception as e:
        print(f"\nНе удалось сохранить результат: {e}")

if __name__ == "__main__":
   main()