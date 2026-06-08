package stmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class stmt_execute {

	public static void main(String[] args) {
		Connection con =null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("loaded successfully");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_stmt?user=root&password=admin");
			System.out.println("establish connection success");
			
			//createStatement()  not have any argument
			stmt = con.createStatement();
			System.out.println("statement created");
			
			// (1) execute() takes argument as DDL, it return false   // when we use s.o.pln(); it returns true or false
			
			//1)create database
//			String d = "create database jdbc_stmt ";
//			stmt.execute(d);
//			System.out.println("database created");
			
			//2) create table
//			String ddl = "CREATE TABLE company (c_id INT PRIMARY KEY, c_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null,establish_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP )";
//			stmt.execute(ddl);
//			System.out.println("table created");
			
			// (2) execute() takes argument as DML, it return false
			//1) insert value dml
//			String qry = "insert into company values(01,'JSPIDERS',default,0123456789,default)";
//			stmt.execute(qry1);
			
			//2) 
//			String qry1 = "insert into company values(02,'QSPIDERS','VELACHERY',1023456789,default)";
//			String qry2 = "insert into company values(03,'Py_SPIDERS','BTM',2013456789,default)";
//			stmt.execute(qry1);
//			stmt.execute(qry2);
//			System.out.println("value inserted DML execute");
			
			// (3) execute() takes argument as DQL, it return true
	
			boolean res = stmt.execute("SELECT * FROM company");
			System.out.println(res);   // true

			if(res) {
			     rs = stmt.getResultSet();  

			    while(rs.next()) {
			        System.out.println(rs.getInt(1));
			        System.out.println(rs.getString("c_name"));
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

			if(stmt!=null) {
				try {
					stmt.close();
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
