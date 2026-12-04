def second_largest(collection):
    biggest = collection[0]
    for index in range(len(collection)):
        if collection[index] > biggest:
            biggest = collection[index]

    second = None
    for index in range(len(collection)):
        if collection[index] != biggest:
            if second == None or collection[index] > second:
                second = collection[index]
    return second


nums = [5, 12, -3, 9, -7, 12, 4]
print(second_largest(nums))