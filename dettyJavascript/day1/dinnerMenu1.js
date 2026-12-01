const paymentFormula = (delivery, amount= 500)=> delivery * amount + 5000;

function riderPayment (delivery){
    let payment = 5000;
    if (delivery >= 70){
        payment = paymentFormula(delivery);
    }else if(delivery >= 60){
        payment = paymentFormula(delivery, 250)
    }else if(delivery >= 50){
        payment = paymentFormula(delivery, 200)
    }else{
        payment = paymentFormula(delivery, 160)
    }
    return payment;
}
    

console.log(riderPayment(25));