# Type "pip install sklearn" into the terminal
import json
import random
import joblib
from datetime import datetime
import requests

model = joblib.load("./intents.pkl")
with open("./intents.json") as file:
    data = json.load(file)["intents"]
def get_response(tag):
    i = []
    for intent in data:
        if intent["tag"] == tag:
            i = intent
            break
    responses = random.choice(i["responses"])
    return responses
print("welcome to Lance2, the bot for arc raiders questions")
while True:
    user_input=input("you: ")
    if user_input.lower() == "exit":
        print("goodbye")
        break
    predicted_tag = model.predict([user_input])[0]
    response = get_response(predicted_tag)
    print("Lance2 says: vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv")
    print(response)
    print("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^")