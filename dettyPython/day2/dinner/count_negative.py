def count_negatives(arr):
    count = 0
    for index in range(len(arr)):
        if arr[index] < 0:
            count = count + 1
    return count


nums = [5, 12, -3, 9, -7, 12, 4]
print(count_negatives(nums))