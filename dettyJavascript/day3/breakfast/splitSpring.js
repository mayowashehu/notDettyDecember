function splitString(text) {
    let words = [];
    let word = "";
    for (let index = 0; index < text.length; index++) {
        if (text[index] === " ") {
            if (word !== "") {
                words.push(word);
                word = "";
            }
        } else {
            word = word + text[index];
        }
    }
    if (word !== "") {
        words.push(word);
    }
    return words;
}

let sentence = "I love programming";
console.log(splitString(sentence));