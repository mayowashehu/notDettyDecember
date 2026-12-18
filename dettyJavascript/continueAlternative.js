let x = 1;
let text = "";

while (x <= 10) {
    if (x !== 5) {
        text = text + x + " ";
    }
    x = x + 1;
}

console.log(text);
console.log("Skipped 5 without continue");
