print("------------------->Welcome to My Small Program<-------------------\n\n")

while True:
    while True:
        my_fn = input("Enter your First Name: ").strip()
        if my_fn.isalpha():
            break
        print("Invalid input! First name must contain letters only (no numbers or symbols).")

    while True:
        my_ln = input("Enter your Last Name: ").strip()
        if my_ln.isalpha():
            break
        print("Invalid input! Last name must contain letters only (no numbers or symbols).")

    print("Select program you want to run\n")
    print("1. Run Program 1: Bytes and Bytearray")
    print("2. Run Program 2: Name immutable")

    choice = input("\nChoice what program you want to run: ")

    if choice == "1":
        print("Program 1: \n")
        msg = "Hello Python"
        b = msg.encode()
        print(f"1. Bytes object: {b}")
        print(f"2. Bytes to string: {b.decode()}")
        print(f"3. Bytes to hex: {b.hex()}")
        print(f"4. Hex to bytes: {bytes.fromhex(b.hex())}")
        print(f"5. New bytearray: {bytearray(msg, 'utf-8')}")
        ba = bytearray(b)
        print(f"6. Bytes to bytearray: {ba}")
        print(f"7. Sliced bytes: {b[6:]}")
        ba[0] = 104
        print(f"8. Modified message: {ba.decode()}")
        
    elif choice == "2":
        print("\nProgram 2: ")
        print(f"\nFirst name: {my_fn}\nLast name: {my_ln}")
        
        full_name = f"{my_fn} {my_ln}"
        print(f"Full name: {full_name}")
        print(f"First character: {full_name[0]}")
        print(f"Last character: {full_name[-1]}")
        
        try:
            full_name[0] = "D"
        except TypeError:
            print("Strings are immutable; individual characters\ncannot be changed directly.")
            
        print(f"New name: D{my_fn[1:]}\nOriginal name: {my_fn}\nCharacters in the full name:")
        for char in full_name:
            print(char)
            
        print(f"Sliced first name: {my_fn}\nSliced last name: {my_ln}")
        
        while True:
            search = input("Enter one character to search: ")
            if len(search) == 1 and search.isalpha():
                break
            print("Invalid input! Please enter a single letter character only.")

        found_details = []
        for i, char in enumerate(full_name):
            if char.lower() == search.lower():
                case_type = "uppercase" if char.isupper() else "lowercase"
                found_details.append(f"{case_type} letter at index {i}")
        
        if found_details:
            if len(found_details) == 1:
                print(f"Character found: {found_details[0]}")
            else:
                print(f"Character found: {', '.join(found_details[:-1])} and {found_details[-1]}")
        else:
            print("Character not found")
        print(f'The blank line between a and S is the space in "{my_fn} {my_ln}".')
            
    else: 
        print("\nInvalid input! Please select a correct program number (1 or 2).")
        continue

    while True:
        run_again = input("\nDo you want to continue (Y/N)? ").strip().upper()
        
        if run_again == "Y":
            break
        elif run_again == "N":
            print("\nProgram Terminated! Thanks for using my program :)")
            exit()
        else: 
            print("Invalid input. Please type Y or N.")
