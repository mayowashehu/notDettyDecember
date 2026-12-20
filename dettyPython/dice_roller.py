import random

dice_sum = []
index = 0
while index < 13:
    dice_sum.append(0)
    index+=1

def roll_dice():
    first_dice = random.randint(1, 6)
    second_dice = random.randint(1, 6)
    total = first_dice + second_dice
    dice_sum[total] +=1

for index in range(1, 36_000_000+1):
     roll_dice()

print(f"\t\t Dice rolled \t\t Tally")
for index in range(2, 13):
    print(f"\t\t{index}\t\t{dice_sum[index]}")
