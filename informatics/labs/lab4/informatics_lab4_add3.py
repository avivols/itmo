# Author = Avilova Arina Andreevna
# Group = P3130
# Date = 17.12.2025

def tokenize_hcl(content):
    tokens = []
    i = 0
    length = len(content)
    while i < length:
        char = content[i]
        if char in ' \t\r':
            i += 1
            continue
        if char == '\n':
            tokens.append(('NEWLINE', '\n'))
            i += 1
            continue
        if char == '"':
            i += 1
            start = i
            while i < length and content[i] != '"':
                i += 1
            tokens.append(('STRING', content[start:i]))
            i += 1
            continue
        if char.isalpha() or char == '_':
            start = i
            while i < length and (content[i].isalnum() or content[i] in '_-'):
                i += 1
            tokens.append(('IDENT', content[start:i]))
            continue
        if char.isdigit() or char == '.':
            start = i
            while i < length and (content[i].isdigit() or content[i] in '.:-'):
                i += 1
            tokens.append(('VALUE', content[start:i]))
            continue
        if char in '={}[],':
            tokens.append(('SYMBOL', char))
            i += 1
            continue
        i += 1
    return tokens


def parse_schedule(tokens):
    pos = 0
    if pos >= len(tokens) or tokens[pos] != ('IDENT', 'schedule'):
        return None, pos
    pos += 1
    if pos >= len(tokens) or tokens[pos] != ('SYMBOL', '='):
        return None, pos
    pos += 1
    if pos >= len(tokens) or tokens[pos] != ('SYMBOL', '['):
        return None, pos
    pos += 1

    days = []
    while pos < len(tokens) and tokens[pos] != ('SYMBOL', ']'):
        if tokens[pos] == ('SYMBOL', '{'):
            day, new_pos = parse_day(tokens, pos)
            if day is not None:
                days.append(day)
            pos = new_pos
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', ','):
                pos += 1
        else:
            pos += 1
    if pos < len(tokens) and tokens[pos] == ('SYMBOL', ']'):
        pos += 1

    return {"days": days}, pos


def parse_day(tokens, start_pos):
    pos = start_pos + 1
    day = {"date": None, "day_of_week": None, "classes": []}

    while pos < len(tokens) and tokens[pos] != ('SYMBOL', '}'):
        if tokens[pos][0] == 'IDENT':
            field_name = tokens[pos][1]
            pos += 1
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', '='):
                pos += 1
                if field_name == 'date' and pos < len(tokens) and tokens[pos][0] == 'STRING':
                    day["date"] = tokens[pos][1]
                    pos += 1
                elif field_name == 'day_of_week' and pos < len(tokens) and tokens[pos][0] == 'STRING':
                    day["day_of_week"] = tokens[pos][1]
                    pos += 1
                elif field_name == 'classes' and pos < len(tokens) and tokens[pos] == ('SYMBOL', '['):
                    classes, new_pos = parse_classes(tokens, pos)
                    day["classes"] = classes
                    pos = new_pos
                else:
                    if pos < len(tokens) and tokens[pos][0] in ('STRING', 'VALUE'):
                        pos += 1
        else:
            pos += 1

    if pos < len(tokens) and tokens[pos] == ('SYMBOL', '}'):
        pos += 1
    return day, pos


def parse_classes(tokens, start_pos):
    pos = start_pos + 1
    classes = []

    while pos < len(tokens) and tokens[pos] != ('SYMBOL', ']'):
        if tokens[pos] == ('SYMBOL', '{'):
            cls, new_pos = parse_class(tokens, pos)
            if cls is not None:
                classes.append(cls)
            pos = new_pos
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', ','):
                pos += 1
        else:
            pos += 1

    if pos < len(tokens) and tokens[pos] == ('SYMBOL', ']'):
        pos += 1
    return classes, pos


def parse_class(tokens, start_pos):
    pos = start_pos + 1
    cls = {}

    while pos < len(tokens) and tokens[pos] != ('SYMBOL', '}'):
        if tokens[pos][0] == 'IDENT':
            field_name = tokens[pos][1]
            pos += 1
            if pos < len(tokens) and tokens[pos] == ('SYMBOL', '='):
                pos += 1
                if pos < len(tokens) and tokens[pos][0] == 'STRING':
                    cls[field_name] = tokens[pos][1]
                    pos += 1
                elif pos < len(tokens) and tokens[pos][0] == 'VALUE':
                    cls[field_name] = tokens[pos][1]
                    pos += 1
        else:
            pos += 1

    if pos < len(tokens) and tokens[pos] == ('SYMBOL', '}'):
        pos += 1
    return cls, pos


#schedule to xml
def schedule_to_xml(schedule):
    if not schedule or not schedule.get("days"):
        return "<Schedule />\n"

    lines = ["<Schedule>"]

    for i, day in enumerate(schedule["days"], 1):
        lines.append(f'  <Day number="{i}">')
        if day.get("date") is not None:
            lines.append(f"    <date>{day['date']}</date>")
        if day.get("day_of_week") is not None:
            lines.append(f"    <day_of_week>{day['day_of_week']}</day_of_week>")

        if day.get("classes"):
            for j, cls in enumerate(day["classes"], 1):
                lines.append(f'    <Class number="{j}">')
                for key, value in cls.items():
                    lines.append(f"      <{key}>{value}</{key}>")
                lines.append("    </Class>")
        lines.append("  </Day>")

    lines.append("</Schedule>")
    return "\n".join(lines) + "\n"


def convert_hcl_to_xml(hcl_text):
    tokens = tokenize_hcl(hcl_text)
    schedule_obj, _ = parse_schedule(tokens)
    return schedule_to_xml(schedule_obj)


def read_hcl_file(filename):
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
    input_file = "/Users/orina/Desktop/itmo/informatics/labs/lab4/schedule.hcl"
    hcl_content = read_hcl_file(input_file)
    if not hcl_content:
        print(f"Файл {input_file} не найден")
        print("Создайте файл с расписанием")
        return

    xml_result = convert_hcl_to_xml(hcl_content)
    print(xml_result)

    output_file = "/Users/orina/Desktop/itmo/informatics/labs/lab4/schedule_add3.xml"
    try:
        with open(output_file, 'w', encoding='utf-8') as f:
            f.write(xml_result)
    except Exception as e:
        print(f"\nНе удалось сохранить XML {e}")


if __name__ == "__main__":
    main()