import json
from sklearn.feature_extraction.text import CountVectorizer
from sklearn.naive_bayes import MultinomialNB
from sklearn.pipeline import Pipeline
import joblib

with open("./intents.json") as file:
    data = json.load(file)["intents"]
x = [] #patterns
y = [] #tags
for intent in data:
    for intent in data:
        for pattern in intent["patterns"]:
            x.append(pattern)
            y.append(intent["tag"])
model = Pipeline([
    ("vectorizer",CountVectorizer()),
    ("classsier", MultinomialNB())
])

model.fit(x,y)
joblib.dump(model,"./intents.pkl")
print("job done broseph")