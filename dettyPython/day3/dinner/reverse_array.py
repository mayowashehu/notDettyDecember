def reverse_array(collections):
    right_index = len(collections)-1
    left_index = 0
    temp=0

    for collection in collections:
        if left_index >= right_index:
            continue

        temp = collections[left_index]
        collections[left_index] = collections[right_index]
        collections[right_index] = temp
        left_index+=1
        right_index-=1

    return collections


collections = [1, 2, 3, 4, 5, 6, 7]
result = reverse_array(collections)
print(result)

