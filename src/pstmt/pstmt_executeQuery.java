package pstmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class pstmt_executeQuery {

	public static void main(String[] args) {
		Connection con =null;
		PreparedStatement p_stmt = null;
		ResultSet rs = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("loaded successfully");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_pstmt?user=root&password=admin");
			System.out.println("establish connection success");
			
			//prepareStatement()   takes argument as query is mandatory
			p_stmt = con.prepareStatement("");
			System.out.println("prepared statement created");
			
			//1) cannot use ddl with executeQuery()
//			String ddl = "CREATE TABLE Student(s_id INT PRIMARY KEY, s_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null,I_id Int, foreign key(I_id) references Institute(I_id),T_id Int, foreign key(T_id) references Teacher(T_id) )";
////			p_stmt.executeQuery(ddl); //ddl not accept by executeQuery()
//			p_stmt.execute(ddl); //so I use execute()
			
			//2) cannot use DML with executeQuery()
//			String qry = "insert into Student values(6201,'vel_murugan',default,1234567890,1,101)";
////			p_stmt.executeQuery(qry); //DML not accept by executeQuery()
//			p_stmt.execute(qry); //so I use execute()
			
			//3) executeUpdate with DQL
			rs= p_stmt.executeQuery("SELECT * FROM Student");

		    while(rs.next()) {
		        System.out.println(rs.getInt("s_id"));
		        System.out.println(rs.getString("s_name"));
		        System.out.println(rs.getString("loc"));
		        System.out.println(rs.getLong("cont_num"));
		        System.out.println(rs.getString("I_id"));
		        System.out.println(rs.getString("T_id"));
		    }
		
		System.out.println("resultset executed");			
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
			if(rs!=null) {
				try {
					rs.close();
				}
				catch(SQLException e){
					e.printStackTrace();
				}
			}

			if(p_stmt!=null) {
				try {
					p_stmt.close();
				}
				catch(SQLException e){
					e.printStackTrace();
				}
			}
			if(con!=null) {
				try {
					con.close();
				}
				catch(SQLException e){
					e.printStackTrace();
				}
			}

		}
	}

}
