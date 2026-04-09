import requests

session = requests.Session()

# Get the login page to acquire CSRF token if necessary
# Wait, CSRF is disabled in SecurityConfig (.csrf(csrf -> csrf.disable()))

response = session.post(
    "http://localhost:8080/login",
    data={"username": "admin@hostel.com", "password": "password"},
    allow_redirects=False
)

print(f"Status Code: {response.status_code}")
print(f"Headers: {response.headers}")
if response.status_code == 302:
    print(f"Redirected to: {response.headers.get('Location')}")
else:
    print(f"Failed to login. Response text snippet: {response.text[:200]}")
