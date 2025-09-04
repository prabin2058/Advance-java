import java.sql.*;
import java.util.Scanner;
public class JDBCExample {
static final String JDBC_URL = "jdbc:mysql://localhost:3306/testdb";
static final String USER = "root"; // change if needed
static final String PASS = ""; // your MySQL password
public static void main(String[] args) {
try {
Class.forName("com.mysql.cj.jdbc.Driver");
Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASS);
Statement stmt = conn.createStatement();
Scanner sc = new Scanner(System.in);
boolean exit = false;
while (!exit) {
System.out.println("\nChoose operation:");
System.out.println("1. Insert");
System.out.println("2. Select");
System.out.println("3. Update");
System.out.println("4. Delete");
System.out.println("5. Exit");

11

System.out.print("Enter choice: ");
int choice = sc.nextInt();
sc.nextLine(); // consume newline
switch (choice) {
case 1: // Insert
System.out.print("Enter name: ");
String name = sc.nextLine();
System.out.print("Enter age: ");
int age = sc.nextInt();
sc.nextLine();
String insertSQL = "INSERT INTO students (name, age) VALUES ('" + name
+ "', " + age + ")";
stmt.executeUpdate(insertSQL);
System.out.println("Record inserted successfully!");
break;
case 2: // Select
ResultSet rs = stmt.executeQuery("SELECT * FROM students");
System.out.println("ID | Name | Age");
while (rs.next()) {
System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " +
rs.getInt("age"));
}
break;
case 3: // Update
System.out.print("Enter ID to update: ");
int updateId = sc.nextInt();
sc.nextLine();
System.out.print("Enter new name: ");
String newName = sc.nextLine();
System.out.print("Enter new age: ");
int newAge = sc.nextInt();
sc.nextLine();
String updateSQL = "UPDATE students SET name='" + newName + "', age="
+ newAge + " WHERE id=" + updateId;
stmt.executeUpdate(updateSQL);
System.out.println("Record updated successfully!");
break;
case 4: // Delete
System.out.print("Enter ID to delete: ");
int deleteId = sc.nextInt();
sc.nextLine();
String deleteSQL = "DELETE FROM students WHERE id=" + deleteId;

12

stmt.executeUpdate(deleteSQL);
System.out.println("Record deleted successfully!");
break;
case 5:
exit = true;
break;
default:
System.out.println("Invalid choice!");
}
}
stmt.close();
conn.close();
sc.close();
System.out.println("Exited program.");
} catch (Exception e) {
e.printStackTrace();
}
}
}