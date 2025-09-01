package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaloperation;
import com.smp.sysSet.serviceImpl.SignaloperationService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.alibaba.fastjson.JSONObject;
 
public class SiganlOperationAction extends BaseAction
   implements ModelDriven<Signaloperation>
{
   private static final long serialVersionUID = -2935007868903382201L;
   private Signaloperation sop = new Signaloperation();
   private JSONObject resultObj;

   private SignaloperationService service = new SignaloperationService();

   public Signaloperation getModel() {
     return this.sop;
   }

   public String loadSignalOperation() throws Exception {
     ArrayList<Map<String, Object>> al = new ArrayList<>();
     Map<String, Object> map = new HashMap<>();
     List<Signaloperation> col = this.service.FindAll();
     
     for (Signaloperation item : col) {
       if (item.getSignal().getIsactive().equals("1")) {
         Map<String, Object> m = new HashMap<>();
         m.put("sigid", item.getSigid() != null ? item.getSigid() : "");
         m.put("serialNum", item.getSerialNumber() != null ? item.getSerialNumber() : "");
         m.put("signalIP", item.getSignal().getIp() != null ? item.getSignal().getIp() : "");
         m.put("crossname", item.getSignal().getBasCross().getName() != null ? item.getSignal().getBasCross().getName() : "");
         m.put("combinationCode", item.getCombinationcodes() != null ? item.getCombinationcodes() : "");
         m.put("suplier", item.getSupplier() != null ? item.getSupplier() : "");
         m.put("remark", item.getRemark() != null ? item.getRemark() : "");

         al.add(m);
       }
     }
     
     map.put("total", 10);
     map.put("rows", al);

     this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
     return "ok";
   }

   public void update() throws Exception {
     this.service.Update(this.sop);
   }

   // Getter and Setter for resultObj
   public JSONObject getResultObj() {
     return resultObj;
   }

   public void setResultObj(JSONObject resultObj) {
     this.resultObj = resultObj;
   }
}