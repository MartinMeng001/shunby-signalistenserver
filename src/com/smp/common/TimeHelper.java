package com.smp.common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import javax.persistence.Entity;

@Entity
public class TimeHelper {
	 private static SimpleDateFormat setDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	 
	 public static String getCurrentTime(){   
	        Date currentTime = new Date();  
	        String dateString = setDateFormat.format(currentTime);   
	        return dateString;   
	    } 
	 
	 public static String getCurrentTime(Calendar cal){
	        String dateString = setDateFormat.format(cal.getTime());    
	        return dateString;
	    } 

	public static Date stringToDate(String strdate) throws ParseException
	 {
		 Calendar d11=new GregorianCalendar();	
	     Date date = setDateFormat.parse(strdate);	     
	     d11.setTime(date);
	     return  date;
	    
	 }
	
	public static String format(Date strdate){
		String dateString = setDateFormat.format(strdate);    
	    return dateString;
	}
	
	public static Date getIntervalDate(int interval)throws ParseException{
		Date currentTime = new Date(); 
    	Calendar rightNow = Calendar.getInstance();
    	rightNow.setTime(currentTime);
    	rightNow.add(Calendar.MINUTE,interval);
    	Date dt1=rightNow.getTime();
    	return dt1;
    }
	
	public static Date getDateFromIntervalDate(Date sourcedate,int interval)throws ParseException{
    	Calendar rightNow = Calendar.getInstance();
    	rightNow.setTime(sourcedate);
    	rightNow.add(Calendar.SECOND,interval);
    	Date dt1=rightNow.getTime();
    	return dt1;
    }
	
	
    public static Date SignalDate(int interval)throws ParseException{
    	String str="1970-01-01 00:00:00";
    	Date dt= setDateFormat.parse(str);	
    	Calendar rightNow = Calendar.getInstance();
    	rightNow.setTime(dt);
    	rightNow.add(Calendar.SECOND,interval);
    	Date dt1=rightNow.getTime();
    	return dt1;
    }
    
    public static Date SignalDateEx(int interval)throws ParseException{
    	String str="1970-01-01 00:00:00";
    	Date dt= setDateFormat.parse(str);	
    	TimeZone timeZone=TimeZone.getDefault();   
        //时区相对格林治时间的偏移量（毫秒） 
        int offset = timeZone.getOffset(new Date().getTime());
        
    	Calendar rightNow = Calendar.getInstance();
    	rightNow.setTime(dt);
    	rightNow.add(Calendar.SECOND,interval + offset/1000 );
    	Date dt1=rightNow.getTime();
    	return dt1;
    }
    
    public static long SignalDateStrInterval(String date)throws ParseException{
    	String str="1970-01-01 00:00:00";
    	Date dt1= setDateFormat.parse(str);	
    	Date dt2= setDateFormat.parse(date);	
    	return (dt2.getTime()/1000-dt1.getTime()/1000);    	
    }
	
    public static long SignalDateInterval(Date dt2)throws ParseException{
    	
        TimeZone timeZone=TimeZone.getDefault();   
        //时区相对格林治时间的偏移量（毫秒）
        int offset = timeZone.getOffset(new Date().getTime());

    	
    	String str="1970-01-01 00:00:00";
    	Date dt1= setDateFormat.parse(str);    	
    	return (dt2.getTime()/1000-dt1.getTime()/1000) - offset/1000;    	
    }
    
   
    public static long GetTwoDateInterval(Date dt1, Date dt2)throws ParseException{    	
    	return (dt2.getTime()/1000-dt1.getTime()/1000);    	
    }



}
