package c_stmt;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class cstmt_executeQuery {

	public static void main(String[] args) {
		Connection con =null;
		CallableStatement c_stmt = null;
		ResultSet rs = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("loaded successfully");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_cstmt?user=root&password=admin");
			System.out.println("establish connection success");
			
			//prepareCall()   takes argument as query is mandatory
			c_stmt = con.prepareCall("");
			System.out.println("callable statement created");
			
			//1)DQL ====> SQLException() ===> Can not issue data manipulation statements with executeQuery().
//			String ddl = "CREATE TABLE Patient (P_id INT PRIMARY KEY, P_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null,H_Id Int, foreign key(H_id) references Hospital(H_id),D_id Int, foreign key(D_id) references Doctor(D_id) )";
////			c_stmt.executeQuery(ddl); // not accept
//			c_stmt.execute(ddl);
			
			//2) DML ====>  SQLException() ===> Can not issue data manipulation statements with executeQuery().
//			String qry = "insert into Patient values(5303,'chettimuthu','erode',3214567890,1,103)";
////			c_stmt.executeQuery(qry); //SQLException
//			c_stmt.execute(qry);  //so, I use execute()
			
			//3) DQL
			rs= c_stmt.executeQuery("SELECT * FROM Patient");

		    while(rs.next()) {
		        System.out.println(rs.getInt("P_id"));
		        System.out.println(rs.getString("P_name"));
		        System.out.println(rs.getString("loc"));
		        System.out.println(rs.getLong("cont_num"));
		        System.out.println(rs.getString("H_id"));
		        System.out.println(rs.getString("D_id"));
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

			if(c_stmt!=null) {
				try {
					c_stmt.close();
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
