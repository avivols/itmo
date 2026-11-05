import matplotlib.pyplot as plt
import numpy as np

# Параметры
a = 10.0
x0_values = [1.0, 2.0, 5.0, 20.0]
max_iter = 8
sqrt_a = np.sqrt(a)

# Вычисляем последовательности и ошибки для каждого x0
error_sequences = {}
for x0 in x0_values:
    x = x0
    errors = []
    for n in range(max_iter + 1):
        eps = abs(x / sqrt_a - 1)
        errors.append(eps)
        # Делаем следующий шаг (кроме последней итерации, чтобы не делать лишний)
        if n < max_iter:
            x = 0.5 * (x + a / x)
    error_sequences[x0] = errors

# Построение графика
plt.figure(figsize=(10, 6))

for x0, errors in error_sequences.items():
    n_vals = list(range(len(errors)))
    plt.plot(n_vals, errors, 'o-', label=f'$x_0 = {x0}$', linewidth=2, markersize=8)

# Настройки графика для логарифмической шкалы по оси Y
plt.yscale('log')
plt.title('График ошибки $\\varepsilon_n = x_n / \\sqrt{a} - 1$ ', fontsize=14)
plt.xlabel('$n$', fontsize=12)
plt.ylabel('$\\varepsilon_n$', fontsize=12)
plt.grid(True, which='both', linestyle='-', linewidth=0.5)
plt.legend()
plt.xticks(range(max_iter + 1))
plt.tight_layout()

# Показать график
plt.show()