import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class HospitalMangmentSystem {

    private static final String url = "jdbc:mysql://localhost:3306/hospital ";

    private static final String username="root";

    private static final String password="root";

    public static void main(String args[]) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(url,username,password);
        Scanner sc=new Scanner(System.in);

        Patient p=new Patient( con, sc);
        Doctors d=new Doctors(con);
        while(true){
            System.out.println("HOSPITAL MANGEMENT SYSTEM");
            System.out.println("1. Add patient");
            System.out.println("2. view patients");
            System.out.println("3. view doctors");
            System.out.println("4. Book Appointment");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");
            int choice=sc.nextInt();

            switch(choice){
                case 1:
                    //Add patient
                    p.addPatient();
                    System.out.println();
                    break;
                case 2:
                    //view patient
                    p.viewPatient();
                    System.out.println();
                    break;
                case 3:
                    //view doctors
                    d.viewDoctors();
                    System.out.println();
                    break;
                case 4:
                    //Book appointment
                    bookAppointment(p,d,con,sc);
                    System.out.println();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Enter valid choice!!");
                    break;
            }
        }
    }
    public static void bookAppointment(Patient p,Doctors d,Connection con ,Scanner sc) throws Exception
    {
        System.out.println("Enter patient id:");
        int paientid=sc.nextInt();
        System.out.println("Enter Doctors id:");
        int Doctorsid=sc.nextInt();
        System.out.println("Enters appointment date (YYYY-MM-DD):");
        String appointmentdate=sc.next();

        if(p.getPatientByid(paientid) && d.getDoctorsByid(Doctorsid)){
            if(checkDcotorsavaliblity(Doctorsid,appointmentdate,con)){
                PreparedStatement ps=con.prepareStatement("insert into APPOINTMENTS( patientid,doctorid , appointment_date)values(?,?,?)");
                ps.setInt(1,paientid);
                ps.setInt(2,Doctorsid);
                ps.setString(3,appointmentdate);
                int i=ps.executeUpdate();
                if(i>0){
                    System.out.println("Apoointment booked successfully!");
                }else{
                    System.out.println("failed to book appointment!");
                }

            }else{
                System.out.println("Doctors not available in this date");
            }

        }else{
            System.out.println("Either doctors or patient doesn't exites");
        }

    }
    public static boolean checkDcotorsavaliblity(int Doctorsid,String appointmentdate ,Connection con) throws Exception
    {
        PreparedStatement ps=con.prepareStatement("select count(*) from APPOINTMENTS where doctorid =? AND appointment_date=? ");
        ps.setInt(1, Doctorsid);
        ps.setString(2,appointmentdate);
        ResultSet rs=ps.executeQuery();
        if(rs.next()){
            int count=rs.getInt(1);
            if(count==0){
                return true;
            }else{
                return false;
            }
        }
        return false;

    }
}
