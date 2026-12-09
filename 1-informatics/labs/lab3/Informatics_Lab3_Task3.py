# Author = Avilova Arina Andreevna
# Group = P3130
# Date = 23.10.2025


import re

def change_adj_padeji(text, word_num):
    adj = re.findall(r'\b[а-яё]+(?:ый|ий|ой|ая|яя|ое|ее|ие|ые|ие|ого|его|ому|ему|ым|им|ом|ем|ой|ей|ую|юю|ыми|ими|ых|их|ью|ью|ейше|ейше|ейшие|ейшие|ейших|ейшими|айше|айшие|айших|айшими)\b', text, re.IGNORECASE)
    base_adj = []
    bases = []
    
    for ad in adj:
        base = re.sub(r'(ый|ий|ой|ая|яя|ое|ее|ие|ые|ие|ого|его|ому|ему|ым|им|ом|ем|ой|ей|ую|юю|ыми|ими|ых|их|ью|ью|ейше|ейше|ейшие|ейшие|ейших|ейшими|айше|айшие|айших|айшими)$', '', ad.lower())
        if len(base) > 0:
            base_adj.append(base)
    
    for i in base_adj: #frequency of bases
        bases.append((i, base_adj.count(i)))
    if len(bases)>0:
        target_base = max(bases, key=lambda x: x[1])[0] #the most frequent base
    else:
        return text
    
    target_adjectives = [] #all adj with target base

    for x in adj:
        base_x = re.sub(r'(ый|ий|ой|ая|яя|ое|ее|ие|ые|ие|ого|его|ому|ему|ым|им|ом|ем|ой|ей|ую|юю|ыми|ими|ых|их|ью|ью|ейше|ейше|ейшие|ейшие|ейших|ейшими|айше|айшие|айших|айшими)$', '', x.lower())
        if base_x == target_base:
            target_adjectives.append(x)
    if len(target_adjectives)<word_num:
        return 'Нет столько повторящихся прилагательных в введенном тексте'
    
    if word_num - 1 >= len(target_adjectives):
        return text
    if len(target_adjectives)<word_num:
        return 
    target_adjective = target_adjectives[word_num - 1] #targ adj
    
    ending = find_ending(target_adjective) #ending of targ adj
   
    pattern = r'\b(' + re.escape(target_base) + r')(?:ый|ий|ой|ая|яя|ое|ее|ие|ые|ие|ого|его|ому|ему|ым|им|ом|ем|ой|ей|ую|юю|ыми|ими|ых|их|ью|ью|ейше|ейше|ейшие|ейшие|ейших|ейшими|айше|айшие|айших|айшими)\b'
    
    def replacer(match):
        base = match.group(1)
        if match.group(0)[0].isupper():
            return base.title() + ending
        else:
            return base + ending
    
    new_text = re.sub(pattern, replacer, text, flags=re.IGNORECASE)
    return new_text

def find_ending(adjective):
    pattern = r'^(.*?)(ый|ий|ой|ая|яя|ое|ее|ие|ые|ие|ого|его|ому|ему|ым|им|ом|ем|ой|ей|ую|юю|ыми|ими|ых|их|ью|ью|ейше|ейше|ейшие|ейшие|ейших|ейшими|айше|айшие|айших|айшими)$'
    match = re.match(pattern, adjective.lower())
    if match:
        ending = match.group(2) 
        return ending
    return ''

a=input('Введите текст: ')
num = int(input('Введите номер: '))
print(change_adj_padeji(a, num))
'''

def test1():
    return change_adj_padeji('Футбольный клуб "Реал Мадрид" является 15-кратным обладателем главного футбольного европейского трофея - Лиги Чемпионов. Данный Турнир организован Союзом европейских футбольных ассоциаций (УЕФА). Идея о континентальном футбольном турнире пришла к журналисту Габриэлю Ано в 1955 году.', 2) =='Футбольного клуб "Реал Мадрид" является 15-кратным обладателем главного футбольного европейского трофея - Лиги Чемпионов. Данный Турнир организован Союзом европейских футбольного ассоциаций (УЕФА). Идея о континентальном футбольного турнире пришла к журналисту Габриэлю Ано в 1955 году.'
def test2():
    return change_adj_padeji('красивый красивому красивейший красивые', 1) == 'красивый красивый красивейший красивый'
def test3():
    return change_adj_padeji('злой человек, злая собака, злое существо', 4) == 'Нет столько повторящихся прилагательных в введенном тексте'
def test4():
    return change_adj_padeji('злой, красивый, холодный', 1) == 'злой, красивый, холодный'
def test5():
    return change_adj_padeji('я уже не знаю, какие тесты сюда писать. бебебебе. Горячий кофе, горячее какао, горяченный суп', 2)=='я уже не знаю, какие тесты сюда писать. бебебебе. Горячее кофе, горячее какао, горяченный суп'
def test6():
    return change_adj_padeji('море море море', 2)=='море море море'
print(test1())
print(test2())
print(test3())
print(test4())
print(test5())
print(test6())'''