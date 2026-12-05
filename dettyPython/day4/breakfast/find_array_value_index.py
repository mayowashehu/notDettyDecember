collections = [1, 2, 33, 5, 6, 89]

def find_array_index_value(value):
    index = 0
    for number in collections:
        if number == value:
            return index
        elif number != value and index == len(collections) -1:
            return -1
        index+=1

result = find_array_index_value(33)       
print(result)