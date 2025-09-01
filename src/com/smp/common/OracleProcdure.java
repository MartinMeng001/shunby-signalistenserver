package com.smp.common;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;


import oracle.jdbc.driver.OracleDriver;

public class OracleProcdure {
	
	public Connection getConnecion() throws ClassNotFoundException, SQLException{
		Class.forName("oracle.jdbc.driver.OracleDriver");
		String url ="jdbc:oracle:thin:@192.168.9.119:1521:itop";
		java.util.Properties prop = new Properties();
		return DriverManager.getConnection(url,"smp","123456");
	}
	
	public List getSelectList2(){
		Connection conn = null;
		PreparedStatement psmt = null;
		java.sql.CallableStatement call = null;
		ResultSet rs = null;
		OracleProcdure oracleUils = new OracleProcdure();
		List data = new java.util.ArrayList();
		
		try {
			conn = oracleUils.getConnecion();
			call = conn.prepareCall("{call TEST.TESTPROC(?)}");
			call.registerOutParameter(1, oracle.jdbc.OracleTypes.CURSOR);
			call.execute();
			rs = (ResultSet) call.getObject(1);
			while(rs.next()){
				System.out.println(rs.getString(5));
			}
			
			if(rs!=null)
				rs.close();
			if(call!=null)
				call.close();
			if(conn!=null)
				conn.close();
		} catch (ClassNotFoundException e) {
			//LOGGER.error(e);
		} catch (SQLException e) {
			//LOGGER.error(e);
		}
		return null;
	}
	
	public List getSelectList(){
		Connection conn = null;
		PreparedStatement psmt = null;
		java.sql.CallableStatement call = null;
		ResultSet rs = null;
		OracleProcdure oracleUils = new OracleProcdure();
		List data = new java.util.ArrayList();
		
		try {
			conn = oracleUils.getConnecion();  
			//proc = conn.prepareCall("{ call pag_DetectionDataStatistics.p_Statistics(?,?,?,?,?) }");   
			String procedure = "{call pag_DetectionDataStatistics.p_Statistics(?,?,?,?,?)}"; 
			call = conn.prepareCall(procedure);
			call.setString(1, "1,2");
			call.setString(2, "2011-10-06 00:00:00");
			call.setString(3, "2011-10-09 00:00:00");
			call.setString(4, "2");
			call.registerOutParameter(5,oracle.jdbc.OracleTypes.CURSOR);    
			 
			call.execute();
			rs = (ResultSet) call.getObject(5);
			while(rs.next()){
				System.out.println(rs.getString(3));
			}
			
			if(rs!=null)
				rs.close();
			if(call!=null)
				call.close();
			if(conn!=null)
				conn.close();
		} catch (ClassNotFoundException e) {
			//LOGGER.error(e);
		} catch (SQLException e) {
			//LOGGER.error(e);
		}
		return null;
	}
	
/*	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		OracleProcdure oracleUils = new OracleProcdure();
		oracleUils.getSelectList();
	}*/

}