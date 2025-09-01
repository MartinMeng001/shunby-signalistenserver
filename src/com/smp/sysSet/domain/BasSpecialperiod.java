 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasSpecialperiod
   implements Serializable
 {
   private Integer specialperiodid;
   private String specialperiodtitle;
   private Integer year;
   private Integer month;
   private Integer day;
   private Integer starthour;
   private Integer startminute;
   private Integer startsecond;
   private Integer endhour;
   private Integer endminute;
   private Integer endsecond;
   private String isactive;
 
   public Integer getYear()
   {
     return this.year;
   }
 
   public void setYear(Integer year) {
     this.year = year;
   }
 
   public BasSpecialperiod()
   {
   }
 
   public BasSpecialperiod(String specialperiodtitle, Integer starthour, Integer startminute, Integer startsecond, String isactive)
   {
     this.specialperiodtitle = specialperiodtitle;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.isactive = isactive;
   }
 
   public BasSpecialperiod(String specialperiodtitle, Integer month, Integer day, Integer starthour, Integer startminute, Integer startsecond, Integer endhour, Integer endminute, Integer endsecond, String isactive)
   {
     this.specialperiodtitle = specialperiodtitle;
     this.month = month;
     this.day = day;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.endhour = endhour;
     this.endminute = endminute;
     this.endsecond = endsecond;
     this.isactive = isactive;
   }
 
   public Integer getSpecialperiodid()
   {
     return this.specialperiodid;
   }
 
   public void setSpecialperiodid(Integer specialperiodid) {
     this.specialperiodid = specialperiodid;
   }
 
   public String getSpecialperiodtitle() {
     return this.specialperiodtitle;
   }
 
   public void setSpecialperiodtitle(String specialperiodtitle) {
     this.specialperiodtitle = specialperiodtitle;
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
 
   public Integer getStarthour() {
     return this.starthour;
   }
 
   public void setStarthour(Integer starthour) {
     this.starthour = starthour;
   }
 
   public Integer getStartminute() {
     return this.startminute;
   }
 
   public void setStartminute(Integer startminute) {
     this.startminute = startminute;
   }
 
   public Integer getStartsecond() {
     return this.startsecond;
   }
 
   public void setStartsecond(Integer startsecond) {
     this.startsecond = startsecond;
   }
 
   public Integer getEndhour() {
     return this.endhour;
   }
 
   public void setEndhour(Integer endhour) {
     this.endhour = endhour;
   }
 
   public Integer getEndminute() {
     return this.endminute;
   }
 
   public void setEndminute(Integer endminute) {
     this.endminute = endminute;
   }
 
   public Integer getEndsecond() {
     return this.endsecond;
   }
 
   public void setEndsecond(Integer endsecond) {
     this.endsecond = endsecond;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 }

