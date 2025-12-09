📌 Simple Voting System — Java Console Project

A console-based Voting Management System built in Java as a first-year academic project.
This system simulates a real-world election workflow with voter registration, admin approval, secure voting, and automatic winner announcement — all using Java fundamentals and file handling.

🗳️ Features
👤 Voter Module

Register as a new voter

Check approval status

Cast a vote (only once)

View candidates

🛠️ Admin Module

Approve or reject voter requests

View list of registered voters

Reset the voting system

Announce the winner

Access and manage stored data

📂 File Handling

The project uses .txt files to store:

Admin credentials

Voter data

Vote counts

Pending voter requests

This simulates how persistent storage works in real applications.

🧠 Concepts Used

This project showcases several core Java concepts:

Object-Oriented Programming

Classes & Objects

Methods & Constructors

Conditional Statements

Loops (while, for)

File Handling (Reader/Writer, Append Mode)

Exception Handling

Menu-driven program design

📁 Project Structure
SimpleVotingSystem/
│
├── src/
│   ├── Main.java
│   ├── Datamanagement.java
│   ├── Admin.java
│   ├── Voter.java
│   └── (...other class files)
│
├── data/
│   ├── Admin.txt
│   ├── Voters.txt
│   ├── Requests.txt
│   ├── Votes.txt
│   └── (...system files)
│
└── README.md

🚀 How to Run

Install Java JDK 17+

Clone the repository:

git clone https://github.com/Rehan1605/1styear-1stSem-JavaProject-SimpleVotingSystem


Open the project in VS Code / IntelliJ.

Run the main program:

javac Main.java
java Main

🏆 Highlights

Complete voting flow implemented

Clear modular code

Realistic admin–voter system

Error handling for invalid inputs

Persistent storage using .txt files

📌 Future Improvements

Shift to database storage

GUI or Web-based interface

Encryption for voter data

Multi-admin support


👨‍💻 Authors

Mohammad Rehan,
P Pratik Kumar,
U Rohit Sai,
Sai Akhil K,
B Bharath Reddy,
Rishi Vardhan.

1st Year B.Tech Students — KLH University