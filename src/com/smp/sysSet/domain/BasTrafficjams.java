 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasTrafficjams
   implements Serializable
 {
   private Integer level;
   private String leveltitle;
   private String alertcolor;
   private Double alertfromvalue;
   private Double alerttovalue;
 
   public BasTrafficjams()
   {
   }
 
   public BasTrafficjams(String leveltitle, String alertcolor)
   {
     this.leveltitle = leveltitle;
     this.alertcolor = alertcolor;
   }
 
   public BasTrafficjams(String leveltitle, String alertcolor, Double alertfromvalue, Double alerttovalue)
   {
     this.leveltitle = leveltitle;
     this.alertcolor = alertcolor;
     this.alertfromvalue = alertfromvalue;
     this.alerttovalue = alerttovalue;
   }
 
   public Integer getLevel()
   {
     return this.level;
   }
 
   public void setLevel(Integer level) {
     this.level = level;
   }
 
   public String getLeveltitle() {
     return this.leveltitle;
   }
 
   public void setLeveltitle(String leveltitle) {
     this.leveltitle = leveltitle;
   }
 
   public String getAlertcolor() {
     return this.alertcolor;
   }
 
   public void setAlertcolor(String alertcolor) {
     this.alertcolor = alertcolor;
   }
 
   public Double getAlertfromvalue() {
     return this.alertfromvalue;
   }
 
   public void setAlertfromvalue(Double alertfromvalue) {
     this.alertfromvalue = alertfromvalue;
   }
 
   public Double getAlerttovalue() {
     return this.alerttovalue;
   }
 
   public void setAlerttovalue(Double alerttovalue) {
     this.alerttovalue = alerttovalue;
   }
 }

