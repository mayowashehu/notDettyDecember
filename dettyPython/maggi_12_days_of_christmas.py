christmas_menu = [
    "Fufu with egusi",
    "Two gizdodo",
    "Three Party Jollof",
    "Four peppered turkey",
    "Five meat pies",
    "Six plates of fried rice",
    "Seven portions of moimoi",
    "Eight pieces of suya",
    "Nine pieces of akara",
    "Ten puffs-puffs",
    "Eleven portions of Ofada rice",
    "Twelve pieces of grilled chicken",
]
number_in_words = [
    "first",
    "second",
    "third",
    "forth",
    "fifth",
    "sixth",
    "seventh",
    "eigth",
    "ninth",
    "tenth",
    "eleventh",
    "twelveth",
]


def number_in_words_func(num):
  return number_in_words[num - 1]


def generate_stanzas(num):
  if num == 0:
    print("Exiting program...")
    return ""
  elif num < 1 or num > 12:
    print("Option should only be between 1 and 12.")
    return ""

  print(
      "On the "
      + number_in_words_func(num)
      + " day of christmas, my MAGGI gave to me: "
  )
  lyrics_output = ""
  for index in range(num - 1, -1, -1):
    if index == 0 and num != 1:
      lyrics_output += "And "
      lyrics_output += christmas_menu[index]
      lyrics_output += ".\n"
      break

    if index == 0 and num == 1:
      lyrics_output += christmas_menu[index]
      lyrics_output += ".\n"
      break

    lyrics_output += christmas_menu[index]
    lyrics_output += ",\n"

  return lyrics_output


def start_program():
  while True:
    print("\n\t===> THE MAGGI CHRISTMAS MENU <=====\n")
    menu_output = ""
    for index in range(len(christmas_menu)):
      menu_output += str(index + 1)
      menu_output += "."
      menu_output += christmas_menu[index]
      menu_output += "\t"
      if (index + 1) % 5 == 0:
        menu_output += "\n"

      if index + 1 == len(christmas_menu):
        menu_output += "0. Exit\n"

    print(menu_output)
    option = int(input("\nEnter option: "))
    stanzas = generate_stanzas(option)
    if stanzas == "":
      return
    print(stanzas)

    is_continue = input("Do you wish to continue: (yes/no ?) ")
    if is_continue.lower() == "no":
      print("Exiting program ...")
      return


start_program()
