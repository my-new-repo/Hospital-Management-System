import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class Patient {
    private Connection con;

    private Scanner sc;

    public Patient(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    public void addPatient() throws Exception {
        System.out.print("Enter patient Name:");
        String name = sc.next();
        System.out.print("Enter patient Age:");
        int age = sc.nextInt();
        System.out.print("Enter patient Gender:");
        String gender = sc.next();

        PreparedStatement ps = con.prepareStatement("Insert into PATIENTS(name,age,gender) values(?,?,?)");
        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setString(3, gender);

        int i = ps.executeUpdate();
        if (i > 0) {
            System.out.println("Patient added successfully");
        } else {
            System.out.println("Failed to add patient");
        }
    }
    public void viewPatient() throws Exception {
        PreparedStatement ps = con.prepareStatement("select * from PATIENTS");
        ResultSet rs = ps.executeQuery();
        System.out.println("Patients:");
        System.out.println("+----------------+---------------+---------+----------------+");
        System.out.println("| Patients Id    | Name          | Age     | Gender         |");
        System.out.println("+----------------+---------------+---------+----------------+");

        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            String gender = rs.getString("gender");
            System.out.printf("|%-16s|%-15s|%-10s|%-17s| \n", id,name,age,gender);
            System.out.println("+----------------+---------------+---------+----------------+");

        }
    }

    public boolean getPatientByid(int id) throws Exception
    {
            PreparedStatement ps = con.prepareStatement("select * from PATIENTS where id=? ");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return true;
            } //else {
//                return false;
//            }

      return false;
    }

}
