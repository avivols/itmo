import matplotlib.pyplot as plt
import numpy as np

# параметры
a = 10.0
x0_values = [1.0, 2.0, 5.0, 20.0]
max_iter = 8

# вычисляем последовательности x_n для каждого x0
sequences = {}
for x0 in x0_values:
    x_seq = [x0]
    for n in range(1, max_iter + 1):
        x_prev = x_seq[-1]
        x_next = 0.5 * (x_prev + a / x_prev)
        x_seq.append(x_next)
    sequences[x0] = x_seq

# построение графика
plt.figure(figsize=(10, 6))

for x0, x_seq in sequences.items():
    n_vals = list(range(len(x_seq)))
    plt.plot(n_vals, x_seq, 'o-', label=f'$x_0 = {x0}$', linewidth=2, markersize=8)

# горизонтальная линия √a
sqrt_a = np.sqrt(a)
plt.axhline(y=sqrt_a, color='black', linestyle='--', linewidth=2, label=f'$\\sqrt{{a}}$')

# настройки графика
plt.title(f'Сходимость $x_n$ к $\\sqrt{{a}}$', fontsize=14)
plt.xlabel('$n$', fontsize=12)
plt.ylabel('$x_n$', fontsize=12)
plt.grid(True, which='both', linestyle='-', linewidth=0.5)
plt.legend()
plt.xticks(range(max_iter + 1))
plt.ylim(0, 20)  
plt.tight_layout()

plt.show()