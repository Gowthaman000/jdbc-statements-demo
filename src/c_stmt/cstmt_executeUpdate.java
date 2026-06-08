package c_stmt;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class cstmt_executeUpdate {

	public static void main(String[] args) {
		Connection con =null;
		CallableStatement c_stmt = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("loaded successfully");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_cstmt?user=root&password=admin");
			System.out.println("establish connection success");
			
			//prepareCall()   takes argument as query or empty string
			
			// (1)executeUpdate() with ddl returns affected records 
//			c_stmt = con.prepareCall("");
//			String ddl = "CREATE TABLE Doctor (D_id INT PRIMARY KEY, D_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null,H_id INT, foreign key(H_id) references Hospital(H_id) )";
//			c_stmt.executeUpdate(ddl);  //0
			
			// (2) executeUpdate() with dml returns affected records
			//1) empty string and qry
//			c_stmt = con.prepareCall("");
//			String qry = "insert into Doctor values(101,'saravanan',default,1234567890,1)";
//			c_stmt.executeUpdate(qry);
			
			//2) qry and empty string
//			String qry = "insert into Doctor values(102,'sasi','mumbai',2134567890,1)";
//			c_stmt = con.prepareCall(qry);
//			c_stmt.executeUpdate(qry);
			
			//3) callable statement with placeholder
//			String qry = "insert into Doctor values(?,?,?,?,?)";
//			c_stmt=con.prepareCall(qry);
//			c_stmt.setInt(1, 103);
//			c_stmt.setString(2, "abi");
//			c_stmt.setString(3, "goa");
//			c_stmt.setLong(4, 3124567890L);
//			c_stmt.setInt(5, 2);
//			c_stmt.executeUpdate();
			
			//executeUpdate() not takes dql as argument

		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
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
