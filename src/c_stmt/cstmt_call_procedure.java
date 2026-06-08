package c_stmt;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class cstmt_call_procedure {

	public static void main(String[] args) {
		Connection con = null;
		CallableStatement c_stmt = null;
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_cstmt?user=root&password=admin");   
			c_stmt = con.prepareCall("");
			
			// 1) create table
//			String qry = "create table IT_Try(It_id int primary key, it_name varchar(20) not null, skill varchar(20) not null, c_no VARCHAR(10) CHECK (LENGTH(c_no) = 10),loc varchar(20) not null unique)"; 
//			c_stmt.execute(qry);
//			System.out.println("table created");
			
			// 2) create stored procedure    (IN)
//			String stored = "CREATE PROCEDURE addIT_Try(" +"IN It_id INT, IN it_name VARCHAR(20), IN skill VARCHAR(20), IN c_no varchar(10), IN loc VARCHAR(20)) " +"BEGIN " +"INSERT INTO IT_try VALUES(It_id, it_name, skill, c_no, loc); " +"END";
//			c_stmt.execute(stored);
//			System.out.println("stored procedure executed");
			
			//3) call insert procedure
//			c_stmt=con.prepareCall("{call addIT_Try(?,?,?,?,?)}");
//			c_stmt.setInt(1, 101);
//			c_stmt.setString(2,"Gowtham");
//			c_stmt.setString(3,"Java Backend");
//			c_stmt.setString(4, "7358841138");
//			c_stmt.setString(5, "salem");
//			
//			c_stmt.execute();
//			System.out.println("value inserted");
			
			// 4) Create count procedure   (OUT)
//			c_stmt.execute("DROP PROCEDURE IF EXISTS getIT_TryCount");
//
//			String countProc = "CREATE PROCEDURE getIT_TryCount(OUT total INT) " +
//			        "BEGIN " +
//			        "SELECT COUNT(*) INTO total FROM IT_Try; " +
//			        "END";
//
//			c_stmt.execute(countProc);
//			System.out.println("count procedure executed");
			
			// 5) call count procedure
//			 c_stmt = con.prepareCall("{CALL getIT_TryCount(?)}");
//			 c_stmt.registerOutParameter(1, Types.INTEGER);
//			 c_stmt.execute();
//			 int count = c_stmt.getInt(1);
//	         System.out.println("Total records: " + count);
//	         System.out.println("call count procedure");
			
			//6) INOUT
			String inout = "CREATE PROCEDURE modifyName(INOUT name VARCHAR(20)) " +
		               "BEGIN " +
//		               "SET name = UPPER(name); " +
		               "SET name = concat(name,'an'); " +
		               "END";
			c_stmt.execute("DROP PROCEDURE IF EXISTS modifyName");  // optional but safe
			c_stmt.execute(inout);
			System.out.println("Inout created");
			
			//7) INOUT Call
			c_stmt = con.prepareCall("{CALL modifyName(?)}");
			c_stmt.setString(1, "Gowtham");
			c_stmt.registerOutParameter(1, Types.VARCHAR);
			c_stmt.execute();
			String updated = c_stmt.getString(1);
			System.out.println("Updated contact: " + updated);
			 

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
				catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}
}
