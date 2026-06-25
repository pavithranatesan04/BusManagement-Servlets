package com.wipro.bus.dao;

import java.util.*;
import java.sql.*;
import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.util.DBUtil;

public class ScheduleDAO {
	
	public String
	createSchedule(ScheduleBean
	scheduleBean) {
		String output = "FAIL";
		try {
			Connection conn = DBUtil.getDBConnection();
			String query = "INSERT INTO SCHEDULE_TBL values(?,?,?,?,?)" ;
			PreparedStatement ps = conn.prepareStatement(query);
			
			ps.setString(1, scheduleBean.getScheduleId());
			ps.setString(2, scheduleBean.getSource());
			ps.setString(3, scheduleBean.getDestination());
			ps.setString(4, scheduleBean.getStartTime());
			ps.setString(5, scheduleBean.getArrivalTime());
			
			int rows =  ps.executeUpdate();
			if(rows>0) { output = "SUCCESS"; } 
			ps.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return output;
	}
    
	public String
	generateID(String source,
	String destination) {
		String genScheduleId = "";
		try {
			Connection conn =  DBUtil.getDBConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT SCHEDULE_SEQ.NEXTVAL FROM DUAL");
			if(rs.next()) {
				int num = rs.getInt(1);
				String src = source.substring(0,2).toUpperCase();
				String dest = destination.substring(0,2).toUpperCase();
				genScheduleId = src + dest + num; 
			}
			rs.close();
			stmt.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return genScheduleId;
	}
	
	public ArrayList<ScheduleBean>
	viewSchedule(String
	source,String destination){
		ArrayList<ScheduleBean> scList = new ArrayList<ScheduleBean>();
		try {
			Connection conn = DBUtil.getDBConnection();
			String query = "SELECT * FROM SCHEDULE_TBL WHERE SOURCE=? AND DESTINATION=?";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1,source);
			ps.setString(2,destination);
			
			ResultSet rs= ps.executeQuery();
			while(rs.next()) {
				ScheduleBean sb = new ScheduleBean();
				sb.setScheduleId(rs.getString(1));
				sb.setSource(rs.getString(2));
				sb.setDestination(rs.getString(3));
				sb.setStartTime(rs.getString(4));
				sb.setArrivalTime(rs.getString(5));
				
				scList.add(sb);
			}
			rs.close();
			ps.close();
			conn.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return scList;
	}
}
