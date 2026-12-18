class AutoPolicy {
    constructor(acc, car, st) {
        this.accountNumber = acc;
        this.makeAndModel = car;
        this.state = "";
        this.setState(st);
    }

    setAccountNumber(acc) {
        this.accountNumber = acc;
    }

    getAccountNumber() {
        return this.accountNumber;
    }

    setMakeAndModel(car) {
        this.makeAndModel = car;
    }

    getMakeAndModel() {
        return this.makeAndModel;
    }

    setState(st) {
        if (st === "CT" || st === "MA" || st === "ME" || st === "NH" || st === "NJ" || st === "NY" || st === "PA" || st === "VT") {
            this.state = st;
        } else {
            console.log("Wrong state code: " + st);
        }
    }

    getState() {
        return this.state;
    }
}

let p1 = new AutoPolicy(101, "Toyota", "NJ");
let p2 = new AutoPolicy(102, "Honda", "TX");

console.log("p1 state: " + p1.getState());
p1.setState("NY");
console.log("p1 new state: " + p1.getState());

p1.setState("CA");
console.log("p1 state after bad code: " + p1.getState());
