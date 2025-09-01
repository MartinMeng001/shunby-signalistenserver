package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.BasHoliday;
import com.smp.sysSet.serviceImpl.BasHolidayService;
import com.smp.sysSet.serviceImpl.CommonService;
import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
public class holidayAction extends BaseAction
   implements ModelDriven<BasHoliday>
{
   private BasHoliday basHoliday = new BasHoliday();
 
   private BasHolidayService basHolidayService = new BasHolidayService();
 
   private JSONObject resultObj;
 
   public BasHoliday getModel() {
     return this.basHoliday;
   }
 
   protected void ListpageInAction() throws Exception {
   }
 
   protected void AddpageInAction() throws Exception {
     Map<String, String> map = new HashMap<>();
     map.put("pass", "true");
     Common.writeJson(map);
   }
 
   protected void EditpageInAction() throws Exception {
     Map<String, String> map = new HashMap<>();
     map.put("pass", "true");
     Common.writeJson(map);
   }
 
   public String IsUnique() throws Exception {
     String sql = "select * from BAS_Holiday where HolidayID <>? and holidayname=? and isactive = '1' ";
     List<Object> params = new ArrayList<>();
     params.add(this.basHoliday.getHolidayid() == null ? 0 : this.basHoliday.getHolidayid().intValue());
     params.add(this.basHoliday.getHolidayname());
 
     String unique = new CommonService().isunique(sql, params) ? "1" : "0";
     Map<String, String> map = new HashMap<>();
     map.put("unique", unique);
 
     this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
     setResultObj(this.resultObj);
     return "ok";
   }
 
   protected void AddInAction() throws Exception {
     this.basHoliday.setIsactive("1");
     this.basHolidayService.Insert(this.basHoliday);
   }
 
   protected void UpdateInAction() throws Exception {
     this.basHolidayService.Update(this.basHoliday);
   }
 
   protected void DelInAction() throws Exception {
     String id = GetParameter("id");
     BasHoliday model = this.basHolidayService.FindById(Integer.valueOf(id));
     model.setIsactive("0");
     this.basHolidayService.Update(model);
   }
 
   protected void LoadInAction() throws Exception {
     this.basHolidayService.FindAll();
   }
 
   protected void LoadJsonListInAction() throws Exception {
     List<BasHoliday> arrlist = this.basHolidayService.FindAll();
     List<Map<String, Object>> al = new ArrayList<>();
     Map<String, Object> map = new HashMap<>();
     
     for (BasHoliday holiday : arrlist) {
       Map<String, Object> m = new HashMap<>();
       m.put("holidayid", holiday.getHolidayid());
       m.put("holidayname", holiday.getHolidayname());
       m.put("frommonth", holiday.getFrommonth());
       m.put("fromdate", holiday.getFromdate());
       m.put("fromyear", holiday.getFromyear());
       m.put("tomonth", holiday.getTomonth());
       m.put("todate", holiday.getTodate());
       m.put("toyear", holiday.getToyear());
       m.put("isactive", holiday.getIsactive());
       al.add(m);
     }
     
     map.put("total", arrlist.size());
     map.put("rows", al);
 
     this.resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
     System.out.println(this.resultObj.toString());
     setResultObj(this.resultObj);
   }
 
   protected void LoadInitInAction() throws Exception {
   }
 
   protected void LoadBusinessInAction() throws Exception {
     String id = GetParameter("id");
     this.basHoliday = this.basHolidayService.FindById(Integer.valueOf(id));
   }
 
   public BasHoliday getBasHoliday() {
     return this.basHoliday;
   }
 
   public void setBasHoliday(BasHoliday basHoliday) {
     this.basHoliday = basHoliday;
   }
 
   // Getter and setter for resultObj
   public JSONObject getResultObj() {
     return resultObj;
   }
 
   public void setResultObj(JSONObject resultObj) {
     this.resultObj = resultObj;
   }
}