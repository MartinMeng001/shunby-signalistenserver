package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.serviceImpl.SignalService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import com.alibaba.fastjson.JSONObject;
import org.apache.struts2.ServletActionContext;
 
public class SingalAction extends BaseAction
  implements ModelDriven<Signal>
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalService signalService = new SignalService();
  private List<Signal> lsignalList;
  private Signal signal = new Signal();

  public Signal getSignal() {
    return this.signal;
  }

  public void setSignal(Signal signal) {
    this.signal = signal;
  }

  public Signal getModel() {
    return this.signal;
  }

  protected void AddpageInAction() throws Exception {
    this.signal = this.signalService.FindById(Integer.valueOf(1));
  }

  protected void EditpageInAction() throws Exception {
    this.signal = this.signalService.FindById(Integer.valueOf(1));
  }

  protected void LoadJsonListInAction()
    throws Exception
  {
    List arrlist = this.signalService.FindAll();
    ArrayList al = new ArrayList();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("sigid", ((Signal)arrlist.get(i)).getSigid());
      m.put("code", ((Signal)arrlist.get(i)).getCode().toString());
      m.put("ip", ((Signal)arrlist.get(i)).getIp());
      m.put("mac", ((Signal)arrlist.get(i)).getMac());
      m.put("hightemperature", ((Signal)arrlist.get(i)).getHightemperature());
      m.put("lowtemperature", ((Signal)arrlist.get(i)).getLowtemperature());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);

    this.resultObj = (JSONObject) JSONObject.toJSON(map);
    System.out.println(JSONObject.toJSONString(map));
    setResultObj(this.resultObj);
  }

  private void ReFillModel() throws Exception
  {
    Signal tmpsignal = this.signalService.FindById(this.signal.getSigid());
    tmpsignal.setCode(this.signal.getCode());
    tmpsignal.setIp(this.signal.getIp());
    tmpsignal.setMac(this.signal.getMac());
    this.signal = tmpsignal;
  }

  protected void LoadBusinessInAction() throws Exception {
    this.signal = this.signalService.FindById(Integer.valueOf(1));
  }

  protected String LoadSignalBaseInfo() throws Exception {
	   System.out.println("**********************LoadSignalBaseInfo");
	   Signal tmpsignal = this.signalService.FindById(this.signal.getSigid());
	   System.out.println("**********************LoadSignalBaseInfo = "+this.signal.getSigid());
	   Map<String, Object> map = new HashMap<>();
	   map.put("NtcIP", tmpsignal.getNtcip());
	   map.put("type", tmpsignal.getConnectioType());
	   this.resultObj = (JSONObject) JSONObject.toJSON(map);
	   System.out.println(JSONObject.toJSONString(map));
	   setResultObj(this.resultObj);
	   return "connect";
  }
  
  protected void AddInAction() throws Exception
  {
    ReFillModel();
    String msg = this.signalService.SetAvailable(this.signal.getSigid(), "1");

    Map<String, Object> map = new HashMap<>();
    map.put("msg", msg);
    Common.writeJson(map);
  }

  protected void UpdateInAction() throws Exception
  {
    ReFillModel();
    this.signalService.Update(this.signal);
  }

  protected void DelInAction() throws Exception
  {
    ReFillModel();
    this.signalService.Delete(this.signal.getSigid());
  }

  protected void LoadInitInAction() throws Exception
  {
    HttpServletRequest request = ServletActionContext.getRequest();
    this.lsignalList = this.signalService.FindAll();
    request.setAttribute("signalList", this.lsignalList);
  }
}