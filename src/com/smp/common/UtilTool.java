package com.smp.common;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class UtilTool {
	
	public static boolean pingServer(String server, int timeout) {   
        BufferedReader in = null;   
        Runtime r = Runtime.getRuntime();   
        if(r==null) return false;
        String pingCommand = "ping " + server + " -n 1 -w " + timeout;   
        try {   
        	//System.out.println(pingCommand);
            Process p = r.exec(pingCommand);   
            if (p == null) {   
                return false;   
            }   
            in = new BufferedReader(new InputStreamReader(p.getInputStream()));   
            String line = null;   
            while ((line = in.readLine()) != null) {   
            	if(line.indexOf("TTL")>0) {
                //if (line.startsWith("Reply from") || line.startsWith("来自")) { 
            		in.close();
                    return true;   
                }   
            }   
            in.close();
        } catch (Exception ex) {   
            ex.printStackTrace();   
            return false;   
        } 
//        finally {   
//            try {   
//                in.close();   
//            } catch (IOException e) {   
//                e.printStackTrace();   
//            }   
//        }   
        return false;   
    }  

}