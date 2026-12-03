const prompt = require('prompt-sync')();

let balance = 1000;

function withdraw(){
    let amount = Number(prompt("Enter amount to withdraw: "));

    if(amount <= 0){
        console.log("negative or zero amount is invalid.");
        return;
    }

    if(amount > balance){
        console.log("Insufficient balance");
    }else{
        balance -= amount;
        console.log("Withdraw of " + amount + " was succesful.");
    }
}

function deposit(){
        const amount = Number(prompt("Enter amount to deposit: "));
        if(amount <= 0 ){
            console.log("negative amount or zero amount is invalid!");
            return ;
        }
        balance += amount;
        console.log("Deposit of " + amount + " was succesful!");
    }


const checkBalance = ()=> balance;
        
function openAtm(){
    let option;

    while(true){
        option = Number(prompt(" Enter 1 to withdraw. \t2. Deposit.\t3.Check Balance.\t0. Exit\n "))
       switch (option) {
                case 1:
                    withdraw();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    let CurrentBalance = checkBalance();
                    console.log("Balance: " + CurrentBalance);
                    break;
                case 0:
                    return ;
                default:
                    console.log("Invalid option input");
                    break;
            }
    }
}

openAtm();