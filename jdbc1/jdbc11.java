package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class jdbc11 {
	
	public static void main(String[] args) {
		Connection con=null;
		Statement stat;
		ResultSet res;
		
		String url="jdbc:mysql://localhost:3306/employee";
		String username="root";
		String password ="Mysql@6305";
		String select_qurey="Select *from student";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("connecctin is driverd");
			con=DriverManager.getConnection(url,username,password);
			System.out.println("established the connection ");
			stat=con.createStatement();
			res=stat.executeQuery(select_qurey);
		
			while(res.next()) {
				System.out.println(res.getString("id")+","+res.getString("name")+","+res.getString("place"));
			}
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
