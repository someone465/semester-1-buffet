#Run "pip install yfinance" in a terminal

import yfinance as yf
company = ["TGT","LMT","MCD","NVDA","META","AMD","LOGI","AMZN","PYPL","BA"]
for amount in range (0,9):
    stock = yf.Ticker(company[amount])
    current_price = stock.history(period="1d")["Close"][0]
    info = stock.info
    print("------------------------------------------------------------------------------")
    print("vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv")
    print(info["longName"])
    print(info["website"])
    print(info["longName"]+"Current Price:", current_price)
    print("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^")
    print("------------------------------------------------------------------------------")






x = input("what company do you want? (ticker please): ")

stock = yf.Ticker(x)
current_price = stock.history(period="1d")["Close"][0]
info = stock.info
print("------------------------------------------------------------------------------")
print("vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv")
print(info["longName"])
print(info["website"])
print(info["longName"]+"Current Price:", current_price)
print("^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^")
print("------------------------------------------------------------------------------")