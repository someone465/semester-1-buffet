x = int(input("sauce a number "))
y = int(input("sauce another number "))
op = (input("sauce an operator (( - + * / )) "))
if op == "-":
    ans = (x-y)
    print (str(x)+(op)+str(y)+" = " + str(ans))
elif op == "*":
    ans = (x*y)
    print (str(x)+(op)+str(y)+" = " + str(ans))
elif op == "+":
    ans = (x+y)
    print (str(x)+(op)+str(y)+" = " + str(ans))
elif op == "/":
    ans = (x/y)
    print (str(x)+(op)+str(y)+" = " + str(ans))
else:
    print ("yo so u didnt put any one of the operators I asked for")
    
    