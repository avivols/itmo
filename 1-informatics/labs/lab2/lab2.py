def decode(x):
    if len(x)!=7 or not all(c in '01' for c in x):
        return "Ошибка: нужны 7 бит (0, 1)"
    r1, r2, i1, r3, i2, i3, i4 = map(int, x)
    s1 = (r1+i1+i2+i4)%2
    s2 = (r2+i1+i3+i4)%2
    s3 = (r3+i2+i3+i4)%2

    err=conv(str(s1)+str(s2)+str(s3))

    if err > 0:
        bits = list(map(int, x))
        bits[err-1]=1-bits[err-1]
        i1, i2, i3, i4 = bits[2], bits[4], bits[5], bits[6]

    inf_bits = str(i1)+str(i2)+str(i3)+str(i4)
    return "Информационные биты: " + inf_bits + ", Ошибка в бите: " + str(err)
def conv(x):
    if x == '000': return 0
    elif x=='001': return 4
    elif x=='010': return 2
    elif x=='011': return 6
    elif x=='100': return 1
    elif x=='101': return 5
    elif x=='110': return 3
    elif x=='111': return 7

a=input('Введите последовательность из 7 цифр "0" и "1": ')
print(decode(a))

