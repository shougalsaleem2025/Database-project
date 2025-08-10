package databasecsc380;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Connect {

    public static class Employee {
        private Connection connection;

        public Employee(Connection connection) {
            this.connection = connection;
        }

        public void insertEmployee() throws SQLException {
            Scanner scanner = new Scanner(System.in);
            //if(!scanner.hasNext()) {return;}
            	
            System.out.print("Enter employee ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter employee first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter employee last name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter employee phone number: ");
            String phoneNumber = scanner.nextLine();

            PreparedStatement statement = connection.prepareStatement("INSERT INTO employee (Id, Fname, Lname, PhoneNum) VALUES (?, ?, ?, ?)");
            statement.setString(1, id);
            statement.setString(2, firstName);
            statement.setString(3, lastName);
            statement.setString(4, phoneNumber);

            statement.executeUpdate();
            statement.close();
            scanner.close();
        }

        public void deleteEmployee() throws SQLException {
            Scanner scanner = new Scanner(System.in);
           //(!scanner.hasNext()) {return;}

            System.out.print("Enter employee ID: ");
            String id = scanner.nextLine();

            PreparedStatement statement = connection.prepareStatement("DELETE FROM EMPLOYEE WHERE Id = ?");
            statement.setString(1, id);

            statement.executeUpdate();
            statement.close();
            scanner.close();
        }

        public void updateEmployee() throws SQLException {
            Scanner scanner = new Scanner(System.in);
            //if(!scanner.hasNext()) {return;}

            System.out.print("Enter employee ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter new first name: ");
            String firstName = scanner.nextLine();

            System.out.print("Enter new last name: ");
            String lastName = scanner.nextLine();

            System.out.print("Enter new phone number: ");
            String phoneNumber = scanner.nextLine();

            PreparedStatement statement = connection.prepareStatement("UPDATE EMPLOYEE SET Fname = ?, Lname = ?, PhoneNum = ? WHERE Id = ?");
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setString(3, phoneNumber);
            statement.setString(4, id);

            statement.executeUpdate();
            statement.close();
            scanner.close();
          }
        public void retrieveEmployees() throws SQLException {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM EMPLOYEE");

            while (resultSet.next()) {
                String id = resultSet.getString("Id");
                String firstName = resultSet.getString("Fname");
                String lastName = resultSet.getString("Lname");
                String phoneNumber = resultSet.getString("PhoneNum");

                System.out.println("Employee ID: " + id + ", First Name: " + firstName +
                        ", Last Name: " + lastName + ", Phone Number: " + phoneNumber);
            }

            resultSet.close();
            statement.close();
        }
    
    }

    public static class Booking {
        private Connection connection;

        public Booking(Connection connection) {
            this.connection = connection;
        }

        public void insertBooking() throws SQLException {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter booking ID: ");
            String bid = scanner.nextLine();

            System.out.print("Enter payment type: ");
            String payment = scanner.nextLine();

            System.out.print("Enter issue date (YYYY-MM-DD): ");
            String issueDate = scanner.nextLine();

            System.out.print("Enter expiry date (YYYY-MM-DD): ");
            String expiryDate = scanner.nextLine();

            System.out.print("Enter Block letter: ");
            String bLetter = scanner.nextLine();

            System.out.print("Enter Block number: ");
            String bNumber = scanner.nextLine();

            System.out.print("Enter vehicle number: ");
            String vNumber = scanner.nextLine();

            System.out.print("Enter vehicle letter: ");
            String vLetter = scanner.nextLine();

            PreparedStatement statement = connection.prepareStatement("INSERT INTO BOOKING (bid, Payment, IssueDate, ExpiryDate, BLetter, BNumber, Vnumber, VLetter) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            statement.setString(1, bid);
            statement.setString(2, payment);
            statement.setString(3, issueDate);
            statement.setString(4, expiryDate);
            statement.setString(5, bLetter);
            statement.setString(6, bNumber);
            statement.setString(7, vNumber);
            statement.setString(8, vLetter);

            statement.executeUpdate();
            statement.close();
            scanner.close();
        }

        public void deleteBooking() throws SQLException {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter booking ID: ");
            String bid = scanner.nextLine();

            PreparedStatement statement = connection.prepareStatement("DELETE FROM BOOKING WHERE bid = ?");
            statement.setString(1, bid);

            statement.executeUpdate();
            statement.close();
            scanner.close();
        }

        public void updateBooking() throws SQLException {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter booking ID: ");
            String bid = scanner.nextLine();

            System.out.print("Enter new payment type: ");
            String payment = scanner.nextLine();

            System.out.print("Enter new issue date (YYYY-MM-DD): ");
            String issueDate = scanner.nextLine();

            System.out.print("Enter new expiry date (YYYY-MM-DD): ");
            String expiryDate = scanner.nextLine();

            System.out.print("Enter new Block letter: ");
            String bLetter = scanner.nextLine();

            System.out.print("Enter new Block number: ");
            String bNumber = scanner.nextLine();

            System.out.print("Enter new vehicle number: ");
            String vNumber =scanner.nextLine();

            System.out.print("Enter new vehicle letter: ");
            String vLetter = scanner.nextLine();

            PreparedStatement statement = connection.prepareStatement("UPDATE BOOKING SET Payment = ?, IssueDate = ?, ExpiryDate = ?, BLetter = ?, BNumber = ?, Vnumber = ?, VLetter = ? WHERE bid = ?");
            statement.setString(1, payment);
            statement.setString(2, issueDate);
            statement.setString(3, expiryDate);
            statement.setString(4, bLetter);
            statement.setString(5, bNumber);
            statement.setString(6, vNumber);
            statement.setString(7, vLetter);
            statement.setString(8, bid);

            statement.executeUpdate();
            statement.close();
            scanner.close();
        }
        public void retrieveBookings() throws SQLException {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM BOOKING");

            while (resultSet.next()) {
                String bid = resultSet.getString("bid");
                String payment = resultSet.getString("Payment");
                String issueDate = resultSet.getString("IssueDate");
                String expiryDate = resultSet.getString("ExpiryDate");
                String bLetter = resultSet.getString("PLetter");
                String bNumber = resultSet.getString("PNumber");
                String vNumber = resultSet.getString("Vnumber");
                String vLetter = resultSet.getString("VLetter");

                System.out.println("Booking ID: " + bid + ", Payment: " + payment +
                        ", Issue Date: " + issueDate + ", Expiry Date: " + expiryDate +
                        ", Block Letter: " + bLetter + ", Block Number: " + bNumber +
                        ", Vehicle Number: " + vNumber + ", Vehicle Letter: " + vLetter);
            }

            resultSet.close();
            statement.close();
        }
    }
    
    public static class Veichle {
        private Connection connection;

        public Veichle(Connection connection) {
            this.connection = connection;
        }
        
        public void insertVeichle() throws SQLException {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter car number: ");
            String carNum = scanner.nextLine();

            System.out.print("Enter car letter ");
            String carLetter = scanner.nextLine();

            System.out.print("Enter employee id: ");
            String eid = scanner.nextLine();

           

            PreparedStatement statement = connection.prepareStatement("INSERT INTO veichle (carNum, carLetter, EId) VALUES (?, ?, ?)");
            statement.setString(1, carNum);
            statement.setString(2, carLetter);
            statement.setString(3, eid);
            statement.executeUpdate();
            statement.close();
            scanner.close();
        }  
    
        public void deleteVeichle() throws SQLException {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter car number: ");
            String carNum = scanner.nextLine();

            PreparedStatement statement = connection.prepareStatement("DELETE FROM veichle WHERE carNumm = ?");
            statement.setString(1, carNum);

            statement.executeUpdate();
            statement.close();
            scanner.close();
        }
    
        public void updateVeichle() throws SQLException {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Enter car number: ");
            String carNum = scanner.nextLine();

            System.out.print("Enter car letter");
            String carLetter = scanner.nextLine();

            System.out.print("Enter employee id ");
            String eid = scanner.nextLine();


            PreparedStatement statement = connection.prepareStatement("UPDATE veichle SET carLetter = ?, EId = ?,  WHERE carNum = ?");
            statement.setString(1, carLetter);
            statement.setString(2, eid);
            statement.setString(3, carNum);
           

            statement.executeUpdate();
            statement.close();
            scanner.close();
        }
        public void retrieveVeichles() throws SQLException {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM VEICHLE");

            while (resultSet.next()) {
                String carNum = resultSet.getString("carNum");
                String carLetter = resultSet.getString("carLetter");
                String eid = resultSet.getString("EId");

                System.out.println("Car Number: " + carNum + ", Car Letter: " + carLetter +
                        ", Employee ID: " + eid);
            }

            resultSet.close();
            statement.close();
        }
    
    }
    
    
    
    
    

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/parking lot", "root", "Ruyuf2003@");
            Scanner scanner = new Scanner(System.in);
            Veichle veichle = new Veichle(connection);
            Employee employee = new Employee(connection);
            Booking booking = new Booking(connection);
           // Statement statement = connection.createStatement();
           
           
           
            
            System.out.print("Are you an employee or a guest? (employee/guest): ");
            String userType = scanner.nextLine();
            if (userType.equalsIgnoreCase("employee")) {
            	
            	 while (true) {
            		 
                     System.out.println("Select an operation:");
                     System.out.println("1. Insert employee");
                     System.out.println("2. Delete employee");
                     System.out.println("3. Update employee");
                     System.out.println("4. Insert booking");
                     System.out.println("5. Delete booking");
                     System.out.println("6. Update booking");
                     System.out.println("7. insert veichle");
                     System.out.println("8. update veichle");
                     System.out.println("9. delete veichle");
                     System.out.println("10. retrieve all employee info");
                     System.out.println("11. retrieve all booking info");
                     System.out.println("12. retrieve all veichle  info");
                     System.out.println("0. Exit");

                     int choice = scanner.nextInt();
                     scanner.nextLine(); // Consume the newline character

                     switch (choice) {
                         case 1:
                             employee.insertEmployee();
                             break;
                         case 2:
                             employee.deleteEmployee();
                             break;
                         case 3:
                             employee.updateEmployee();
                             break;
                         case 4:
                             booking.insertBooking();
                             break;
                         case 5:
                             booking.deleteBooking();
                             break;
                         case 6:
                             booking.updateBooking();
                             break;
                         case 7:
                         	veichle.insertVeichle();
                         	break;
                         case 8:
                         	veichle.deleteVeichle();
                         	break;
                         case 9 :
                         	veichle.updateVeichle();
                         	break;
                         case 10:
                        	 employee.retrieveEmployees();
                             break;
                         case 11:
                        	 booking.retrieveBookings();
                          break;
                         case 12:
                        	 veichle.retrieveVeichles();
                        	 break;
                         case 0:
                             System.out.println("Exiting...");
                             scanner.close();
                             return;
                         default:
                             System.out.println("Invalid choice. Please try again.");
                     }
                 }
            	
            }
            
            else if (userType.equalsIgnoreCase("guest")) {
            
            	 while (true) {
                     System.out.println("1. Insert booking");
                     System.out.println("2. Delete booking");
                     System.out.println("3. Update booking");
                     System.out.println("4. insert veichle");
                     System.out.println("5. update veichle");
                     System.out.println("6. delete veichle");
                     System.out.println("7. retrieve all booking info");
                     System.out.println("8. retrieve all veichle  info");
                     System.out.println("0. Exit");

                     int choice = scanner.nextInt();
                     scanner.nextLine(); // Consume the newline character

                     switch (choice) {
                         case 1:
                        	 booking.insertBooking();
                             break;
                         case 2:
                        	 booking.deleteBooking();
                             break;
                         case 3:
                        	 booking.updateBooking();
                             break;
                         case 4:
                        	 veichle.insertVeichle();
                             break;
                         case 5:
                        	 veichle.deleteVeichle();
                             break;
                         case 6:
                        	 veichle.updateVeichle();
                             break;
                         case 7:
                        	 booking.retrieveBookings();
                          break;
                         case 8:
                        	 veichle.retrieveVeichles();
                        	 break;
                         case 0:
                             System.out.println("Exiting...");
                             scanner.close();
                             return;
                         default:
                             System.out.println("Invalid choice. Please try again.");
                     }
                 }
            }
            

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}