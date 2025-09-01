/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smp.test;

import java.io.BufferedReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Martin Meng
 */
public class HttpRequestTest {
   	public static String sendGet(String url, String param) {
		String result = "";
		BufferedReader in=null;
		try {
			//String urlNameString=url+"?"+param;
			String urlNameString=url+param;
			System.out.println(urlNameString);
			URL readUrl = new URL(urlNameString);
			URLConnection connection = readUrl.openConnection();
			connection.setRequestProperty("accept", "*/*");
			connection.setRequestProperty("connection", "Keep-Alive");
			connection.setRequestProperty("user-agent", "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
			connection.setConnectTimeout(1000);
			connection.connect();
			Map<String, List<String>> map=connection.getHeaderFields();
			for(String key:map.keySet()) {
				System.out.println(key+"--->"+map.get(key));
			}
			//connection.getConnectTimeout();
			//System.out.println("Length="+connection.getContentLengthLong());
//			in=new BufferedReader(new InputStreamReader(readUrl.openStream()));
//			String line;
//			while((line=in.readLine())!=null) {
//				result+=line;
//			}
			//return "";
		}catch(Exception e) {
			System.out.println("erro when send get-Request: "+e);
			e.printStackTrace();
		}finally {
			try {
				if(in!=null) {
					in.close();
				}
			}catch(Exception e2) {
				e2.printStackTrace();
			}
		}
		return result; 
        }
}
