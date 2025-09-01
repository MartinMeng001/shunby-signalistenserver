 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.common.Common;
 import com.smp.common.TimeHelper;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.Handcontrol;
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.domain.Signallights;
 import com.smp.sysSet.serviceImpl.HandControlService;
 import com.smp.sysSet.serviceImpl.SignalService;
 import com.smp.sysSet.serviceImpl.SignallightsService;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.List;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.ServletActionContext;
 import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class CenterControlAction extends BaseAction
   implements ModelDriven<Handcontrol>, ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
   private HandControlService handControlService = new HandControlService();
   private Handcontrol handcontrol = new Handcontrol();
 
   public Handcontrol getModel() { return this.handcontrol; }
 
   public Handcontrol getHandcontrol() {
     return this.handcontrol;
   }
   public void setHandcontrol(Handcontrol handcontrol) {
     this.handcontrol = handcontrol;
   }
 
   protected void ListpageInAction()
     throws Exception
   {
   }
 
   protected void AddpageInAction()
     throws Exception
   {
   }
 
   protected void EditpageInAction() throws Exception
   {
   }
 
   public void PrepareCommitData() throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Signal signal = new SignalService().FindById(Integer.valueOf(id));
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     Map map = new HashMap();
     for (Iterator iter = this.resultObj.keySet().iterator(); iter.hasNext(); ) {
       String key = (String)iter.next();
       map.put(key, this.resultObj.get(key));
     }
     this.handcontrol.setControl(this.resultObj.getString("control"));
     this.handcontrol.setControltime(TimeHelper.stringToDate(TimeHelper.getCurrentTime()));
     if (!this.resultObj.getString("prephaseno").equals(""))
     {
       this.handcontrol.setPrephaseno(Short.valueOf(this.resultObj.getString("prephaseno")));
     }
     if (!this.resultObj.getString("schemeno").equals(""))
     {
       this.handcontrol.setSchemeno(Short.valueOf(this.resultObj.getString("schemeno")));
     }
     this.handcontrol.setSignal(signal);
   }
 
   protected void AddInAction()
     throws Exception
   {
     PrepareCommitData();
     this.handControlService.Insert(this.handcontrol);
   }
 
   protected void LoadJsonInitInAction() throws Exception
   {
   }
 
   public String GetOutName(String direction, String lights) throws Exception
   {
     return Common.GetDirLightsName(direction, lights);
   }
 
   public String GetSignalInfo()
     throws Exception
   {
     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
     Signal signal = new SignalService().FindById(Integer.valueOf(id));
 
     Map map = new HashMap();
     map.put("name", signal.getBasCross().getName());
     map.put("crosstype", signal.getBasCross().getShape());
     Integer level = Integer.valueOf(1);
 
     map.put("lightlevel", level);
 
     ArrayList al = new ArrayList();
     List arrlist = new SignallightsService().FindBySingalId(Integer.valueOf(id));
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("seq", ((Signallights)arrlist.get(i)).getSeq());
       m.put("direction", ((Signallights)arrlist.get(i)).getDirection());
       m.put("lights", ((Signallights)arrlist.get(i)).getLights());
       m.put("name", GetOutName(((Signallights)arrlist.get(i)).getDirection(), ((Signallights)arrlist.get(i)).getLights()));
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "signalinfo";
   }
 
   public String GetSignalDynaInfo()
     throws Exception
   {
     Map map = new HashMap();
 
     map.put("signalstatus", "1");
     map.put("schemeno", "1");
     map.put("phaseno", "1");
     map.put("dayplanno", "1");
     map.put("scheduleno", "1");
 
     map.put("passlights", "1");
 
     ArrayList al = new ArrayList();
     for (int i = 0; i < 32; i++) {
       Map m = new HashMap();
       m.put("connect", Integer.valueOf(1));
       m.put("red", Integer.valueOf(1));
       m.put("yellow", Integer.valueOf(1));
       m.put("green", Integer.valueOf(1));
       al.add(m);
     }
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "signaldynainfo";
   }
 
   public String GetSignaloutInfo()
     throws Exception
   {
     Map map = new HashMap();
 
     ArrayList al = new ArrayList();
     for (int i = 0; i < 32; i++) {
       Map m = new HashMap();
       m.put("connect", Integer.valueOf(1));
       m.put("red", Integer.valueOf(1));
       m.put("yellow", Integer.valueOf(1));
       m.put("green", Integer.valueOf(1));
       al.add(m);
     }
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
 
     return "signaloutinfo";
   }
 
   public void setServletRequest(HttpServletRequest arg0) {
     this.request = arg0;
   }
 }

