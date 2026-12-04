const collection = ["yam", " ", "semo", "rice"]
console.log(lengthOfStrings(collection));

function lengthOfStrings(collection) {
    let elementLength = [];
    for(let element of collection ){
        let stringLength = element.length;

        if(stringLength == 0){
            continue;
        }
        console.log(element.length)
        elementLength.push(stringLength);
    }
    return elementLength;
}