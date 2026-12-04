def length_of_strings(collection):
    element_length= []
    for element in collection:
        string_length = len(element.strip())
        if string_length == 0:
            continue
        element_length.append(string_length)
    return element_length


collection = ["yam", " ", "semo", "rice"]
print(length_of_strings(collection))
