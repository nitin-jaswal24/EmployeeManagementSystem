A simple console-based Employee Management System built using Core Java, following OOP principles such as Abstraction, Inheritance, Encapsulation, and Polymorphism.

The project allows users to add employees dynamically, search records, view all employees, and export the data to a text file.

 Features
Feature	Description
 Add Employee	Add Full-time or Part-time employees using user input
 Search	Search employees by name
 View All	Display all stored employee data
 Save to File	Store employee details in employees.txt
 OOP Concepts	Uses abstraction, inheritance, polymorphism & encapsulation
 Maven Structure	Standard project structure with pom.xml
 Technologies Used

Java (JDK 11+)

Maven

Collections Framework

Streams & Lambda

File I/O

OOP Design Principles



Run the file:

src/main/java/com/example/employeems/Main.java

Run from Terminal
mvn clean install
java -cp target/employee-management-system-1.0-SNAPSHOT.jar com.example.employeems.Main

🧪 Example Console Output
===== Employee Management System =====
1. Add Employee
2. View All Employees
3. Search Employee
4. Save Data to File
5. Exit
Enter choice: 1
Enter Employee ID: 101
Enter Name: Nitin
Enter Salary: 50000
Select Type:
1. Full-Time
2. Part-Time
Employee Added Successfully!

🧩 Future Enhancements
Planned Update	Status
Database Support (MySQL + JDBC)	⏳ Planned
Update/Delete Employee	⏳ Planned
GUI version (JavaFX/Swing)	⏳ Planned
REST API using Spring Boot	⏳ Planned
CSV / JSON Storage	⏳ Planned
👨‍💻 Author

Nitin Jaswal
