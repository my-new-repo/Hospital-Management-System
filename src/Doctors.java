import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Doctors {
    private Connection con;

    public Doctors(Connection con) {
        this.con = con;
    }

    public void viewDoctors() throws Exception {
        PreparedStatement ps = con.prepareStatement("select * from Doctors");
        ResultSet rs = ps.executeQuery();
        System.out.println("Doctors:");
        System.out.println("+----------------+---------------+--------------------------+");
        System.out.println("| Doctors Id     | Name          | Specialization           |");
        System.out.println("+----------------+---------------+--------------------------+");

        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String specilazation=rs.getString("specilazation");
            System.out.printf("|%-16s|%-15s|%-26s| \n", id,name,specilazation);
            System.out.println("+----------------+---------------+--------------------------+");

        }
    }

    public boolean getDoctorsByid(int id) throws Exception
    {
        PreparedStatement ps = con.prepareStatement("select * from Doctors where id=? ");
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
