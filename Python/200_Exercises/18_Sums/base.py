many = int(input("how many numbers u wanna sum???    "))
x=1
y=0
for i in range (1,many+1):
    print(x,end="+")
    y= y+x
    x = x+1

print("the sum is: "+ str(y))