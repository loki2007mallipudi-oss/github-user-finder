import requests
username=input("Enter username")

response = requests.get(f"https://api.github.com/users/{username}")
if(response.status_code==200):
    data=response.json()
    print("name: ", data["name"])
    print("username: ", data["login"])
    print("Followers: ", data["followers"])

else:
    print("ERROR user not found")

    