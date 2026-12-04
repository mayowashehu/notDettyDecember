def count_long_words(sentence):
    count = 0
    letter_count = 0
    for index in range(len(sentence)):
        if sentence[index] == " ":
            if letter_count > 5:
                count = count + 1
            letter_count = 0
        else:
            letter_count = letter_count + 1
    if letter_count > 5:
        count = count + 1
    return count


sentence = "I love programming because it is wonderful"
print(count_long_words(sentence))