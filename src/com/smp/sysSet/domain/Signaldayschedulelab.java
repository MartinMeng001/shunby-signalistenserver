 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signaldayschedulelab
   implements Serializable
 {
   private Integer labid;
   private Signaldayplanlab signaldayplanlab;
   private String shape;
   private String strategytitle;
   private String name;
   private String type;
   private Integer dayweek;
   private Integer month;
   private Integer day;
   private Integer tomonth;
   private Integer today;
   private String isactive;
 
   public Integer getTomonth()
   {
     return this.tomonth;
   }
 
   public void setTomonth(Integer tomonth) {
     this.tomonth = tomonth;
   }
 
   public Integer getToday() {
     return this.today;
   }
 
   public void setToday(Integer today) {
     this.today = today;
   }
 
   public Signaldayschedulelab()
   {
   }
 
   public Signaldayschedulelab(Signaldayplanlab signaldayplanlab, String shape, String strategytitle, String name, String type, String isactive)
   {
     this.signaldayplanlab = signaldayplanlab;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.name = name;
     this.type = type;
     this.isactive = isactive;
   }
 
   public Signaldayschedulelab(Signaldayplanlab signaldayplanlab, String shape, String strategytitle, String name, String type, Integer dayweek, Integer month, Integer day, Integer tomonth, Integer today, String isactive)
   {
     this.signaldayplanlab = signaldayplanlab;
     this.shape = shape;
     this.strategytitle = strategytitle;
     this.name = name;
     this.type = type;
     this.dayweek = dayweek;
     this.month = month;
     this.day = day;
     this.tomonth = tomonth;
     this.today = today;
     this.isactive = isactive;
   }
 
   public Integer getLabid()
   {
     return this.labid;
   }
 
   public void setLabid(Integer labid) {
     this.labid = labid;
   }
 
   public Signaldayplanlab getSignaldayplanlab() {
     return this.signaldayplanlab;
   }
 
   public void setSignaldayplanlab(Signaldayplanlab signaldayplanlab) {
     this.signaldayplanlab = signaldayplanlab;
   }
 
   public String getShape() {
     return this.shape;
   }
 
   public void setShape(String shape) {
     this.shape = shape;
   }
 
   public String getStrategytitle() {
     return this.strategytitle;
   }
 
   public void setStrategytitle(String strategytitle) {
     this.strategytitle = strategytitle;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getType() {
     return this.type;
   }
 
   public void setType(String type) {
     this.type = type;
   }
 
   public Integer getDayweek() {
     return this.dayweek;
   }
 
   public void setDayweek(Integer dayweek) {
     this.dayweek = dayweek;
   }
 
   public Integer getMonth() {
     return this.month;
   }
 
   public void setMonth(Integer month) {
     this.month = month;
   }
 
   public Integer getDay() {
     return this.day;
   }
 
   public void setDay(Integer day) {
     this.day = day;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 }

