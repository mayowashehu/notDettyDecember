def sum_divisible_by_five():
    sum = 0
    for numbers in range(1, 101):
        if numbers % 5 == 0:
            sum = sum + numbers
    print(sum)

sum_divisible_by_five()