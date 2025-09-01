package com.smp.common;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.ServletActionContext;

public class NoAuthority {
	
	@SuppressWarnings("unchecked")
	public static void NoAuth() throws IOException
	{
		 Map map = new HashMap();
		 map.put("status",200);			
		 writeJson(map);	
	}
	
	@SuppressWarnings("unchecked")
	public static void NoLogin() throws IOException
	{
		 Map map = new HashMap();
		 map.put("status",100);			
		 writeJson(map);	
	}
	

	public static void  writeJson(Object _object) throws IOException{
		//Gson g=new Gson();
		HttpServletResponse response = ServletActionContext.getResponse();
		response .setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();
		//out.print(g.toJson(_object));
		out.flush();
		out.close();
		}
}
