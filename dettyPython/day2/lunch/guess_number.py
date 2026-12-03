def guessGame():
    secret_number = 9
    guess = int(input("Guess the number: "))

    while guess != secret_number:
        if guess == secret_number:
            print("Bravo! you correct.")
        elif guess > secret_number:
            print("Too high")
        else:
            print("Too low")
        guess = int(input("Guess number: "))

guessGame()