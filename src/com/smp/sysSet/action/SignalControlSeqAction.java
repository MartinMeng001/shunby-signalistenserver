package com.smp.sysSet.action;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signalcontrolseq;
import com.smp.sysSet.serviceImpl.SignalControlSeqService;
import com.smp.sysSet.serviceImpl.SignalService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class SignalControlSeqAction extends BaseAction
  implements ModelDriven<Signalcontrolseq>, ServletRequestAware
{
  private static final long serialVersionUID = -2935007868903382201L;
  private SignalControlSeqService SignalControlSeqService = new SignalControlSeqService();
  private Signalcontrolseq signalcontrolseq = new Signalcontrolseq();
  private List<Signalcontrolseq> signalcontrolseqlist;

  public Signalcontrolseq getModel()
  {
    return this.signalcontrolseq;
  }

  public Signalcontrolseq getSignalcontrolseq() {
    return this.signalcontrolseq;
  }

  public void setSignalcontrolseq(Signalcontrolseq Signalcontrolseq) {
    this.signalcontrolseq = Signalcontrolseq;
  }

  public List<Signalcontrolseq> getSignalcontrolseqlist()
  {
    return this.signalcontrolseqlist;
  }

  public void setSignalcontrolseqlist(List<Signalcontrolseq> signalcontrolseqlist)
  {
    this.signalcontrolseqlist = signalcontrolseqlist;
  }

  protected void ListpageInAction()
    throws Exception
  {
  }

  protected void AddpageInAction()
    throws Exception
  {
  }

  protected void EditpageInAction()
    throws Exception
  {
  }

  public void PrepareCommitData() throws Exception
  {
    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("SIGID")).intValue();
    System.out.print(getJsonObjects());
    this.resultObj = JSON.parseObject(getJsonObjects());
    Map<String, Object> map = new HashMap<>();
    for (String key : resultObj.keySet()) {
      map.put(key, this.resultObj.get(key));
    }
    String trainValible = map.get("trainFirst").toString();
    String busValible = map.get("busFirst").toString();
    String guardValible = map.get("guardFirst").toString();
    JSONArray array = JSON.parseArray(map.get("signalcontrolseq").toString());
    List<Signalcontrolseq> list = new ArrayList<>();
    for (int i = 0; i < array.size(); i++) {
      JSONObject jsonObject = array.getJSONObject(i);
      Signalcontrolseq signalcontrolseq = JSON.toJavaObject(jsonObject, Signalcontrolseq.class);
      if ("0".equals(guardValible)) {
        signalcontrolseq.setAvailable("0");
      }
      list.add(signalcontrolseq);
      System.out.println();
    }
    Signal signal = new SignalService().FindById(Integer.valueOf(id));
    for (int i = 0; i < list.size(); i++) {
      list.get(i).setSignal(signal);
      list.get(i).setControltype(Integer.valueOf(4));
    }

    List<Signalcontrolseq> arrlist2 = this.SignalControlSeqService.FindBySingalIdByType(Integer.valueOf(id), Integer.valueOf(2));
    for (int i = 0; i < arrlist2.size(); i++) {
      if (i == 0)
        arrlist2.get(i).setAvailable(trainValible);
      else if (i == 1)
        arrlist2.get(i).setAvailable(busValible);
      else if (i == 2) {
        arrlist2.get(i).setAvailable(guardValible);
      }
      arrlist2.get(i).setSignal(signal);
      list.add(arrlist2.get(i));
    }

    this.signalcontrolseqlist = list;
  }

  protected void AddInAction() throws Exception
  {
    PrepareCommitData();
    this.SignalControlSeqService.Update(this.signalcontrolseqlist);
  }

  protected void UpdateInAction() throws Exception
  {
    PrepareCommitData();
    String msg = this.SignalControlSeqService.Update(this.signalcontrolseqlist);
    Map<String, String> result = new HashMap<>();
    if (ErrorInfo.GetErrorMessage(1).equals(msg))
      result.put("success", "ok");
    else {
      result.put("success", "");
    }
    this.resultObj = (JSONObject) JSON.toJSON(result);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void DelInAction()
    throws Exception
  {
  }

  protected void LoadInAction()
    throws Exception
  {
  }

  protected void LoadJsonListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    List<Signalcontrolseq> arrlist = this.SignalControlSeqService
      .FindBySingalIdByType(Integer.valueOf(id), Integer.valueOf(1));
    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("itemid", arrlist.get(i).getItemid() == null ? "" : 
        arrlist.get(i).getItemid());
      m.put("codeno", arrlist.get(i).getCodeno() == null ? "" : 
        arrlist.get(i).getCodeno());
      m.put("seq", arrlist.get(i).getSeq() == null ? "" : arrlist.get(i)
        .getSeq());
      m.put("controltype", arrlist.get(i).getControltype() == null ? "" : 
        arrlist.get(i).getControltype());
      m.put("isenable", arrlist.get(i).getIsenable() == null ? "" : 
        arrlist.get(i).getIsenable());
      m.put("phaseno", arrlist.get(i).getPhaseno() == null ? "" : 
        arrlist.get(i).getPhaseno());
      m.put("haswrite", arrlist.get(i).getHaswrite() == null ? "" : 
        arrlist.get(i).getHaswrite());
      m.put("available", arrlist.get(i).getAvailable() == null ? "" : 
        arrlist.get(i).getAvailable());

      al.add(m);
    }
    List<Signalcontrolseq> arrlist2 = this.SignalControlSeqService
      .FindBySingalIdByType(Integer.valueOf(id), Integer.valueOf(2));
    for (int i = 0; i < arrlist2.size(); i++) {
      if (i == 0)
        map.put("trainFirst", arrlist2.get(i).getAvailable());
      else if (i == 1)
        map.put("busFirst", arrlist2.get(i).getAvailable());
      else if (i == 2) {
        map.put("guardFirst", arrlist2.get(i).getAvailable());
      }
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }

  protected void LoadJsonInitInAction()
    throws Exception
  {
  }

  protected void LoadJsonBusinessInAction()
    throws Exception
  {
  }

  protected void LoadListInAction() throws Exception
  {
    int id = Integer.valueOf(GetParameter("SIGID")).intValue();
    this.signalcontrolseqlist = this.SignalControlSeqService.FindBySingalId(Integer.valueOf(id));
  }

  protected void LoadInitInAction()
    throws Exception
  {
  }

  protected void LoadBusinessInAction()
    throws Exception
  {
  }

  protected void LoadGisInAction()
    throws Exception
  {
  }

  protected void LoadGisbackInAction()
    throws Exception
  {
  }

  protected void LoadGisleftInAction()
    throws Exception
  {
  }

  protected void LoadGisrightInAction()
    throws Exception
  {
  }

  protected void LoadGislistInAction() throws Exception
  {
  }

  public void setServletRequest(HttpServletRequest arg0)
  {
    this.request = arg0;
  }

  public String PrecedenceSet() throws Exception {
    return "precedenceset";
  }
  public String TrainPrecedenceSet() throws Exception {
    return "trainprecedenceset";
  }
  public String PhaseSetpage() throws Exception {
    return "phasesetpage";
  }
  public String vmsSetpage() throws Exception {
    return "vmssetpage";
  }

  public String EnumControltype() throws Exception {
    ArrayList<Map<String, Object>> al = new ArrayList<>();
    Map<String, Object> map = new HashMap<>();
    for (int i = 0; i < 14; i++) {
      Map<String, Object> m = new HashMap<>();
      m.put("itemId", Integer.valueOf(i));
      if (i == 0) m.put("Controltype", "火车优先");
      else if (i == 1) m.put("Controltype", "公交优先");
      else if (i == 2) m.put("Controltype", "特勤优先");
      else if (i == 3) m.put("Controltype", "控制类型3");
      else if (i == 4) m.put("Controltype", "控制类型4");
      else if (i == 5) m.put("Controltype", "控制类型5");
      else if (i == 6) m.put("Controltype", "控制类型6");
      else if (i == 7) m.put("Controltype", "控制类型7");
      else if (i == 8) m.put("Controltype", "控制类型8");
      else if (i == 9) m.put("Controltype", "控制类型9");
      else if (i == 10) m.put("Controltype", "控制类型10");
      else if (i == 11) m.put("Controltype", "控制类型11");
      else if (i == 12) m.put("Controltype", "控制类型12"); else
        m.put("Controltype", "控制类型13");
      al.add(m);
    }
    map.put("rows", al);

    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
    return "jsonenumcontroltype";
  }
}