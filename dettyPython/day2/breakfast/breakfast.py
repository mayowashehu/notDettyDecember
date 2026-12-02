def is_in_love(flower1, flower2):
    if (flower1 % 2 == 0 or flower2 % 2 == 0) and (flower1 % 2 !=0 or flower2 % 2 !=0):
        return True
    else:
        return False

print(is_in_love(2, 2))