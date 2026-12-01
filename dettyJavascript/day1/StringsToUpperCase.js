console.log(ConvertToUpperCase("helLoMr123"));

function ConvertToUpperCase(word){
    const upperWords ="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    const lowerWords = "abcdefghijklmnopqrstuvwxyz";
    let ToUpperCaseWords = "";
    for (let index = 0; index < word.length; index ++){
        let character = word.charAt(index);
        if(character >= 'a' && character <= 'z'){
            let position = lowerWords.indexOf(character)
        if ( position !== -1){
            ToUpperCaseWords+= upperWords.charAt(position);
        }
        }else{
            ToUpperCaseWords+= character;
        }
    }
    return ToUpperCaseWords;
}