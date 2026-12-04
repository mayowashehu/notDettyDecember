first = 0
second = 1
print(first)
print(second)

next_number = first + second
while next_number <= 100:
    print(next_number)
    first = second
    second = next_number
    next_number = first + second