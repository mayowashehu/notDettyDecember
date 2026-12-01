def convert_string_to_upperCase(words):
    upper_word = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    lower_word = "abcdefghijklmnopqrstuvwxyz"
    upper_case_words = ""
    for char in words:
        if char >= 'a' and char <= 'z':
            position = lower_word.find(char)
            if position != -1:
                upper_case_words+=upper_word[position]
        else:
            upper_case_words+=char
    return upper_case_words



print(convert_string_to_upperCase("hell12Eo"))