🏥 Hospital Management System

Java Swing + Oracle 21c XE + JDBC

A simple academic desktop application for hospital management.
Includes Login, Registration, Patient, Doctor, Appointment, and Billing modules.

🚀 Features

Employee Login & Registration

Patient Registration

Doctor Details Entry

Appointment Booking

Billing System

Oracle Database Integration (JDBC)

⚙️ Installation & Setup
1. Requirements

Java JDK 8+

Oracle Database 21c XE

SQL*Plus / SQL Developer

ojdbc8.jar (included in project)

2. Oracle Database Setup

Login:

sqlplus system/123@localhost/XE


Create tables:

CREATE TABLE reg(emp_id VARCHAR2(50), username VARCHAR2(50), password VARCHAR2(50));
CREATE TABLE patient(pid VARCHAR2(50), pname VARCHAR2(50), age VARCHAR2(5), disease VARCHAR2(100));
CREATE TABLE doctor(did VARCHAR2(50), dname VARCHAR2(50), specialization VARCHAR2(50));
CREATE TABLE appointment(aid VARCHAR2(50), pid VARCHAR2(50), did VARCHAR2(50));
CREATE TABLE billing(bid VARCHAR2(50), pid VARCHAR2(50), amount VARCHAR2(20));


Add sample user:

INSERT INTO reg VALUES('1001','TestUser','123');
COMMIT;

▶️ Running the Project

Go to the src folder:

cd HospitalManagementSystem/src


Compile:

javac -cp .;ojdbc8.jar *.java


Run:

java -cp .;ojdbc8.jar LogIn


Login using:

Employee ID: 1001
Password: 123

📂 Project Structure
src/
  LogIn.java
  registration.java
  EmployeeScreen.java
  PatientRegistration.java
  DoctorDetails.java
  AppointmentForm.java
  BillingForm.java
  ojdbc8.jar
