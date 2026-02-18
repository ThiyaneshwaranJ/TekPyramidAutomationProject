package DB_Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.naming.spi.DirStateFactory.Result;

import com.mysql.jdbc.Driver;
public class DataBaseUtility1 {
	Connection conn;
	public void getdbConnection(String url,String uname,String password) throws SQLException{
		try {
			Driver driver = new com.mysql.jdbc.Driver();
			DriverManager.registerDriver(driver);
			conn=DriverManager.getConnection(url,uname,password);	
		}catch(Exception e) {
		}}
		public void getdbConnection()  throws Exception {
			try {
				Driver driver= new Driver();
				DriverManager.registerDriver(driver);
				conn=DriverManager.getConnection("");
			}catch(Exception e) {
			}}
		public void closedbConnection()  throws Exception{
			try {
				conn.close();
			}catch(Exception e) {
			}}
			public ResultSet executeselectQuery(String query)  throws Exception{
				ResultSet res=null;
				try {
					Statement state=conn.createStatement();
					res=state.executeQuery(query);
				}catch(Exception e) {
					
				}
				return res;}
			public int executenonselectQuery(String query)  throws Exception{
				int result = 0;
				try {
					Statement state=conn.createStatement();
					result=state.executeUpdate(query);
				}catch(Exception e) {
				
				}
				return result;
				}
				
			
		
			
		
		
	

	

}
