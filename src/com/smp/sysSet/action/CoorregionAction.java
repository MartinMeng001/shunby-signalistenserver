package com.smp.sysSet.action;
 
import com.opensymphony.xwork2.ModelDriven;
import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Coorregion;
import com.smp.sysSet.serviceImpl.CoorregionService;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Import FastJSON instead of net.sf.json
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSON;
 
public class CoorregionAction extends BaseAction
  implements ModelDriven<Coorregion>
{
  private CoorregionService sw = new CoorregionService();
 
  public Coorregion getModel() {
    return null;
  }
 
  protected void LoadJsonListInAction()
    throws Exception
  {
    List<Coorregion> arrlist = this.sw.FindAll();
    ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
    Map<String, Object> map = new HashMap<String, Object>();
    
    for (int i = 0; i < arrlist.size(); i++) {
      Map<String, Object> m = new HashMap<String, Object>();
      m.put("rid", arrlist.get(i).getRid());
      m.put("name", arrlist.get(i).getName());
      al.add(m);
    }
    map.put("total", Integer.valueOf(arrlist.size()));
    map.put("rows", al);
 
    // Convert to JSON using FastJSON
    this.resultObj = (JSONObject) JSON.toJSON(map);
    System.out.println(this.resultObj.toString());
    setResultObj(this.resultObj);
  }
}