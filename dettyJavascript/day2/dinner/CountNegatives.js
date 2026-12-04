function countNegatives(arr) {
    let count = 0;
    for (let index = 0; index < arr.length; index++) {
        if (arr[index] < 0) {
            count = count + 1;
        }
    }
    return count;
}

let nums = [5, 12, -3, 9, -7, 12, 4];
console.log(countNegatives(nums));