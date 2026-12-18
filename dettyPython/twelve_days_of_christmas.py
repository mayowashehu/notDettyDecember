day = 1

while day <= 12:
    word = ""
    if day == 1:
        word = "first"
    if day == 2:
        word = "second"
    if day == 3:
        word = "third"
    if day == 4:
        word = "fourth"
    if day == 5:
        word = "fifth"
    if day == 6:
        word = "sixth"
    if day == 7:
        word = "seventh"
    if day == 8:
        word = "eighth"
    if day == 9:
        word = "ninth"
    if day == 10:
        word = "tenth"
    if day == 11:
        word = "eleventh"
    if day == 12:
        word = "twelfth"

    print("On the " + word + " day of Christmas, my true love sent to me")

    g = day
    while g >= 1:
        if g == 12:
            print("Twelve drummers drumming,")
        if g == 11:
            print("Eleven pipers piping,")
        if g == 10:
            print("Ten lords a-leaping,")
        if g == 9:
            print("Nine ladies dancing,")
        if g == 8:
            print("Eight maids a-milking,")
        if g == 7:
            print("Seven swans a-swimming,")
        if g == 6:
            print("Six geese a-laying,")
        if g == 5:
            print("Five golden rings,")
        if g == 4:
            print("Four calling birds,")
        if g == 3:
            print("Three French hens,")
        if g == 2:
            print("Two turtle doves, and")
        if g == 1:
            print("A partridge in a pear tree.")
        g = g - 1

    print("")
    day = day + 1
