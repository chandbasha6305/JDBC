package jdbc1;
import jdbc1.empolyeeDet;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.mysql.cj.x.protobuf.MysqlxPrepare.Execute;

public class jdbc5 {
	private static final String url="jdbc:mysql://localhost:3306/empolyee1";
	private static final String username="root";
	private static final String password="Mysql@6305";
	private static Connection conn;
	private static PreparedStatement pst;
	private static Statement c=null;
	private static final String insert_querey="insert into Student(`id`,`name`,`gmail`,`department`,`salary`)values(?,?,?,?,?)";
	private static Scanner sc;
	
	public static void main(String[] args) {
		String s;
		sc=new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("driver is loaded ");
			conn=DriverManager.getConnection(url,username,password);
			System.out.println("connection established");
			pst=conn.prepareStatement(insert_querey);
			do {
				
				empolyeeDet e=getempolyeedetails();
				pst.setInt(1, e.getId());
				pst.setString(2, e.getName());
				pst.setString(3, e.getGmail());
				pst.setString(4, e.getDepartment());
				pst.setInt(5,e.getSalary());
				//int s1=pst.executeUpdate();
				c.addBatch();	
				//System.out.println(s1);	
				System.out.println("ADA THE EMPLOYEE DETAILS INTO A DATABASE SAY=yes/no ");
				s1=sc.next();
			}while(s.equalsIgnoreCase("yes"));
			int [] res=
				
				
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static empolyeeDet getempolyeedetails() {
		System.out.println("enter the id");
		int id=sc.nextInt();
		System.out.println("enter the name");
		String name=sc.next();
		System.out.println("enter the gmail");
		String gmail=sc.next();
		System.out.println("enter the department");
		String department=sc.next();
		System.out.println("enter teh salary");
		int salary=sc.nextInt(); 
		empolyeeDet em=new empolyeeDet(id, name, gmail, department, salary);
		return em;
	}
	

}





