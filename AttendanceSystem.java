import java.sql.*;
import java.util.Scanner;

public class AttendanceSystem {
    static final String DB_URL = "jdbc:mysql://localhost:3306/attendance_db";
    static final String USER = "root";
    static final String PASS = "password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            System.out.println("Connected to Database!");

            while (true) {
                System.out.println("\n1. Add Student\n2. Mark Attendance\n3. View Attendance\n4. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();
                        addStudent(conn, name);
                        break;
                    case 2:
                        System.out.print("Enter Student ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Status (Present/Absent): ");
                        String status = sc.nextLine();
                        markAttendance(conn, id, status);
                        break;
                    case 3:
                        viewAttendance(conn);
                        break;
                    case 4:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void addStudent(Connection conn, String name) throws SQLException {
        String sql = "INSERT INTO students(name) VALUES(?)";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, name);
        stmt.executeUpdate();
        System.out.println("Student added successfully!");
    }

    static void markAttendance(Connection conn, int id, String status) throws SQLException {
        String sql = "INSERT INTO attendance(student_id, status, date) VALUES(?, ?, CURDATE())";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.setString(2, status);
        stmt.executeUpdate();
        System.out.println("Attendance marked!");
    }

    static void viewAttendance(Connection conn) throws SQLException {
        String sql = "SELECT s.id, s.name, a.status, a.date FROM students s JOIN attendance a ON s.id = a.student_id";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
            System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " +
                               rs.getString("status") + " | " + rs.getDate("date"));
        }
    }
}
// class AttendanceSystem
// {
//      static void rahul()
//     {
//         System.out.print("hello krishna"+ (6+7));
//     }
//     public static void main(String args[])
//     {
//          //class name  object = new class name
//         rahul(); // object.method name
//     }
// }

// class Arr
// {
// 	 static void hari()
// {
// 	int a[] = new int [7];
// 	a[0] = 10;
// 	a[1] = 20;
// 	a[2] = 30;
// 	a[3] = 40;
// 	a[4] = 50;
// 	a[5] = 60;
// 	a[6] = 70;
// 	a[7] = 80;
// 	for(int i = 0; i<6; i++)
// {
// 	System.out.println(a[i]);
// }

// }
// 	public static void main(String []args)
// {
// 	hari();
// }
// }
