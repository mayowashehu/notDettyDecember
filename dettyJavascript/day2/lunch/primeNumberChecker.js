const number = 101

console.log(isPrimeNumber(number));

function isPrimeNumber(number){
    let result = false;

    if(number <= 1){
        result = false;
    }else if(number === 2 || number === 3){
        result = true;
    }else{
        let squareRoot = Math.sqrt(number);

        for(let counter = 2; counter <= squareRoot; counter ++){
            if(number % counter != 0){
                result = true;
            }else{
                result = false;
                break;
            }
        }
    }
    return result;
}

for (let numbers=2; numbers < number; numbers++){
    const response = isPrimeNumber(numbers);

    if(response == true){
        console.log(`${numbers} is a prime number!`)
    }
}