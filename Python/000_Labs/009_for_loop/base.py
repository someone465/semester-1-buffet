L = input("how long do you want it? ")
D = input("do u want a verticle or horizontal line? ")
for ans in range(int(0),int(L)):
    if D == ("vertical"):
        print("|")
        
    elif D == ("horizontal"):
        print("-", end="")