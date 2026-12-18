let day = 1;

while (day <= 12) {
    let word = "";

    switch (day) {
        case 1: word = "first"; break;
        case 2: word = "second"; break;
        case 3: word = "third"; break;
        case 4: word = "fourth"; break;
        case 5: word = "fifth"; break;
        case 6: word = "sixth"; break;
        case 7: word = "seventh"; break;
        case 8: word = "eighth"; break;
        case 9: word = "ninth"; break;
        case 10: word = "tenth"; break;
        case 11: word = "eleventh"; break;
        case 12: word = "twelfth"; break;
    }

    console.log("On the " + word + " day of Christmas, my true love sent to me");

    switch (day) {
        case 12:
            console.log("Twelve drummers drumming,");
        case 11:
            console.log("Eleven pipers piping,");
        case 10:
            console.log("Ten lords a-leaping,");
        case 9:
            console.log("Nine ladies dancing,");
        case 8:
            console.log("Eight maids a-milking,");
        case 7:
            console.log("Seven swans a-swimming,");
        case 6:
            console.log("Six geese a-laying,");
        case 5:
            console.log("Five golden rings,");
        case 4:
            console.log("Four calling birds,");
        case 3:
            console.log("Three French hens,");
        case 2:
            console.log("Two turtle doves, and");
        case 1:
            console.log("A partridge in a pear tree.");
    }

    console.log("");
    day = day + 1;
}
