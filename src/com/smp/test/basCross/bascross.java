package com.smp.test.basCross;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.smp.common.ApplicationContextFactory;
import com.smp.sysSet.dal.IBasCrossDAO;
import com.smp.sysSet.dalImpl.BasChannelizationDAO;
import com.smp.sysSet.dalImpl.BasCrossDAO;
import com.smp.sysSet.dalImpl.CommonDAO;
import com.smp.sysSet.dalImpl.SignalDAO;
import com.smp.sysSet.dalImpl.SignalcontrolseqDAO;
import com.smp.sysSet.dalImpl.SignaldayscheduleDAO;
import com.smp.sysSet.dalImpl.SignalexoutputDAO;
import com.smp.sysSet.domain.BasChannelization;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.domain.Signalexoutput;
import com.smp.sysSet.domain.Signalexoutputtime;
import com.smp.sysSet.domain.Stagetable;
import com.smp.sysSet.serviceImpl.BasCrossService;
import com.smp.sysSet.serviceImpl.SignalControlSeqService;
import com.smp.sysSet.serviceImpl.StagetableService;
import communicate.CommunicateAction;

import junit.framework.TestCase;

public class bascross extends TestCase {
	public void save()
	{
		BasCross mdl = new BasCross();
		mdl.setName("A2_2");
		mdl.setCode("B");
		mdl.setShape("C");
		mdl.setLongtitude((double)123);
		mdl.setLatitude((double)213);
		mdl.setLength(3);		
		mdl.setIsvalid("1");
		mdl.setIsactive("1");
	    
		BasChannelization temp = new BasChannelization();
		temp.setDirection("1");
		temp.setIsin(1);
		temp.setLanenum(2);
		temp.setInchannel("2");
		temp.setLenthtocenter((double)500);
		temp.setBasCross(mdl);
		Set bTemp = new HashSet();
		bTemp.add(temp);
		
		mdl.setBasChannelizations(bTemp);
		ApplicationContext ctx = new FileSystemXmlApplicationContext("/WebRoot/WEB-INF/applicationContext.xml");
//		IBasCrossDAO tt =(IBasCrossDAO)ctx.getBean("basCrossDAO");
//		tt.save(mdl);
		CommonDAO dal = (CommonDAO)ctx.getBean("CommonDAO");
		dal.Execute("insert into bas_cross values(21,1,1,1,1,1,1,1,5)");
	    BasCross list=(BasCross)dal.FindObject("select * from bas_cross where crossid=3", 5);
	    System.out.print(list.getName());
		
	}
	public void save2()
	{
		BasCross mdl = new BasCross();
		mdl.setName("A2_3");
		mdl.setCode("B");
		mdl.setShape("C");
		mdl.setLongtitude((double)123);
		mdl.setLatitude((double)213);
		mdl.setLength(3);		
		mdl.setIsvalid("1");
		mdl.setIsactive("1");
	    
		BasChannelization temp = new BasChannelization();
		temp.setDirection("1");
		temp.setIsin(1);
		temp.setLanenum(2);
		temp.setInchannel("2");
		temp.setLenthtocenter((double)500);
		temp.setBasCross(mdl);
		Set bTemp = new HashSet();
		bTemp.add(temp);
		
		mdl.setBasChannelizations(bTemp);
		BasCrossService dd = new BasCrossService();
		
		//dd.save(mdl);
	}
	public void Test(){
		ApplicationContext ctx = new FileSystemXmlApplicationContext("/WebRoot/WEB-INF/applicationContext.xml");
		BasChannelizationDAO tt =(BasChannelizationDAO)ctx.getBean("BasChannelizationDAO");
		BasCrossDAO tt1 =(BasCrossDAO)ctx.getBean("BasCrossDAO");
		tt.findByProperty("basCross", tt1.findById(109));
	}
	
	public void SignalService() throws Exception
	{
		ApplicationContext ctx = new FileSystemXmlApplicationContext("/WebRoot/WEB-INF/applicationContext.xml");
		List<Stagetable> dd= CommonDAO.getFromApplicationContext(
				ctx).Find("select  a.speed  from CoordinationPeriod a", 9);	
	}
	public void SignalControlSeqService() throws Exception
	{
		ApplicationContext ctx = new FileSystemXmlApplicationContext("/WebRoot/WEB-INF/applicationContext.xml");
		SignaldayscheduleDAO tt =(SignaldayscheduleDAO)ctx.getBean("SignaldayscheduleDAO");
		SignalDAO tt1 =(SignalDAO)ctx.getBean("SignalDAO");
		
		System.out.println(tt1.findById(1).getSigid());
		tt.findAll();
		//tt.findById(1);
       List list= tt.findByProperty("signal", tt1.findById(1));
       System.out.println(((Signaldayschedule)list.get(0)).getName());
       //System.out.println(((Signaldayschedule)list.get(0)).getName()+"..........."+((Signaldayschedule)list.get(0)).getSignal().getCode());

	}
	
	public void ProcedureTest() throws Exception
	{
		ApplicationContext ctx = new FileSystemXmlApplicationContext("/WebRoot/WEB-INF/applicationContext.xml");
		CommonDAO tt =(CommonDAO)ctx.getBean("CommonDAO");
	    //tt.SingleDataToAnotherSingle();
	}
	public void CommunicateAction() throws Exception{
		CommunicateAction co = new CommunicateAction();
		co.GetSingleConfigInfoByJson();
	}
	public void SignalexoutputDAO() throws Exception
	{
		ApplicationContext ctx = new FileSystemXmlApplicationContext("/WebRoot/WEB-INF/applicationContext.xml");
		SignalexoutputDAO tt =(SignalexoutputDAO)ctx.getBean("SignalexoutputDAO");
		Signalexoutput instance = tt.findById(9857);
		Signalexoutputtime output = null;
		output.setEndhour(1);
		output.setEndminute(2);
		output.setEndsecond(2);
		output.setSignalexoutput(instance);
		output.setStarthour(2);
		output.setStartminute(23);
		output.setStartsecond(23);
		
		tt.attachDirty(instance);
	}	
}
