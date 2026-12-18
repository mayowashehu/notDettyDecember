class AutoPolicy:
    def __init__(self, acc, car, st):
        self.accountNumber = acc
        self.makeAndModel = car
        self.state = ""
        self.setState(st)

    def setAccountNumber(self, acc):
        self.accountNumber = acc

    def getAccountNumber(self):
        return self.accountNumber

    def setMakeAndModel(self, car):
        self.makeAndModel = car

    def getMakeAndModel(self):
        return self.makeAndModel

    def setState(self, st):
        if st == "CT" or st == "MA" or st == "ME" or st == "NH" or st == "NJ" or st == "NY" or st == "PA" or st == "VT":
            self.state = st
        else:
            print("Wrong state code: " + st)

    def getState(self):
        return self.state


p1 = AutoPolicy(101, "Toyota", "NJ")
p2 = AutoPolicy(102, "Honda", "TX")

print("p1 state: " + p1.getState())
p1.setState("NY")
print("p1 new state: " + p1.getState())

p1.setState("CA")
print("p1 state after bad code: " + p1.getState())
