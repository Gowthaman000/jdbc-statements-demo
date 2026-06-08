package pstmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class pstmt_executeUpdate {

	public static void main(String[] args) {
		Connection con =null;
		PreparedStatement p_stmt = null;
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			System.out.println("loaded successfully");
			
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_pstmt?user=root&password=admin");
			System.out.println("establish connection success");
			
			//prepareStatement()   takes argument as query or empty string("")
//			p_stmt = con.prepareStatement("");
//			System.out.println("prepared statement created");
			
			//executeUpdate() takes ddl as argument ===> returns int 0
//			String ddl = "CREATE TABLE Teacher (T_id INT PRIMARY KEY, T_name VARCHAR(20) not null,loc VARCHAR(50) DEFAULT 'Bangalore' not null, cont_num VARCHAR(10) unique not null, I_id Int, foreign key(I_id) references Institute(I_id) )";
//			p_stmt.executeUpdate(ddl); //returns 0
//			System.out.println("executeUpdate() ddl");
			
			//executeUpdate() takes ddl as argument ===> returns int (number of records affected)
			//1) prepareStatement("") and executeupdate query as argument
//			p_stmt = con.prepareStatement("");
//			String qry = "insert into Teacher values(101,'anandhraj',default,1234567890,2)";
//			p_stmt.executeUpdate(qry);
			
			//2) prepareStatement(qry) and executeupdate("") query as emptystring
//			String qry = "insert into Teacher values(102,'amjith','salem',2134567890,1)";
//			p_stmt = con.prepareStatement(qry);
//			p_stmt.executeUpdate();

			//3) preparedStatement() accept placeholder with executeUpdate()
//			String qry = "insert into Teacher values(?,?,?,?,?)";
//			p_stmt=con.prepareStatement(qry);
//			p_stmt.setInt(1, 103);
//			p_stmt.setString(2, "abishek");
//			p_stmt.setString(3, "goa");
//			p_stmt.setLong(4, 3124567890L);
//			p_stmt.setInt(5, 1);
//			p_stmt.executeUpdate();
			
			//executeUpdate() can't takes dql or select as argument it throws SQLException
		} 
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		finally {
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
