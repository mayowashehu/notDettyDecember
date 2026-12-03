const prompt = require('prompt-sync')();

guessGame();

function guessGame(){
    const secretNumber = 37;
    let guess = prompt("Guess number: ");

    do {
       if(guess == secretNumber){
                 console.log("Bravo! You got the secret number!");
                break;
            }else if(guess > secretNumber){
                console.log("Your guess is too high from the secret number!");
            }else {
                console.log("Your guess is too low from the secret number!");
            }
            guess = prompt("Guess the number: ");
    } while (guess != secretNumber);

}