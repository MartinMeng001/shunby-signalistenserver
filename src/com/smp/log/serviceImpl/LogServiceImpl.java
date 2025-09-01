package com.smp.log.serviceImpl;

import java.util.Iterator;
import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.log.dalImpl.PubLogDAO;
import com.smp.log.domain.PubLog;

public class LogServiceImpl{

	
	public void saveLog(PubLog log)throws Exception 
	{
		PubLogDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).save(log);
	}
	public String DelLog(int logid) throws Exception 
	{
		PubLog log = PubLogDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).findById(logid);
		PubLogDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).delete(log);
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);	
	}
	
	@SuppressWarnings("unchecked")
	public List<PubLog> GetList(int page,int rows,String eventType)throws Exception 
	{
		List<PubLog> list = null;
		if(eventType==null) list = PubLogDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).PageFindAll(page, rows); 
		else list = PubLogDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).PageFindByProperty(page, rows,"eventtype", eventType);
		
		Iterator<PubLog> it=list.iterator();
		while(it.hasNext())	
		{
			PubLog log= (PubLog)it.next();
			char logType = (char)log.getEventtype().getBytes()[0];
			String typeName="";
			switch(logType)
			{
			case 'A':
				typeName="登录日志";
				break;
			case 'B':
				typeName="操作日志";
				break;
			case 'C':
				typeName="错误日志";
				break;
			case 'D':
				typeName="产品注册日志";
				break;
			
			}
			log.setEventtype(typeName);		
	
		}
		return list;
	}
	
	public int getTotalPages(String eventType)
	{
		 if(eventType==null)
			 return PubLogDAO.getFromApplicationContext(
						ApplicationContextFactory.CreateInstance()).pagetotalAll();
			 
		 return PubLogDAO.getFromApplicationContext(
				ApplicationContextFactory.CreateInstance()).pagetotalByProperity("eventtype", eventType);
	}
	
}

