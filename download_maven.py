import urllib.request
import zipfile
import os

url = "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip"
file_name = "maven.zip"

print(f"Downloading {url}...")
urllib.request.urlretrieve(url, file_name)

print("Extracting...")
with zipfile.ZipFile(file_name, 'r') as zip_ref:
    zip_ref.extractall(".")
    
print("Done!")
