package stmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class stmt_executeQuery {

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
			
			//1) cannot use ddl with executeQuery()
//			String ddl = "CREATE TABLE Employee (emp_no INT PRIMARY KEY, e_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null,c_id Int, foreign key(c_id) references company(c_id),dept_no int, foreign key(dept_no) references department(dept_no) )";		
////		stmt.executeQuery(ddl); //SQLException
//			stmt.execute(ddl); //so I use execute()
			
			//   (2) DML with executeQuery()
			// 1) not accept dml
//			String qry = "insert into Employee values(2134,'adams',default,2134567890,2,20)";
//			stmt.executeQuery(qry);
			// so I use execute()
//			String qry = "insert into Employee values(2134,'adams',default,2134567890,2,20)";
//			stmt.execute(qry);
//			String qry1 = "insert into Employee values(3124,'sumith','delhi',3214567890,1,30)";
//			stmt.execute(qry1);
			
			
			//executeQuery() with DQL
			rs= stmt.executeQuery("SELECT * FROM employee");

			    while(rs.next()) {
			        System.out.println(rs.getInt("emp_no"));
			        System.out.println(rs.getString("e_name"));
			        System.out.println(rs.getString("loc"));
			        System.out.println(rs.getLong("cont_num"));
			        System.out.println(rs.getString("c_id"));
			        System.out.println(rs.getString("dept_no"));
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
