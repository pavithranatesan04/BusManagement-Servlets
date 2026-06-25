package com.wipro.bus.service;
import java.util.ArrayList;

import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.dao.ScheduleDAO;
import com.wipro.bus.util.InvalidInputException;
public class Administrator {
     public String addSchedule(ScheduleBean scheduleBean) {
    	 try {
    	if(scheduleBean == null) {
    		throw new InvalidInputException();
    	}
        String src = scheduleBean.getSource();
        String dest = scheduleBean.getDestination();
        if(src == null || dest == null ||src.trim().equals("") || dest.trim().equals("")) {
                 throw new InvalidInputException();
             }
        if(src.length() < 2 || dest.length() < 2){
                 throw new InvalidInputException();
             }
        if(src.equalsIgnoreCase(dest)) {
        	return "Source and Destination SAME";
        }
        ScheduleDAO dao = new ScheduleDAO();
        String scheduleId = dao.generateID(src, dest);
        scheduleBean.setScheduleId(scheduleId);
        String result = dao.createSchedule(scheduleBean);
        return result;   
    	 }
    	 catch(InvalidInputException e) {
    		 return e.toString();
    	 }
    	 
    }

    public ArrayList<ScheduleBean> viewSchedule(String source, String destination) {
    	ScheduleDAO dao = new ScheduleDAO();
        ArrayList<ScheduleBean> scList =dao.viewSchedule(source, destination);
        if(scList.isEmpty()){
            return null;
        }
        return scList;
    }

}
