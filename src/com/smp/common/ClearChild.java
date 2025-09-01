package com.smp.common;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import com.smp.sysSet.serviceImpl.CommonService;
import com.smp.sysSet.serviceImpl.SignallightsruleService;

public class ClearChild {
	public static  void Clear(Integer id, String sql)
	{
		try{
			new SignallightsruleService().Clear(id, sql);
			
		} catch (Exception e) {
		
			e.printStackTrace();
		}
	}
	
	public static  void execsql(String sql)
	{
		try{
			new SignallightsruleService().exec(sql);
			
		} catch (Exception e) {
		
			e.printStackTrace();
		}
	}
	
	
}
