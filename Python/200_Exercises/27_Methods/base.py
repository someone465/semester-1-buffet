def add(x,y):
    sum = x+y
    return sum

def multy(x,y):
    product = x*y
    return product
def prls(lst):
    i = 1
    for item in lst:
        print(str(i)+". "+item)
        i = i + 1

def nums(lst):
    sum = 0
    for number in lst:
        sum = sum+number
    return sum
        
#--------------------------------------------
ans = add(5,7)
print(ans)
mult = multy(5,7)
print(mult)


crl = ["skateboard", "cash", "steam gift card","games","sick cool clothes"]
prls(crl)
print("--------------------------------------------------------------------")
numbers = [41,20,777,7,10,7]
print(nums(numbers))