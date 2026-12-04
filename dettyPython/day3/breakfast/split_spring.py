def split_string(text):
    words = []
    word = ""
    for index in range(len(text)):
        if text[index] == " ":
            if word != "":
                words.append(word)
                word = ""
        else:
            word = word + text[index]
    if word != "":
        words.append(word)
    return words


sentence = "I love programming"
print(split_string(sentence))