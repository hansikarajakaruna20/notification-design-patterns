# Notification Design Patterns - Java Application

A Java application developed as part of ICT431 - Object Oriented Design Patterns and Principals assignment at Uva Wellassa University.

## About
This application demonstrates three core software design patterns implemented in a Notification Management System.

## Design Patterns Used
- **Singleton** – ConfigurationManager ensures only one configuration instance exists
- **Observer** – NotificationService broadcasts events to EmailNotifier and SMSNotifier
- **Factory Method** – NotificationFactory creates notification objects without exposing concrete classes

## Project Structure
```
notification-design-patterns/
├── Main.java                  # Entry point - runs all pattern demos
├── ConfigurationManager.java  # Singleton pattern
├── Observer.java              # Observer interface
├── NotificationService.java   # Subject (Singleton + Observer)
├── EmailNotifier.java         # Concrete Observer
├── SMSNotifier.java           # Concrete Observer
├── Notification.java          # Product interface
├── EmailNotification.java     # Concrete Product
├── SMSNotification.java       # Concrete Product
└── NotificationFactory.java   # Factory Method
```

## How to Run
1. Make sure Java 17 or above is installed
2. Open terminal in the project folder
3. Compile all files:
```
javac *.java
```
4. Run the application:
```
java Main
```

## Expected Output
```
=== Notification Management System ===
App name: NotifyApp
Same instance? true
[EMAIL] Order #1042 confirmed.
[SMS]   Order #1042 confirmed.
[EMAIL] Your password has been reset.
[SMS]   Your OTP is 847201
```

## Module Details
- **Module:** ICT431-2 Object Oriented Design Patterns and Principals
- **University:** Uva Wellassa University
- **Assignment Weight:** 40%
