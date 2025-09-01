package com.smp.sysSet.action;
 
import com.alibaba.fastjson.JSON;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.BasSpecialperiod;
import com.smp.sysSet.serviceImpl.BasSpecialPeriodService;
import com.smp.sysSet.serviceImpl.CommonService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
public class specialAction extends BaseAction
  implements ModelDriven<BasSpecialperiod>
{
  private static final long serialVersionUID = 1L;
  private BasSpecialperiod basSpeial = new BasSpecialperiod();

  private BasSpecialPeriodService basSpeialService = new BasSpecialPeriodService();

  public BasSpecialperiod getBasSpeial()
  {
    return this.basSpeial;
  }
  public void setBasSpeial(BasSpecialperiod basSpeial) {
    this.basSpeial = basSpeial;
  }

  public BasSpecialperiod getModel()
  {
    return this.basSpeial;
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

  protected void AddInAction() throws Exception {
    this.basSpeialService.Insert(this.basSpeial);
  }

  protected void UpdateInAction() throws Exception {
    this.basSpeialService.Update(this.basSpeial);
  }

  protected void DelInAction() throws Exception {
    this.basSpeialService.Delete(this.basSpeial.getSpecialperiodid());
  }

  protected void LoadInAction() throws Exception {
    this.basSpeialService.FindAll();
  }

  protected void LoadJsonListInAction() throws Exception {
    List<BasSpecialperiod> arrlist = this.basSpeialService.FindAll();
    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("specialperiodid", arrlist.get(i).getSpecialperiodid());
      m.put("specialperiodtitle", arrlist.get(i).getSpecialperiodtitle());
      m.put("month", arrlist.get(i).getMonth() == null ? "" : arrlist.get(i).getMonth());
      m.put("day", arrlist.get(i).getDay() == null ? "" : arrlist.get(i).getDay());
      m.put("timefrom", arrlist.get(i).getStarthour() + ":" + arrlist.get(i).getStartminute() + ":" + 
        arrlist.get(i).getStartsecond());
      m.put("timeto", arrlist.get(i).getEndhour() + ":" + arrlist.get(i).getEndminute() + ":" + arrlist.get(i).getEndsecond());
      m.put("isactive", arrlist.get(i).getIsactive());
      al.add(m);
    }
    map.put("total", arrlist.size());
    map.put("rows", al);

    // Replace JSONObject.fromObject with FastJSON
    String jsonString = JSON.toJSONString(map);
    this.resultObj = JSON.parseObject(jsonString);
    System.out.println(jsonString);
    setResultObj(this.resultObj);
  }

  protected void LoadInitInAction() throws Exception
  {
  }

  public String IsUnique() throws Exception {
    String sql = "select * from BAS_SpecialPeriod where Specialperiodid <>? and SpecialPeriodTitle=? and isactive = '1' ";
    List<Object> params = new ArrayList<>();
    params.add(this.basSpeial.getSpecialperiodid() == null ? 0 : this.basSpeial == null ? 0 : this.basSpeial.getSpecialperiodid().intValue());
    params.add(this.basSpeial.getSpecialperiodtitle());

    String unique = new CommonService().isunique(sql, params) ? "1" : "0";
    Map<String, String> map = new HashMap<>();
    map.put("unique", unique);

    // Replace JSONObject.fromObject with FastJSON
    String jsonString = JSON.toJSONString(map);
    this.resultObj = JSON.parseObject(jsonString);
    setResultObj(this.resultObj);
    return "ok";
  }

  protected void LoadBusinessInAction() throws Exception {
    String id = GetParameter("id");
    System.out.println("----------id--------" + id);
    this.basSpeial = this.basSpeialService.FindById(Integer.valueOf(id));
    System.out.println("------------------");
  }
}