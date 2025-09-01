package com.smp.common;

import java.io.File;
import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

import serverInfo.ServerInfo;

public class TomcatPath  implements Filter {

	public void destroy() {
		// TODO Auto-generated method stub		
	}

	public void doFilter(ServletRequest arg0, ServletResponse arg1,
			FilterChain arg2) throws IOException, ServletException {
		// TODO Auto-generated method stub
		
	}
        public boolean checkDirectory(String dir){
                if(dir.toLowerCase().contains("tomcat"))return true;
                return false;
        }
	public void init(FilterConfig arg0) throws ServletException {		
		String contextPath = arg0.getServletContext().getContextPath();//上下文路径
		
		File directory = new File("..");
                                        File directory2=new File(".");
    	String path="";
	    try{
                    
	    	path = directory.getCanonicalPath().toString() ; // 获取当前项目路径
                if(checkDirectory(path)==false){
                        path=directory2.getCanonicalPath().toString() ; // 获取当前项目路径
                }
	    }catch (Exception e) {
	    	
	    }
	    
		///Common.TomcatApplicationPath = path + "\\webapps\\" + contextPath.substring(1);
		////ServerInfo.FilePath =   path + "\\webapps\\" + contextPath.substring(1) + "\\Resources\\ServerInfo\\ServerInfo.xml";
		
		Common.TomcatApplicationPath = path + "/webapps/" + contextPath.substring(1);
		ServerInfo.FilePath = path + "/webapps/" + contextPath.substring(1) + "/Resources/ServerInfo/ServerInfo.xml";
	}

}
