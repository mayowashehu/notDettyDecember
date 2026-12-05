let collections =[1, 44, 8, 2, 41, 90, 100];

function sortArray(collections) {
    for(let index = 0; index < collections.length; index++){
        let tempIndex = 1 + index;
        let tempElement = 0;
        while (tempIndex < collections.length){
            if (collections[index] > collections[tempIndex]){
                tempElement = collections[index];
                collections[index] = collections[tempIndex];
                collections[tempIndex] = tempElement;
            }
            tempIndex++;
        }
    }
    return collections;
}
function mergeAndSortArray(firstArr, secondArr) {
    const mergedArr = [];
    for (let element of firstArr){
        mergedArr.push(element);
    }

    for (let element of secondArr){
        mergedArr.push(element);
    }

    return sortArray(mergedArr);
}


const firstArr = [2,3,1,4,6,5]
const secondArr = [11, 9, 7, 10, 8]

console.log(mergeAndSortArray(firstArr, secondArr));
