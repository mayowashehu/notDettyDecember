balance = 1000

def withdraw():
    balance
    amount = int(input("Enter amount to withdraw: "))
    if amount <= 0:
        print("negative or zero amount is invalid!")
        return

    if amount > balance:
        print("Insufficient balance")
    else:
        balance -= amount
        print("Withdraw of " + str(amount) + " was succesful!")

def deposit():
    balance
    amount = int(input("Enter amount to deposit: "))
    if amount <= 0:
        print("negative amount or zero amount is invalid!")
        return
    balance += amount
    print("Deposit of " + str(amount) + " was succesful!")

def checkBalance():
    return balance

def main():
    while True:
        print("Enter 1 to withdraw. \t2. Deposit.\t3.Check Balance.\t0. Exit")
        option = int(input())
        match option:
            case 1:
                withdraw()
            case 2:
                deposit()
            case 3:
                CurrentBalance = checkBalance()
                print("Balance: " + str(CurrentBalance))
            case 0:
                return
            case _:
                print("Invalid option input")

main()
