 package com.smp.sysSet.action;
 
 import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.common.Common;
 import com.smp.sysSet.domain.BasTrafficjams;
 import com.smp.sysSet.serviceImpl.BasTrafficJamsService;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.ServletActionContext;
 
 public class BasTrafficjamsAction extends BaseAction
   implements ModelDriven<BasTrafficjams>
 {
   private static final long serialVersionUID = 1L;
   private BasTrafficjams jarms = new BasTrafficjams();
   private List<BasTrafficjams> ljamsList;
   private BasTrafficJamsService basTrafficJamsService = new BasTrafficJamsService();
   private String objlevel;
   private String objleveltitle;
   private String objalertcolor;
   private String objalertfromvalue;
   private String objalerttovalue;
 
   public List<BasTrafficjams> getLjamsList()
   {
     return this.ljamsList;
   }
   public void setLjamsList(List<BasTrafficjams> ljamsList) {
     this.ljamsList = ljamsList;
   }
   public BasTrafficjams getJarms() {
     return this.jarms;
   }
   public void setJarms(BasTrafficjams jarms) {
     this.jarms = jarms;
   }
 
   public String getObjlevel()
   {
     return this.objlevel;
   }
   public void setObjlevel(String objlevel) {
     this.objlevel = objlevel;
   }
   public String getObjleveltitle() {
     return this.objleveltitle;
   }
   public void setObjleveltitle(String objleveltitle) {
     this.objleveltitle = objleveltitle;
   }
   public String getObjalertcolor() {
     return this.objalertcolor;
   }
   public void setObjalertcolor(String objalertcolor) {
     this.objalertcolor = objalertcolor;
   }
   public String getObjalertfromvalue() {
     return this.objalertfromvalue;
   }
   public void setObjalertfromvalue(String objalertfromvalue) {
     this.objalertfromvalue = objalertfromvalue;
   }
   public String getObjalerttovalue() {
     return this.objalerttovalue;
   }
   public void setObjalerttovalue(String objalerttovalue) {
     this.objalerttovalue = objalerttovalue;
   }
 
   public BasTrafficjams getModel()
   {
     return this.jarms;
   }
 
   protected void AddpageInAction() throws Exception
   {
     Map map = new HashMap();
     map.put("pass", "true");
     Common.writeJson(map);
   }
 
   protected void AddInAction() throws Exception
   {
     String[] levelArray = this.objlevel.split(",");
     String[] leveltitleArray = this.objleveltitle.split(",");
     String[] alertcolorArray = this.objalertcolor.split(";");
     String[] alertfromvalueArray = this.objalertfromvalue.split(",");
     String[] alerttovalueArray = this.objalerttovalue.split(",");
     for (int i = 0; i < levelArray.length; i++)
     {
       this.jarms = new BasTrafficjams();
       int level_id = Integer.valueOf(levelArray[i]).intValue();
       this.jarms.setLevel(Integer.valueOf(level_id));
       this.jarms.setLeveltitle(leveltitleArray[i]);
       this.jarms.setAlertcolor(alertcolorArray[i]);
       this.jarms.setAlertfromvalue(Double.valueOf(alertfromvalueArray[i]));
       this.jarms.setAlerttovalue(Double.valueOf(alerttovalueArray[i]));
 
       if (this.basTrafficJamsService.FindById(Integer.valueOf(level_id)) != null)
         this.basTrafficJamsService.Update(this.jarms);
       else
         this.basTrafficJamsService.Insert(this.jarms);
     }
   }
 
   protected void LoadInitInAction() throws Exception {
     HttpServletRequest request = ServletActionContext.getRequest();
     this.ljamsList = this.basTrafficJamsService.FindAll();
     request.setAttribute("jamsList", this.ljamsList);
   }
 }

