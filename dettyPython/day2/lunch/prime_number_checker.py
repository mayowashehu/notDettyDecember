import math

number = 101

def isPrimeNumber(number):
    result = False
    if number <= 1:
        result = False
    elif number == 2 or number == 3:
        result = True
    else:
        squareRoot = math.sqrt(number)
        target_number = int(squareRoot)
        for counter in range(2, target_number + 1):
            if number % counter != 0:
                result = True
            else:
                result = False
                break
    return result


print(isPrimeNumber(number))

for numbers in range(2, number):
    response = isPrimeNumber(numbers)

    if response == True:
        print(f"{numbers} is a prime number")