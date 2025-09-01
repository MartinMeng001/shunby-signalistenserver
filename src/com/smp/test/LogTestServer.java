package com.smp.test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogTestServer {
	private static int disableLog = 0;
	private static String logfilename = "";
	protected static String checkDirectory(int type) {
		if("".equals(logfilename)) {
			String catalinaBase = System.getProperty("catalina.base");
			logfilename = catalinaBase + "/logs/";
		}

		Date currentDate = new Date();
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		String formatterDate = dateFormat.format(currentDate);
		String filename = logfilename+"Log_"+formatterDate+".txt";
		if(type==1)filename = logfilename+"Log_Debug_"+formatterDate+".txt";
		//System.out.println("Logfilename = "+filename);
		return filename;
	}
	public static void WriteRunLog(String content) {
		String filename = checkDirectory(0);
		Date now = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		BufferedWriter out = null;
		try {
			boolean beAppend = checkFileLength(filename);
			out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filename, beAppend)));
			out.write(df.format(now) + "    " + content + "\r\n");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	public static void WriteDebugLog(String content) {
		String filename = checkDirectory(1);
		Date now = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		BufferedWriter out = null;
		try {
			boolean beAppend = checkFileLength(filename);
			out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filename, beAppend)));
			out.write(df.format(now) + "    " + content + "\r\n");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	public static void WriteRunLog2(String content) {
		String filename = checkDirectory(0);
		Date now = new Date();
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		BufferedWriter out = null;
		try {
			boolean beAppend = checkFileLength(filename);
			out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filename, beAppend)));
			out.write(df.format(now) + "    " + content + "\r\n");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	protected static boolean checkFileLength(String filename) {
		File file = new File(filename);
		if(file.length()> 1024*1024*200) {
			return false;
		}
		return true;
	}
}
