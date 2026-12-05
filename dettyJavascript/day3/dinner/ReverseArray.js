
const collection = [1, 2, 3, 4, 5, 6, 7]
console.log(ReverseArray);
ReverseArray(collection);

function ReverseArray (collection) {
    let rightIndex = collection.length - 1;
    let leftIndex =0;
    let temp;

    for (let index = 0; index < collection.length; index++ ){
        if(leftIndex == rightIndex){
            continue;
        }

        temp = collection[leftIndex];
        collection[leftIndex] = collection[rightIndex];
        collection[rightIndex] = temp;
        leftIndex++
        rightIndex--; 
    }
    return collection;
}


