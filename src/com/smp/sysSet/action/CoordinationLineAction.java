 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.sysSet.domain.Coordinationline;
 import com.smp.sysSet.serviceImpl.CoordinationLineService;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;

 public class CoordinationLineAction extends BaseAction
   implements ModelDriven<Coordinationline>
 {
   private Coordinationline coordinationline = new Coordinationline();
   private CoordinationLineService sw = new CoordinationLineService();
 
   public Coordinationline getModel() { return this.coordinationline; }
 
 
   protected void LoadJsonListInAction()
     throws Exception
   {
     List arrlist = this.sw.FindAll();
     ArrayList al = new ArrayList();
     Map map = new HashMap();
     for (int i = 0; i < arrlist.size(); i++) {
       Map m = new HashMap();
       m.put("cid", ((Coordinationline)arrlist.get(i)).getCid());
       m.put("name", ((Coordinationline)arrlist.get(i)).getName());
       m.put("direction", ((Coordinationline)arrlist.get(i)).getDirection());
       al.add(m);
     }
     map.put("total", Integer.valueOf(arrlist.size()));
     map.put("rows", al);

     this.resultObj = new JSONObject(map);
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
 }

