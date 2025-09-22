package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class jdbc4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Connection con=null;
		//Statement stat;
		PreparedStatement pres;
		//ResultSet res;
		
		String url="jdbc:mysql://localhost:3306/employee";
		String username="root";
		String password ="Mysql@6305";
		System.out.println("enter the id");
		int n=sc.nextInt();
		
		
		String select_qurey="delete from student where id=?";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("connecctin is driverd");
			con=DriverManager.getConnection(url,username,password);
			System.out.println("established the connection ");
			pres=con.prepareStatement(select_qurey);
			pres.setInt(1, n);
		
			
			int s=pres.executeUpdate();
			System.out.println(s);
		
			
		}
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		
		catch (Exception e) {
				// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
