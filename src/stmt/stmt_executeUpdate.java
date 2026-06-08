package stmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class stmt_executeUpdate {

	public static void main(String[] args) {
		Connection con =null;
		Statement stmt = null;

		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("loaded successfully");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_stmt?user=root&password=admin");
			System.out.println("establish connection success");
			
			//createStatement()  not have any argument
			stmt = con.createStatement();
			System.out.println("statement created");
			
			// (1) executeUpdate() takes argument as DDL, it total number of affected records
//			String ddl = "CREATE TABLE Department (dept_no INT PRIMARY KEY, d_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null,c_id INT, foreign key(c_id) references company(c_id) )";
//			System.out.println(stmt.executeUpdate(ddl)); //returns 0
			
			// (2) executeUpdate() takes argument as DML, returns total number of affected records
//			String qry1 = "insert into department values(50,'data_scicence','erode','9012345678',3)";
//			System.out.println(stmt.executeUpdate(qry1)); //return 1
//			String qry2 = "insert into department values(60,'frontend','tirupur','8123456790',2)";
//			System.out.println(stmt.executeUpdate(qry2)); // return 1
//			String qry3 = "insert into department values(70,'backend','covai','7213456890',1)";
//			System.out.println(stmt.executeUpdate(qry3)); // return 1
//			String qry4 = "insert into department values(80,'full_stack','gangavalli','6321457890',1)";
//			System.out.println(stmt.executeUpdate(qry4)); // return 1
			
			// (3) executeUpdate() takes argument as DDl, returns sql Exception
//			int res = stmt.executeUpdate("select * from department"); //cannot use select via executeUpdate()
//			System.out.println(res);  //
			
			
			System.out.println("update executed");
						
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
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
