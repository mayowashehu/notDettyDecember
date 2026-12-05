console.log(sumDivisiblesByFive());

function sumDivisiblesByFive(){
    let sum = 0;
    for(let count = 0; count <= 100; count+=5){
        sum+=count;
    }
    return sum;
}