printEvenIndex("semicolon");

function printEvenIndex(sentence){
    for (let index = 0; index < sentence.length; index +=2){
        let Even = sentence[index];
        console.log(Even);
    }
}

