def print_even_index(sentence):
    index = 0
    for char in sentence:
        if index % 2 == 0:
            print(char)
        index+=1

print_even_index("semicolon")
