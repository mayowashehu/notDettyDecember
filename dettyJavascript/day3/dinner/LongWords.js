function countLongWords(sentence) {
    let count = 0;
    let letterCount = 0;
    for (let index = 0; index < sentence.length; index++) {
        if (sentence[index] === " ") {
            if (letterCount > 5) {
                count = count + 1;
            }
            letterCount = 0;
        } else {
            letterCount = letterCount + 1;
        }
    }
    if (letterCount > 5) {
        count = count + 1;
    }
    return count;
}

let sentence = "I love programming because it is wonderful";
console.log(countLongWords(sentence));