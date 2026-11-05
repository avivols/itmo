# Author = Avilova Arina Andreevna
# Group = P3130
# Date = 23.10.2025

import re

def fsvw(text):
    vowels = 'аеёиоуыэюя'
    words = re.findall(r'\b[а-яё]+(?:-[а-яё]+)*\b', text.lower())
    svw = []
    for word in words:
        fv = set()
        for char in word:
            if char in vowels:
                fv.add(char)
        if len(fv)==1:
            svw.append(word)
    return svw

def sorting(words):
    return sorted(words, key = lambda x: (len(x), x))

def main(x):
    words = fsvw(x)
    sorted_words = sorting(words)
    return sorted_words

a=input('Введите текст: ')
res=main(a)
for i in res:
    print(i)
'''
#ТЕСТЫ
def test1():
    return main('Классное слово - обороноспособность, которое должно идти после слов: трава и молоко.') == ['и', 'идти', 'слов', 'слово', 'трава', 'должно', 'молоко', 'обороноспособность']
def test2():
    return main('Сон стол парта вода окно метро') == ['сон', 'окно', 'стол', 'парта']
def test3():
    return main('Сидим с бобром за столом') == ['за', 'сидим', 'бобром', 'столом']
def test4():
    return main('Добро пожаловать в самый обычный лес') == ['лес', 'добро']
def test5():
    return main('Немного хвои, в меру грибов, ягод') == []
print(test1())
print(test2())
print(test3())
print(test4())
print(test5())
'''