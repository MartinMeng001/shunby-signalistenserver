 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signaldayschedule implements Serializable
 {
   private long itemid;
   private Signal signal;
   private Signaldayplan signaldayplan;
   private String name;
   private String type;
   private Integer dayweek;
   private Integer month;
   private Integer day;
   private Integer year;
   private Integer toyear;
   private Integer tomonth;
   private Integer today;
   private Integer schemeno;
   private Integer writetcode;
   private String isactive;
   private String sourcetype;
   //private Integer sourcetype;
   private String haswrite;
   private String available;
 
   public Integer getYear()
   {
     return this.year;
   }
 
   public void setYear(Integer year) {
     this.year = year;
   }
 
   public Integer getToyear() {
     return this.toyear;
   }
 
   public void setToyear(Integer toyear) {
     this.toyear = toyear;
   }
 
   public Integer getSchemeno()
   {
     return this.schemeno;
   }
 
   public void setSchemeno(Integer schemeno) {
     this.schemeno = schemeno;
   }
   public Integer getTomonth() {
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
 
   public Signaldayschedule()
   {
   }
 
   public Signaldayschedule(Signal signal, Signaldayplan signaldayplan, String name, String type, String isactive, String sourcetype, String haswrite, String available)
   {
     this.signal = signal;
     this.signaldayplan = signaldayplan;
     this.name = name;
     this.type = type;
     this.isactive = isactive;
     //this.sourcetype = Integer.valueOf(sourcetype);	// change to dayplan number
     this.sourcetype = sourcetype;
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public Signaldayschedule(Signal signal, Signaldayplan signaldayplan, String name, String type, Integer dayweek, Integer month, Integer today, String isactive, String sourcetype, String haswrite, String available)
   {
     this.signal = signal;
     this.signaldayplan = signaldayplan;
     this.name = name;
     this.type = type;
     this.dayweek = dayweek;
     this.month = month;
     this.isactive = isactive;
     this.sourcetype = sourcetype;
     //this.sourcetype = Integer.valueOf(sourcetype);	
     this.haswrite = haswrite;
     this.available = available;
   }
 
   public String getAvailable()
   {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public long getItemid() {
     return this.itemid;
   }
 
   public void setItemid(long itemid) {
     this.itemid = itemid;
   }
 
   public Signal getSignal() {
     return this.signal;
   }
 
   public void setSignal(Signal signal) {
     this.signal = signal;
   }
 
   public Signaldayplan getSignaldayplan() {
     return this.signaldayplan;
   }
 
   public void setSignaldayplan(Signaldayplan signaldayplan) {
     this.signaldayplan = signaldayplan;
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
 
   public Integer getWritetcode() {
     return this.writetcode;
   }
 
   public void setWritetcode(Integer writetcode) {
     this.writetcode = writetcode;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public String getSourcetype() {
	   //return String.valueOf(this.sourcetype);
	  //return this.sourcetype.trim();
     return this.sourcetype;
   }
 
   public void setSourcetype(String sourcetype) {
	   //this.sourcetype = Integer.valueOf(sourcetype);	
     this.sourcetype = sourcetype;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 }

