package jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


public class jdbc2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection con=null;
		Statement stat;
		//ResultSet res;
		
		String url="jdbc:mysql://localhost:3306/employee";
		String username="root";
		String password ="Mysql@6305";
		
		
		String select_qurey="insert into student(id,name,place)values(1,'basha','nashsa')";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("connecctin is driverd");
			con=DriverManager.getConnection(url,username,password);
			System.out.println("established the connection ");
			stat=con.createStatement();
			int s=stat.executeUpdate(select_qurey);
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
