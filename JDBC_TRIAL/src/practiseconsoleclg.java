import java.sql.*;
import java.util.*;

public class practiseconsoleclg {
    static final String URL="jdbc:mysql://localhost:3306/console_project";
    static final String USER="root";
    static final String PASS="Harish@007";

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("--------------WELCOME--------------");
        System.out.println("Select any one number fro the operation" +
                "\n" + "1.ADD" +
                "\n" + "2.VIEW" +
                "\n" + "3.UPDATE" +
                "\n" + "4.DELETE");
        System.out.println("-----------------------------------");
        int n = sc.nextInt();
        switch (n) {
            case 1:
                addRow();
                break;
            case 2:
                selectValue();
                break;
            case 3:
                updateValue();
                break;
            case 4:
                deleteValue();
                break;
        }
    }
    static void addRow() {
        System.out.println("Where you want to add data :");
        System.out.println("1.Employee");
        System.out.println("2.Department");
        System.out.println("3.Project");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                employee();
                break;
            case 2:
                dep();
                break;
            case 3:
                pro();
                break;
        }
    }
    static void pro(){
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String insertQ="INSERT INTO Project(project_id, project_name, is_active) VALUES(?,?,?)";
            PreparedStatement psInsert=con.prepareStatement(insertQ);
            System.out.println("Enter your project_id :");
            psInsert.setInt(1,sc.nextInt());
            System.out.println("Enter project name :");
            psInsert.setString(2,sc.next());
            System.out.println("You are active(true/false) :");
            psInsert.setBoolean(3,sc.nextBoolean());
            int res= psInsert.executeUpdate();;

        } catch (Exception e) {
            System.out.println("errorproject");
        }
    }
    static void dep(){
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String insertQ="INSERT INTO Department(dep_id, dep_name) VALUES(?,?)";
            PreparedStatement psInsert=con.prepareStatement(insertQ);
            System.out.println("Enter your dep_id :");
            psInsert.setInt(1,sc.nextInt());
            System.out.println("Enter dep name :");
            psInsert.setString(2,sc.next());
            int res= psInsert.executeUpdate();;

        } catch (Exception e) {
            System.out.println("errordep");
        }
    }
    static void employee(){
        try {
            Connection con=DriverManager.getConnection(URL, USER, PASS);
            String insertQ = "INSERT INTO Employee(empname, email_id, mobile_no, city, state, date_of_join, department_id, project_id, is_status, experience) VALUES(?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement psInsert=con.prepareStatement(insertQ);
            System.out.println("Enter your name :");
            psInsert.setString(1,sc.next());
            System.out.println("Enter your email :");
            psInsert.setString(2,sc.next());
            System.out.println("Enter your Mobile number :");
            psInsert.setString(3,sc.next());
            System.out.println("Enter your city :");
            psInsert.setString(4,sc.next());
            System.out.println("Enter your state :");
            psInsert.setString(5,sc.next());
            System.out.println("Enter your date of joining :");
            psInsert.setString(6,sc.next());
            System.out.println("Enter you dep_id :");
            psInsert.setInt(7,sc.nextInt());
            System.out.println("Enter your project_id :");
            psInsert.setInt(8,sc.nextInt());
            System.out.println("Enter your status :");
            psInsert.setBoolean(9,sc.nextBoolean());
            System.out.println("Enter your experience :");
            psInsert.setInt(10,sc.nextInt());
            int res= psInsert.executeUpdate();
        } catch (Exception e) {
            System.out.print("errordep");
        }
    }
    static void selectValue() {
        System.out.println("Which table you want to view :");
        System.out.println("1.Employee");
        System.out.println("2.Department");
        System.out.println("3.Project");
        System.out.println("4.Select by empid");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                employeeSelect();
                break;
            case 2:
                depSelect();
                break;
            case 3:
                proSelect();
                break;
            case 4:
                empidselect();
                break;
        }
    }
    static void employeeSelect(){
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String insertQ="SELECT * FROM Employee";
            Statement st= con.createStatement();
            ResultSet rs=st.executeQuery(insertQ);
            System.out.println("Employee Records:");
            System.out.println("-------------------------");
            while(rs.next()){
                int id=rs.getInt("empid");
                String name =rs.getString("empname");
                String email=rs.getString("email_id");
                String mobile=rs.getString("mobile_no");
                String city=rs.getString("city");
                String state=rs.getString("state");
                String date=rs.getString("date_of_join");
                
                int exp=rs.getInt("experience");

                String q="SELECT  FORM Employee "

                System.out.println("ID :"+id);
                System.out.println("Name :"+name);
                System.out.println("Email :"+email);
                System.out.println("Moblie :"+mobile);
                System.out.println("City :"+city);
                System.out.println("State :"+state);
                System.out.println("Date of joining :"+date);
                System.out.println("Experienc :"+exp);

                System.out.println("-------------------------");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("errorselectemp");
        }
    }
    static void depSelect(){
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String insertQ="SELECT * FROM Department";
            Statement st= con.createStatement();
            ResultSet rs=st.executeQuery(insertQ);
            System.out.println("Department Records:");
            System.out.println("-------------------------");
            while(rs.next()){
                int id=rs.getInt("dep_id");
                String name =rs.getString("dep_name");


                System.out.println("ID :"+id);
                System.out.println("Name :"+name);

                System.out.println("-------------------------");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("errorselectdep");
        }
    }
    static void proSelect(){
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String insertQ="SELECT * FROM Project";
            Statement st= con.createStatement();
            ResultSet rs=st.executeQuery(insertQ);
            System.out.println("Project Records:");
            System.out.println("-------------------------");
            while(rs.next()){
                int id=rs.getInt("project_id");
                String name =rs.getString("project_name");
                boolean active=rs.getBoolean("is_active");



                System.out.println("ID :"+id);
                System.out.println("Name :"+name);
                System.out.println("Active :"+active);


                System.out.println("-------------------------");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("errorselectpro");
        }
    }
    static void empidselect(){
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String insertQ="SELECT * FROM Employee WHERE empid=?";
            PreparedStatement psSelect=con.prepareStatement(insertQ);
            System.out.println("Enter a id to view employees data :");
            psSelect.setInt(1,sc.nextInt());
            ResultSet rs=psSelect.executeQuery();
            System.out.println("Employee Records:");
            System.out.println("-------------------------");
            while(rs.next()){
                int id=rs.getInt("empid");
                String name =rs.getString("empname");
                String email=rs.getString("email_id");
                String mobile=rs.getString("mobile_no");
                String city=rs.getString("city");
                String state=rs.getString("state");
                String date=rs.getString("date_of_join");
                int exp=rs.getInt("experience");

                System.out.println("ID :"+id);
                System.out.println("Name :"+name);
                System.out.println("Email :"+email);
                System.out.println("Moblie :"+mobile);
                System.out.println("City :"+city);
                System.out.println("State :"+state);
                System.out.println("Date of joining :"+date);
                System.out.println("Experienc :"+exp);

                System.out.println("-------------------------");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("errorselectemp"+e);
        }
    }
    static void updateValue() {
        System.out.println("By which value you want to update :");
        System.out.println("1.Empname");
        System.out.println("2.Mobile_no");
        System.out.println("3.City");
        System.out.println("4.State");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                empnameupdate();
                break;
            case 2:
                mobileupdate();
                break;
            case 3:
                cityupdate();
                break;
            case 4:
                stateupdate();
                break;
        }
    }

    static void empnameupdate() {
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String updateQ="UPDATE Employee SET empname=? WHERE empid=?";
            PreparedStatement psUpdate=con.prepareStatement(updateQ);
            System.out.println("Name to be changed in basics of empid :");
            psUpdate.setString(1,sc.next());
            System.out.println("Empid to be to changed :");
            psUpdate.setInt(2,sc.nextInt());
            int res=psUpdate.executeUpdate();
        } catch (Exception e) {
            System.out.println("errorinupdatename");
        }
    }
    static void mobileupdate() {
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String updateQ="UPDATE Employee SET mobile_no=? WHERE empid=?";
            PreparedStatement psUpdate=con.prepareStatement(updateQ);
            System.out.println("Mobile number to be changed in basics of empid :");
            psUpdate.setString(1,sc.next());
            System.out.println("Empid to be to changed :");
            psUpdate.setInt(2,sc.nextInt());
            int res=psUpdate.executeUpdate();
        } catch (Exception e) {
            System.out.println("errorinupdatemobile");
        }
    }
    static void cityupdate() {
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String updateQ="UPDATE Employee SET city=? WHERE empid=?";
            PreparedStatement psUpdate=con.prepareStatement(updateQ);
            System.out.println("Name city to be changed in basics of empid :");
            psUpdate.setString(1,sc.next());
            System.out.println("Empid to be to changed :");
            psUpdate.setInt(2,sc.nextInt());
            int res=psUpdate.executeUpdate();
        } catch (Exception e) {
            System.out.println("errorinupdatecity");
        }
    }
    static void stateupdate() {
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String updateQ="UPDATE Employee SET state=? WHERE empid=?";
            PreparedStatement psUpdate=con.prepareStatement(updateQ);
            System.out.println("Name state to be changed in basics of empid :");
            psUpdate.setString(1,sc.next());
            System.out.println("Empid to be to changed :");
            psUpdate.setInt(2,sc.nextInt());
            int res=psUpdate.executeUpdate();
        } catch (Exception e) {
            System.out.println("errorinupdatestate");
        }
    }
    static void deleteValue() {
        try{
            Connection con=DriverManager.getConnection(URL,USER,PASS);
            String deleteQ="DELETE FROM Employee WHERE empid=?";
            PreparedStatement psDelete=con.prepareStatement(deleteQ);
            System.out.println("Delete the employee by empid :");
            psDelete.setInt(1,sc.nextInt());

            int res=psDelete.executeUpdate();
        } catch (Exception e) {
            System.out.println("errorindelete");
        }
    }
}
