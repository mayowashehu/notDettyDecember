def even_odd_detector(collection):
    index=0
    equivalent_collection = []
    for numbers in collection:
        if numbers % 2 == 0:
            equivalent_collection.insert(index, True)
        else:
            equivalent_collection.insert(index, False)
        index += 1
    return equivalent_collection

collection = [100, 200, 323, 4, 7]
result = even_odd_detector(collection)

print(result)
    
