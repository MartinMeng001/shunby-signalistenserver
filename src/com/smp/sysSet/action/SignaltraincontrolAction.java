package com.smp.sysSet.action;
 
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.Common;
import com.smp.sysSet.domain.Signaltraincontrol;
import com.smp.sysSet.serviceImpl.SignalService;
import com.smp.sysSet.serviceImpl.SignaltraincontrolServic;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class SignaltraincontrolAction extends BaseAction
  implements ModelDriven<Signaltraincontrol>, ServletRequestAware
{
  private Signaltraincontrol signaltraincontrol = new Signaltraincontrol();
  private SignalService signalService = new SignalService();
  private SignaltraincontrolServic signaltraincontrolServic = new SignaltraincontrolServic();
 
  public Signaltraincontrol getModel() {
    return this.signaltraincontrol;
  }
  protected void AddInAction() throws Exception {
    this.signaltraincontrol.setSignal(this.signalService.FindById(this.signaltraincontrol.getSigid()));
    if ((this.signaltraincontrol.getNo1schemeno() == null) || (this.signaltraincontrol.getNo1schemeno().compareTo(BigDecimal.valueOf(-1L)) == 0)) this.signaltraincontrol.setNo1schemeno(null);
    if ((this.signaltraincontrol.getNo2schemeno() == null) || (this.signaltraincontrol.getNo2schemeno().compareTo(BigDecimal.valueOf(-1L)) == 0)) this.signaltraincontrol.setNo2schemeno(null);
    if ((this.signaltraincontrol.getNo3schemeno() == null) || (this.signaltraincontrol.getNo3schemeno().compareTo(BigDecimal.valueOf(-1L)) == 0)) this.signaltraincontrol.setNo3schemeno(null);
    if ((this.signaltraincontrol.getNo4schemeno() == null) || (this.signaltraincontrol.getNo4schemeno().compareTo(BigDecimal.valueOf(-1L)) == 0)) this.signaltraincontrol.setNo4schemeno(null);
    String msg = this.signaltraincontrolServic.save(this.signaltraincontrol);
    Map<String, Object> map = new HashMap<>();
    map.put("msg", msg);
    Common.writeJson(map);
  }
 
  public void setServletRequest(HttpServletRequest arg0)
  {
  }
 
  protected void LoadJsonBusinessInAction() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest()
      .getParameter("SIGID")).intValue();
 
    Signaltraincontrol mdl = this.signaltraincontrolServic.findById(Integer.valueOf(id));
    Map<String, Object> map = new HashMap<>();
    map.put("isno1use", mdl.getIsno1use() == null ? "0" : mdl.getIsno1use());
    map.put("isno2use", mdl.getIsno2use() == null ? "0" : mdl.getIsno2use());
    map.put("isno3use", mdl.getIsno3use() == null ? "0" : mdl.getIsno3use());
    map.put("isno4use", mdl.getIsno4use() == null ? "0" : mdl.getIsno4use());
    map.put("no1schemeno", mdl.getNo1schemeno() == null ? "" : mdl.getNo1schemeno());
    map.put("no2schemeno", mdl.getNo2schemeno() == null ? "" : mdl.getNo2schemeno());
    map.put("no3schemeno", mdl.getNo3schemeno() == null ? "" : mdl.getNo3schemeno());
    map.put("no4schemeno", mdl.getNo4schemeno() == null ? "" : mdl.getNo4schemeno());
 
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
}