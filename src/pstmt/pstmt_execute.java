package pstmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class pstmt_execute {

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
			
			// execute() takes argument as DDL, it return false
			//1) database created
//			String db = "create database jdbc_pstmt";
//			p_stmt = con.prepareStatement(db);
//			p_stmt.execute();
			
			//2) table created
//			String ddl = "CREATE TABLE Institute (I_id INT PRIMARY KEY, I_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null,establish_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP )";
//			p_stmt = con.prepareStatement(ddl);
//			p_stmt.execute();
			
			// execute() takes argument as DML, it return false
			//1) prepareStatement() HAVE EMPTY STRING, DML Query pass in execute()
//			String dml = "insert into institute values(01,'JSPIDERS',default,0123456789,default)";
//			p_stmt = con.prepareStatement("");
//			p_stmt.execute(dml);
			
			//2) prepareStatement() have DML Query as argument, execute() empty
//			String dml = "insert into institute values(02,'QSPIDERS','Chennai',1023456789,default)";
//			p_stmt = con.prepareStatement(dml);
//			p_stmt.execute();
			
			// execute() takes argument as DQL, it return true
			p_stmt = con.prepareStatement("");
			System.out.println("prepared statement created");

			boolean res = p_stmt.execute("SELECT * FROM institute");
			System.out.println(res);   // true
			System.out.println("execute success");

			if(res) {
			     rs = p_stmt.getResultSet();  

			    while(rs.next()) {
			        System.out.println(rs.getInt("i_id"));
			        System.out.println(rs.getString("i_name"));
			        System.out.println(rs.getString("loc"));
			        System.out.println(rs.getLong("cont_num"));
			        System.out.println(rs.getString("establish_date"));
			    }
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
