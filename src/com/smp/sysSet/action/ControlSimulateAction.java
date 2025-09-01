 package com.smp.sysSet.action;
 
 import AcutatedForitop.acuted;
 import AcutatedForitop.start;

import com.alibaba.fastjson.JSONObject;
import com.smp.base.BaseAction;
 import java.io.PrintStream;
 import java.util.HashMap;
 import java.util.Map;
 import javax.servlet.http.HttpServletRequest;
 import org.apache.struts2.interceptor.ServletRequestAware;
 
 public class ControlSimulateAction extends BaseAction
   implements ServletRequestAware
 {
   private static final long serialVersionUID = -2935007868903382201L;
   private String elblock;
   private String edblock;
   private String nlblock;
   private String ndblock;
   private String slblock;
   private String sdblock;
   private String wlblock;
   private String wdblock;
   static byte phaseno = 1;
   static byte lastphaseno = 1;
   static byte CurrentPhaseGreenTime = 30;
   static byte GreenTime = 0;
   static int NodeType = 1;
   static int linknum = 4;
   static byte[][] lamp;
   static int[][] detdata = new int[linknum][2];
 
   public static acuted acuted = new acuted(phaseno, lastphaseno, CurrentPhaseGreenTime, GreenTime, NodeType);
 
   public String getElblock()
   {
     return this.elblock;
   }
 
   public void setElblock(String elblock) {
     this.elblock = elblock;
   }
 
   public String getEdblock() {
     return this.edblock;
   }
 
   public void setEdblock(String edblock) {
     this.edblock = edblock;
   }
 
   public String getNlblock() {
     return this.nlblock;
   }
 
   public void setNlblock(String nlblock) {
     this.nlblock = nlblock;
   }
 
   public String getNdblock() {
     return this.ndblock;
   }
 
   public void setNdblock(String ndblock) {
     this.ndblock = ndblock;
   }
 
   public String getSlblock() {
     return this.slblock;
   }
 
   public void setSlblock(String slblock) {
     this.slblock = slblock;
   }
 
   public String getSdblock() {
     return this.sdblock;
   }
 
   public void setSdblock(String sdblock) {
     this.sdblock = sdblock;
   }
 
   public String getWlblock() {
     return this.wlblock;
   }
 
   public void setWlblock(String wlblock) {
     this.wlblock = wlblock;
   }
 
   public String getWdblock() {
     return this.wdblock;
   }
 
   public void setWdblock(String wdblock) {
     this.wdblock = wdblock;
   }
 
   protected void ListpageInAction()
     throws Exception
   {
   }
 
   public String Simulate()
     throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     boolean[][] blocklamp = new boolean[4][2];
 
     blocklamp[0][0] = this.edblock.equals("1");
     blocklamp[0][1] = this.elblock.equals("1");
     blocklamp[1][0] = this.sdblock.equals("1");
     blocklamp[1][1] = this.slblock.equals("1");
     blocklamp[2][0] = this.wdblock.equals("1");
     blocklamp[2][1] = this.wlblock.equals("1");
     blocklamp[3][0] = this.ndblock.equals("1");
     blocklamp[3][1] = this.nlblock.equals("1");
 
     int[][] rtn = new int[4][2];
     rtn = start.callPhase(blocklamp, acuted);
 
     Map map = new HashMap();
     map.put("edlight", Integer.valueOf(rtn[0][0]));
     map.put("ellight", Integer.valueOf(rtn[0][1]));
     map.put("sdlight", Integer.valueOf(rtn[1][0]));
     map.put("sllight", Integer.valueOf(rtn[1][1]));
     map.put("wdlight", Integer.valueOf(rtn[2][0]));
     map.put("wllight", Integer.valueOf(rtn[2][1]));
     map.put("ndlight", Integer.valueOf(rtn[3][0]));
     map.put("nllight", Integer.valueOf(rtn[3][1]));
 
     this.resultObj = new JSONObject(map);
     setResultObj(this.resultObj);
     System.out.println(this.resultObj.toString());
     return "silumate";
   }
 
   public String Simulateone() throws Exception
   {
     this.resultObj = JSONObject.parseObject(getJsonObjects());
     boolean[][] blocklamp = new boolean[4][2];
 
     blocklamp[0][0] = this.edblock.equals("1");
     blocklamp[0][1] = this.elblock.equals("1");
     blocklamp[1][0] = this.sdblock.equals("1");
     blocklamp[1][1] = this.slblock.equals("1");
     blocklamp[2][0] = this.wdblock.equals("1");
     blocklamp[2][1] = this.wlblock.equals("1");
     blocklamp[3][0] = this.ndblock.equals("1");
     blocklamp[3][1] = this.nlblock.equals("1");
 
     int[][] rtn = new int[4][2];
     rtn = start.callPhaseOne(blocklamp, acuted);
 
     Map map = new HashMap();
     map.put("edlight", Integer.valueOf(rtn[0][0]));
     map.put("ellight", Integer.valueOf(rtn[0][1]));
     map.put("sdlight", Integer.valueOf(rtn[1][0]));
     map.put("sllight", Integer.valueOf(rtn[1][1]));
     map.put("wdlight", Integer.valueOf(rtn[2][0]));
     map.put("wllight", Integer.valueOf(rtn[2][1]));
     map.put("ndlight", Integer.valueOf(rtn[3][0]));
     map.put("nllight", Integer.valueOf(rtn[3][1]));
 
     this.resultObj = new JSONObject(map);
     setResultObj(this.resultObj);
     System.out.println(this.resultObj.toString());
     return "silumateone";
   }
 
   public void setServletRequest(HttpServletRequest arg0) {
     this.request = arg0;
   }
 }
