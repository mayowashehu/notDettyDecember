const collections = [1, 2, 33, 5, 6, 89];

console.log(findArrayIndexValue(303));

function findArrayIndexValue(value) {
    for(let index = 0; index < collections.length; index++) {
        if (value == collections[index]) {
            return index;
        }else if (collections[index] != value && index == collections.length - 1){
            return -1;
        }
    }
}