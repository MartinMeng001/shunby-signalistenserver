package com.smp.common;

import java.util.regex.Matcher;
import java.util.regex.Pattern;



public class Regex {

	
	public static boolean ToRegex(String str){
		  Pattern p = Pattern.compile("^[A-Za-z\\d\\u4E00-\\u9FA5]+$"); 
		  Matcher m=p.matcher(str);
		  //System.out.println(m.matches());
		  return m.matches();
		 }
	
	public static boolean KeyRegex(String str){
		  Pattern p = Pattern.compile("^[A-Za-z\\d\\-!@#$%^&*~]+$");
		  Matcher m=p.matcher(str);
		  //System.out.println(m.matches());
		  return m.matches();
		 }
	
	public static boolean RegexNumber(String str){
		  Pattern p = Pattern.compile("[0-9]+(.[0-9]+)?"); 
		  Matcher m=p.matcher(str);
		  //System.out.println(m.matches());
		  return m.matches();
		 }

}
