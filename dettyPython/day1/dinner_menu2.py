import math

def processCalculations(NumberPeople, PizzaName):
    ToPurchase= 0
    PizzaPrice =  0
    remainder= 0
    slices=0
    price= 0

    if PizzaName == "Sapa Size":
        slices = 4
        PizzaPrice= 2500
    elif PizzaName ==  "Small Money":
        slices = 6
        PizzaPrice = 2900
    elif PizzaName == "Big boys":
        slices = 8
        PizzaPrice = 4000
    elif PizzaName == "Odogwu":
        slices = 12
        PizzaPrice = 5200
    else:
        print("Invalid Pizza name")
        return

    purchase = math.ceil(NumberPeople / slices)
    ToPurchase = int(purchase)
    remainder = (ToPurchase * slices) - NumberPeople
    price = PizzaPrice * ToPurchase

    print(f"Number of boxes to buy = {ToPurchase} boxes\nNumber left over slices after serving = {remainder} slices.\nPrice = {price}")


def getOrderOutput():
    NumberPeople = int(input("Enter the number of people for Pizza: "))
    PizzaName = input("Enter Pizza type: ")

    processCalculations(NumberPeople, PizzaName)


getOrderOutput()
