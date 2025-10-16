Online Chat Application - README
==================================

Overview:
---------
This application is a simple online chat system developed in Java that demonstrates socket programming and basic client-server communication. 
The ChatServer handles multiple clients concurrently and broadcasts messages sent by any client to all others. 
The ChatClient connects to the server and provides a text-based interface for sending and receiving messages.

Files:
------
1. ChatServer.java - Contains the server implementation.
2. ChatClient.java - Contains the client implementation.
3. README.txt - This file.

How to Compile:
---------------
1. Open a terminal and navigate to the directory containing the source files.
2. Compile the server and client:
   javac ChatServer.java
   javac ChatClient.java

How to Run:
-----------
1. Start the Server:
   java ChatServer

2. Start one or more Clients in separate terminal windows:
   java ChatClient

Usage:
------
- Upon connecting, each client is assigned a unique user ID (e.g., User1, User2, etc.).
- Clients can type messages into the terminal and press Enter to send.
- All messages are broadcast to every connected client.

Notes:
------
- Ensure that the server is running before starting any clients.
- The server listens on port 12345 by default; you can change this in the source code if needed.

Screenshot:
-----------
Since this is a text-based application, a sample screenshot might look like this:

---------------------------
ChatServer Console:
---------------------------
Chat server started on port 12345.
User1 connected.
User2 connected.
User1: Hello everyone!
User2: Hi, User1!

---------------------------
ChatClient Console:
---------------------------
Welcome User1!
Enter your messages below:
Hello everyone!
User2: Hi, User1!
---------------------------

This screenshot is a simulation of how the chat windows might appear during a conversation.
