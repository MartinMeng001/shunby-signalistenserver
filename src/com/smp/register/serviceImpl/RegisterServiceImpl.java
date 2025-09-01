package com.smp.register.serviceImpl;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.common.TimeHelper;
import com.smp.register.dalImpl.PubRegisterDAO;
import com.smp.register.domain.PubRegister;
import com.smp.sysSet.dalImpl.BasRouteDAO;

public class RegisterServiceImpl{

	//��Ʒע��
	public PubRegister AddRegister(PubRegister register) throws Exception 
	{
			
			Calendar cal = Calendar.getInstance();   
			String regDate = TimeHelper.getCurrentTime();
			char product=  (char)register.getproductname().getBytes()[0];
			boolean noLimit =false;
			String untilDate="";

			switch(product)
			{
				case 'T':
				    cal.add(Calendar.MONTH, +1);
					break;
				case '1':
					cal.add(Calendar.MONTH, +1);
					break;
				case '3':
					 cal.add(Calendar.MONTH, +3);
					break;
				case '6':
					 cal.add(Calendar.MONTH, +6);
					break;
				case 'A':
					 cal.add(Calendar.YEAR, +1);
					break;
				case 'B':
					 cal.add(Calendar.YEAR, +2);
					break;
				case 'C':
					 cal.add(Calendar.YEAR, +3);
					break;
				case '0':
					noLimit=true;	
					break;		  
			}
			   if(!noLimit)				 
				   untilDate=TimeHelper.getCurrentTime(cal); 
			   else untilDate="1900-01-01 00:00:00";
			   String isActive="1";
			   try {
				register = new PubRegister(register.getproductname(),register.getcompanyname(),register.getregistercode(),TimeHelper.stringToDate(regDate),TimeHelper.stringToDate(untilDate),isActive);
			} catch (ParseException e) {
				e.printStackTrace();
			}
			PubRegisterDAO.getFromApplicationContext(
					ApplicationContextFactory.CreateInstance()).save(
							register);
			return register;
	}
	
	//ע�����б�
	@SuppressWarnings("unchecked")
	public List<PubRegister> GetList() throws Exception 
	{		
		List list = PubRegisterDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findAll();
		
		Iterator it=list.iterator();
		while(it.hasNext())
		{
			PubRegister reg= (PubRegister)it.next();
			char product = (char)reg.getproductname().getBytes()[0];
			String name="";
			switch(product)
			{
				case 'T':
				    name="试用(1个月)";
					break;
				case '1':
					 name="1个月";
					break;
				case '3':
					 name="3个月";
					break;
				case '6':
					 name="6个月";
					break;
				case 'A':
					 name="一年";
					break;
				case 'B':
					 name="两年";
					break;
				case 'C':
					 name="三年";
					break;
				case '0':
					name="不限";
					break;		  
			}
			reg.setproductname(name);			
	
		}
		return list;

	}	

	
	public String DelRegister(int keyId) throws Exception 
	{
		PubRegister persistentInstance = PubRegisterDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(keyId);
		PubRegisterDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).delete(persistentInstance);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}

}
