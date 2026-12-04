let first = 0;
let second = 1;
console.log(first);
console.log(second);

let next = first + second;
while (next <= 100) {
    console.log(next);
    first = second;
    second = next;
    next = first + second;
}