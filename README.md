# Web Scraper - Java (Without JSoup)

## Description
This project is a Java-based web scraping application that extracts product
information such as product name, price, and rating from an online e-commerce
website. The program connects to a website using Java's URL and BufferedReader
classes, reads the HTML content of the webpage, and extracts the required data
using string parsing techniques. The extracted data is then stored in a CSV 
file in a structured format.

This project demonstrates web scraping using core Java libraries without
using external libraries like JSoup. It also demonstrates file handling and
data extraction techniques in Java.

## Features
- Connects to a website using URL
- Reads webpage HTML using BufferedReader
- Extracts product name, price, and rating
- Stores extracted data in CSV file
- Uses core Java (no external libraries)
- Demonstrates file handling and string processing

## Technologies Used
- Java
- URL class
- BufferedReader
- FileWriter
- String Processing

## How to Run
1. Compile the program:
   javac WebScraperSimple.java
2. Run the program:
   java WebScraperSimple
3. The extracted data will be saved in products.csv file.

## Output
The program extracts product details and saves them into a CSV file
with product name, price, and rating.

