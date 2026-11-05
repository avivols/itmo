import numpy as np
import matplotlib.pyplot as plt

def iterate_a_c(a, n_iter=10):
    """
    Выполняет итерации для заданного a.
    Возвращает массивы a_n и c_n длины n_iter+1.
    """
    a_vals = [a]
    c_vals = [a - 1]
    
    for _ in range(n_iter):
        a_n = a_vals[-1]
        c_n = c_vals[-1]
        a_next = a_n - (a_n * c_n) / 2.0
        c_next = (c_n**2 * (c_n - 3)) / 4.0
        a_vals.append(a_next)
        c_vals.append(c_next)
    return np.array(a_vals), np.array(c_vals)

# Примеры значений a
a_list = [0.5, 1.5, 2]
n_iter = 10

plt.figure(figsize=(12, 5))

# График a_n
plt.subplot(1, 2, 1)
for a in a_list:
    a_vals, c_vals = iterate_a_c(a, n_iter)
    n_vals = np.arange(len(a_vals))
    plt.plot(n_vals, a_vals, 'o-', label=f'a={a}, √a={np.sqrt(a):.3f}')
    plt.axhline(np.sqrt(a), linestyle='--', color=plt.gca().lines[-1].get_color())
plt.title('Сходимость $a_n$ к $\\sqrt{a}$')
plt.xlabel('n')
plt.ylabel('$a_n$')
plt.legend()
plt.grid(True)

# График |c_n|
plt.subplot(1, 2, 2)
for a in a_list:
    a_vals, c_vals = iterate_a_c(a, n_iter)
    n_vals = np.arange(len(c_vals))
    plt.plot(n_vals, np.abs(c_vals), 'o-', label=f'a={a}')
plt.title('Сходимость $|c_n|$ к 0')
plt.xlabel('n')
plt.ylabel('$|c_n|$')
plt.yscale('log')  # логарифмическая шкала для наглядности быстрой сходимости
plt.legend()
plt.grid(True)

plt.tight_layout()
plt.show()