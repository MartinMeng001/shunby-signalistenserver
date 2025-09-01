 package com.smp.sysSet.action;
 
 import com.opensymphony.xwork2.ModelDriven;
 import com.smp.base.BaseAction;
 import com.smp.sysSet.domain.Signal;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class SignalControlAction extends BaseAction
   implements ModelDriven<Signal>, ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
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
 
   protected void ListpageInAction() throws Exception
   {
   }
 
   public String callphasetable() throws Exception
   {
     return "callphasetable";
   }
   public String callscheme() throws Exception {
     return "callscheme";
   }
   public String calldayplan() throws Exception {
     return "calldayplan";
   }
   public String calldayplanTrafficfeature() throws Exception {
     return "calldayplanTrafficfeature";
   }
   public String callweekplan() throws Exception {
     return "callweekplan";
   }
   public String callholidayplan() throws Exception {
     return "callholidayplan";
   }
   public String callspecialplan() throws Exception {
     return "callspecialplan";
   }
   public String callsend() throws Exception {
     return "callsend";
   }
 
   public void setServletRequest(HttpServletRequest arg0) {
     this.request = arg0;
   }
 }

