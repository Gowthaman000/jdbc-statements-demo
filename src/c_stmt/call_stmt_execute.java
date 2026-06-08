package c_stmt;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class call_stmt_execute {

	public static void main(String[] args) {
		Connection con = null;
		CallableStatement c_stmt = null;
		ResultSet rs = null;

		
		//DQL
		String qry1 = "insert into student_cs values (02,'Sathiya',23) ";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("loaded successfully");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_cstmt?user=root&password=admin");
			System.out.println("connection established");
			
			//prepareCall()   takes argument as query is mandatory
			
			// execute() takes argument as DDL, it return false
			//1) database created
//			String db ="create database jdbc_cstmt";
//			c_stmt=con.prepareCall(db);
//			c_stmt.execute();
			
			//2) table created   //DDL
//			String ddl = "CREATE TABLE Hospital (H_id INT PRIMARY KEY, H_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null, establish_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP )";
//			c_stmt=con.prepareCall(ddl);
//			c_stmt.execute();
			
			// execute() takes argument as DML, it return false
//			String dml = "insert into hospital values(01,'GH',default,0123456789,default)";
//			c_stmt=con.prepareCall(dml);
//			c_stmt.execute();
//			
//			String dml1 = "insert into hospital values(02,'malar','chennai',1023456789,default)";
//			c_stmt=con.prepareCall(dml1);
//			c_stmt.execute();
//			
//			String dml2 = "insert into hospital values(04,'raj','covai',3012456789,default)";
//			c_stmt=con.prepareCall(dml2);
//			c_stmt.execute();
			
			// execute() takes argument as DQL, it return true
			c_stmt=con.prepareCall("");
			boolean res = c_stmt.execute("SELECT * FROM hospital");
			System.out.println(res);   // true

			if(res) {
			     rs = c_stmt.getResultSet();  

			    while(rs.next()) {
			        System.out.println(rs.getInt("H_id"));
			        System.out.println(rs.getString("H_name"));
			        System.out.println(rs.getString("loc"));
			        System.out.println(rs.getLong("cont_num"));
			        System.out.println(rs.getString("establish_date"));
			    }
			}
			System.out.println("resultset executed");
			
		}
		catch(ClassNotFoundException|SQLException e) {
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
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

}
