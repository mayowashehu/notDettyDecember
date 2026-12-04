function secondLargest(arr) {
    let biggest = arr[0];
    for (let index = 0; index < arr.length; index++) {
        if (arr[index] > biggest) {
            biggest = arr[index];
        }
    }

    let second = -Infinity;
    for (let index = 0; index < arr.length; index++) {
        if (arr[index] !== biggest && arr[index] > second) {
            second = arr[index];
        }
    }
    return second;
}

let nums = [5, 12, -3, 9, -7, 12, 4];
console.log(secondLargest(nums));