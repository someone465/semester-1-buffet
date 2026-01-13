import random
many = int(input("how many random numbers do you want?   "))
for x in range(0,many):
    rand = random.randrange(0,10)
    list=[int(rand)]
    print(list,end=", ")