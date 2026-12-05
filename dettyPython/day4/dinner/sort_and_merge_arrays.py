collections = [1, 44, 8, 2, 41, 90, 100]

def sort_array(collections):
    index = 0
    for num in collections:
        temp_index =  1 + index
        temp= 0
        while temp_index < len(collections):
            if collections[index] > collections[temp_index]:
                temp = collections[index]
                collections[index] = collections[temp_index]
                collections[temp_index] = temp
            temp_index+=1
        index+=1
    return collections;

def merge_and_sort_array(first_arr, second_arr):
    merged_arr= []
    for element in first_arr:
        merged_arr.append(element)

    for element in second_arr:
        merged_arr.append(element)

    return sort_array(merged_arr)


first_arr = [2,3,1,4,6,5]
second_arr = [11, 9, 7, 10, 8]

print(merge_and_sort_array(first_arr, second_arr))
