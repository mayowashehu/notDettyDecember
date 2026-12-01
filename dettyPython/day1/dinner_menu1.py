def payment_formula(delivery, amount= 500):
    payment = delivery * amount + 5000
    return payment


def rider_payment(delivery):
    amount = 500
    payment = 5000
    if delivery >= 70:
        payment = payment_formula(delivery, amount)
    elif delivery >= 60:
        payment = payment_formula(delivery, 250)
    elif delivery >= 50:
        payment = payment_formula(delivery, 200)
    else: 
        payment = payment_formula(delivery, 160)
    return payment       


print(rider_payment(25))