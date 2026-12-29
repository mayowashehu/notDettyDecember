const prompt = require("prompt-sync")();

const christmasMenu = ["Fufu with egusi", "Two gizdodo", "Three Party Jollof", "Four peppered turkey", "Five meat pies", "Six plates of fried rice", "Seven portions of moimoi", "Eight pieces of suya", "Nine pieces of akara", "Ten puffs-puffs", "Eleven portions of Ofada rice", "Twelve pieces of grilled chicken"];
const numberinWords = ["first", "second","third", "forth", "fifth", "sixth", "seventh", "eigth", "ninth", "tenth", "eleventh", "twelveth"];

function numberInWords(num){
    return numberinWords[num- 1];
}

function generateStanzas(num){
    if(num === 0){
        console.log("Exiting program");
        return;
    }else if(num < 1 || num > 12){
        console.log("Option should only be between 1 and 12");
        return;
    }
    console.log("On the " + numberInWords(num) + " day of christmas, my MAGGI gave to me: ")
    let lyricsOutput ="";
    for(let index = num - 1; index >= 0; index--){
        if(index === 0 && num !== 1){
            lyricsOutput+="And ";
            lyricsOutput+=christmasMenu[index];
            lyricsOutput+=".\n";
            break;
        }
        
        if(index === 0 && num === 1){
            lyricsOutput+=christmasMenu[index];
            lyricsOutput+=".\n";
            break;
        }

        lyricsOutput+=christmasMenu[index];
        lyricsOutput+=",\n";
    }

    return lyricsOutput;
}

while(true){
    console.log("\n\t===> THE MAGGI CHRISTMAS MENU <=====\n");
    let menuOutput = "";
    for(let index = 0; index < christmasMenu.length; index++){
        menuOutput+= index+1;
        menuOutput+=".";
        menuOutput+=christmasMenu[index];
        menuOutput+="\t";
        if((index+1) % 5 == 0){
            menuOutput+="\n";
        }

        if(index + 1 == christmasMenu.length){
            menuOutput+="0. Exit\n";
        }
    }

    console.log(menuOutput);
    const option = prompt("\nEnter Option: ");
    const stanzas = generateStanzas(Number(option));
    if(stanzas == ''){
        return;
    }
    console.log(stanzas);

    const isContinue = prompt("Do you wish to contnue? (yes/no): ");
    if(isContinue.toLowerCase() == "no"){
        console.log("Exiting program...");
        return;
    }
}