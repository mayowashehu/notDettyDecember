const prompt = require('prompt-sync')();

 const PizzaMenu = [
        {
            Sapa_Size: {"slices": 4, "price": 2500}
        },{
            Small_Money: {"slices": 6, "price": 2900}
        },{
            Big_boys: {"slices":8, "price":4000}
        },{
            Odogwu: {"slices": 12, "price": 5200}
        }

    ]

function processCalculations(NumberPeople, PizzaName){
    let ToPurchase;
    let price;
    let remainder;
     ToPurchase = Math.ceil(NumberPeople / PizzaName.slices);
    remainder = (ToPurchase * PizzaName.slices) - NumberPeople ;
    price = PizzaName.price * ToPurchase;
    console.log(`Number of boxes to buy = ${ToPurchase} boxes \nNumber left over slices after serving = ${remainder} slices.\nPrice = ${price}`);
}

function getOrderOutput(){
   
    const NumberPeople = prompt("Enter the number of people for your Pizza: ");
    const PizzaType = prompt("Pizza Type: ");
    

    switch(PizzaType){
        case "Sapa Size":
            processCalculations(NumberPeople, PizzaMenu[0].Sapa_Size);
            break;
        case "Small Money":
            processCalculations(NumberPeople, PizzaMenu[1].Small_Money);
            break;
        case "Big boys":
            processCalculations(NumberPeople, PizzaMenu[2].Big_boys);
            break;
        case "Odogwu":
            processCalculations(NumberPeople, PizzaMenu[3].Odogwu);
            break;
        default:
            console.log("invalid pizza choice!");
            break;

    }


}

getOrderOutput();