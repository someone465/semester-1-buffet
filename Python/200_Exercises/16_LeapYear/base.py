year = int(input("sauce a leap year "))
if (year%4==0):
    print("awesome")
elif(year%100==0):
    print("not a leap year")
elif(year%400==0):
    print("nice bro")
else:
    print("nope not a leap year")