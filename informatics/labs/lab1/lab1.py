
def to_decimal(x, base):
    s=0
    if base<=36:
        s=int(str(x), base)
    else:
        st=str(x)[::-1]
        for i in range(0, len(st)):
            s+=int(st[i])*(base**i)

    return s

def to_symm(x, base):
    res=''
    if x==0: return '0'
    d = []
    num = x
    max_d = base//2

    while num!=0:
        ost = num % base
        if ost > max_d:
            ost -= base
            num += base
        if ost>=0:
            d.append(str(ost))
        else:
            d.append('{^'+str(abs(ost))+'}')
        num//=base
    
    d=d[::-1]
    for i in d:
        res = res + i
    return res

c=int(input('Введите основание системы счисления: '))
a=int(input('Введите число в заданной система счисления: '))
b=int(input('Введите основание симметричной системы счисления: '))
print(to_symm(to_decimal(a, c), b))

