package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class jdbc3 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Connection con=null;
		Statement stat;
		PreparedStatement pres;
		//ResultSet res;
		
		String url="jdbc:mysql://localhost:3306/employee";
		String username="root";
		String password ="Mysql@6305";
		System.out.println("enter the number");
		int n=sc.nextInt();
		System.out.println("enter the name");
		String m=sc.next();
		System.out.println("enter the place");
		String r=sc.next();
		
		String select_qurey="insert into student(id,name,place)values(?,?,?)";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("connecctin is driverd");
			con=DriverManager.getConnection(url,username,password);
			System.out.println("established the connection ");
			pres=con.prepareStatement(select_qurey);
			pres.setInt(1, n);
			pres.setString(2,m);
			pres.setString(3,r);
			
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
