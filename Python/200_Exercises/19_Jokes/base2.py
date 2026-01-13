import requests
joke = requests.get("https://v2.jokeapi.dev/joke/Any?blacklistFlags=nsfw,religious,political,racist,sexist,explicit&type=twopart").json()
#joke = requests.get("https://v2.jokeapi.dev/joke/Any?blacklistFlags=nsfw,religious,political,racist,sexist,explicit&type=twopart").json()
many = int(input("how many jokes do you want?  "))
exp = input("do you want the freaky and maybe pretty bad jokes?(might js be normal tho) ")
if (exp.lower()=="yes" or "y"):
    for x in range(0,many):
        joke = requests.get("https://v2.jokeapi.dev/joke/Any?&type=twopart").json()
        print(joke["setup"])
        print(joke["delivery"])
        print("")
else:
    for i in range(0,many):
        joke = requests.get("https://v2.jokeapi.dev/joke/Any?blacklistFlags=nsfw,religious,political,racist,sexist,explicit&type=twopart").json()
        print(joke["setup"])
        print(joke["delivery"])
        print("")

# Jokes with 2 parts have a set up and delivery
# joke["setup"] -> References the String of the setup of the joke
# joke["delivery"] -> References the String of the delivery part of the joke

