# Author = Avilova Arina Andreevna
# Group = P3130
# Date = 23.10.2025

import re

def replace_time(text):
    #pattern = r'\b(?:[01][0-9]|2[0-3]):[0-5][0-9](?::[0-5][0-9])?\b'
    #pattern = r'(?<!\S)(?:[01][0-9]|2[0-3]):[0-5][0-9](?::[0-5][0-9])?(?![:0-9])'
    pattern = r'(?<!\S)(?:[01][0-9]|2[0-3]):[0-5][0-9](?::[0-5][0-9])?(?!\S)'
    return re.sub(pattern, '(TBD)', text)

#a=input('Введите текст: ')
#print(replace_time(a))


#ТЕСТЫ
def test1():
    return replace_time('Мои занятия начинаются в 09:50 и заканчиваются в 21:00') == 'Мои занятия начинаются в (TBD) и заканчиваются в (TBD)'
def test2():
    return replace_time('Пара начинается в 09:50, но он сказал приходить к 10:00') == 'Пара начинается в (TBD), но он сказал приходить к (TBD)'
def test3():
    return replace_time('Мои пары заканчиваются в 18:40, значит, примерно в 19:45:00 я буду дома') == 'Мои пары заканчиваются в (TBD), значит, примерно в (TBD) я буду дома'
def test4():
    return replace_time('У моих соседей играла музыка с 21:00 до 10:00') == 'У моих соседей играла музыка с (TBD) до (TBD)'
def test5():
    return replace_time('Аудиокнига длится 21:10:34') == 'Аудиокнига длится (TBD)'
def test6():
    return replace_time('15:00:55:55:55:55:55:55:55:55:55:55') =='15:00:55:55:55:55:55:55:55:55:55:55'
def test7():
    return replace_time('12:23:34а')=='12:23:34а'
def test8():
    return replace_time('00:00:000')=='00:00:000'

print(test1())
print(test2())
print(test3())
print(test4())
print(test5())
print(test6())
print(test7())
print(test8())

