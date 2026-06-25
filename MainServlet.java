package com.wipro.bus.servlets;
import java.util.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import com.wipro.bus.bean.ScheduleBean;
import com.wipro.bus.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet{
	
		public String addSchedule(HttpServletRequest request) {
			ScheduleBean bean = new ScheduleBean();
		    bean.setSource(request.getParameter("source"));
		    bean.setDestination(request.getParameter("destination"));
		    bean.setStartTime(request.getParameter("startTime"));
		    bean.setArrivalTime(request.getParameter("arrivalTime"));
		    Administrator admin = new Administrator();
		     return admin.addSchedule(bean);
		}

		public ArrayList<ScheduleBean> viewSchedule(HttpServletRequest request){
            String source = request.getParameter("source");
            String destination =request.getParameter("destination");
            Administrator adm = new Administrator();
            return adm.viewSchedule(source, destination);
        }
			
		protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
            String operation =request.getParameter("operation");
            if(operation.equals("newSchedule")){
                  String result = addSchedule(request);
                  if(result.equals("SUCCESS")){
                       response.sendRedirect("success.jsp");
                       }
                   else{
                      response.sendRedirect("errorInserting.html");
                       }
               }
            else if(operation.equals("viewSchedule")){
                  ArrayList<ScheduleBean> list =viewSchedule(request);
                  if(list == null){
                  request.setAttribute("message","No matching schedules exists! Please try again!");
                  request.getRequestDispatcher("displaySchedule.jsp").forward(request, response);
                   }
                   else{
                       request.setAttribute("scheduleList",list);
                       request.getRequestDispatcher("displaySchedule.jsp").forward(request, response);
                       }
               }
        }

}



