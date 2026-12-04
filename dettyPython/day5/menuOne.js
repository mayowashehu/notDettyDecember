const collection = [100, 200, 323, 4, 7];
const result = evenOddDetector(collection)
console.log(result);

function evenOddDetector(collection){
    let equivalentCollection = [];
    for(let index = 0; index < collection.length; index++){
        if(collection[index] % 2 == 0){
            equivalentCollection.push(true);
        }else{
            equivalentCollection.push(false);
        }
    }
    return equivalentCollection;
}

