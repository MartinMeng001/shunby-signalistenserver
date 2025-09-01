 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.sysSet.domain.Specialline;
 import com.smp.sysSet.serviceImpl.SpecialLineService;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;

 public class SpecialLineAction extends BaseAction
   implements ModelDriven<Specialline>
 {
   private Specialline specialline = new Specialline();
   private SpecialLineService sw = new SpecialLineService();
 
   public Specialline getModel() {
     return this.specialline;
   }
 
   protected void LoadJsonListInAction() throws Exception
   {
     List arrlist = this.sw.FindAll();
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("sid", ((Specialline)arrlist.get(i)).getSid());
       m.put("name", ((Specialline)arrlist.get(i)).getName());
       m.put("direction", ((Specialline)arrlist.get(i)).getDirection());
       m.put("speed", ((Specialline)arrlist.get(i)).getSpeed());
       m.put("starttime", ((Specialline)arrlist.get(i)).getStarttime().toString());
       m.put("endtime", ((Specialline)arrlist.get(i)).getEndtime().toString());
       m.put("remark", ((Specialline)arrlist.get(i)).getRemark());
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);
 
     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
 }

