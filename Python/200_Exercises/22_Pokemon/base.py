import random
import requests

name = input("what pokemon do you want some facts of?   ")
pokemon = requests.get("https://pokeapi.co/api/v2/pokemon/"+name).json()
print(pokemon["name"])
print(pokemon["abilities"][0]["ability"]["name"])

# 