import numpy as np
import matplotlib.pyplot as plt

def bakshali_sequence(a, x0, n_iter=5):
    """Возвращает список значений x_0, x_1, ..., x_n по методу Бакхшали."""
    xs = [x0]
    x = x0
    for _ in range(n_iter):
        an = (a - x**2) / (2 * x)
        bn = x + an
        x = bn - (an**2) / (2 * bn)
        xs.append(x)
    return xs

def heron_sequence(a, x0, n_iter=10):
    """Возвращает список значений по методу Герона."""
    xs = [x0]
    x = x0
    for _ in range(n_iter):
        x = 0.5 * (x + a / x)
        xs.append(x)
    return xs

# параметры
a = 10
true_val = np.sqrt(a)
x0_values = [0.1, 1.0, 5.0, 20.0]  # разные начальные приближения
colors = ['red', 'blue', 'green', 'purple']

plt.figure(figsize=(12, 8))

# Строим последовательности Бакхшали
for x0, color in zip(x0_values, colors):
    seq_b = bakshali_sequence(a, x0, n_iter=4)  # 4 итерации → 8 шагов Герона
    iterations_b = list(range(len(seq_b)))
    plt.plot(iterations_b, seq_b, 'o-', color=color, label=f'Бакхшали, $x_0={x0}$', linewidth=2, markersize=6)

# для сравнения — одна последовательность Герона 
seq_h = heron_sequence(a, 1.0, n_iter=8)
iterations_h = list(range(len(seq_h)))
plt.plot(iterations_h, seq_h, 's--', color='orange', label='Вавилонский, $x_0=1$', linewidth=1.5, markersize=5)

# точное значение
plt.axhline(true_val, color='black', linestyle='--', linewidth=1.5, label=f'Точное значение $\\sqrt{{{a}}} \\approx {true_val:.8f}$')

# оформление
plt.title('Сходимость метода Бакхшали к $\\sqrt{' + str(a) + '}$ при разных $x_0$', fontsize=14)
plt.xlabel('Номер итерации (для Бакхшали — 1 итерация = 2 шага Вавилонского метода)', fontsize=12)
plt.ylabel('Значение $x_n$', fontsize=12)
plt.grid(True, linestyle=':', alpha=0.7)
plt.legend(fontsize=10)
plt.ylim(0, max(25, max(x0_values) * 1.1)) 


plt.tight_layout()
plt.show()


print(f"\nТочное значение √{a} = {true_val:.12f}\n")
for x0 in x0_values:
    seq = bakshali_sequence(a, x0, n_iter=3)
    print(f"x0 = {x0:5.1f} → {seq}")