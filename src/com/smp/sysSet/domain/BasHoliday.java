 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasHoliday
   implements Serializable
 {
   private Integer holidayid;
   private String holidayname;
   private Integer frommonth;
   private Integer fromdate;
   private Integer tomonth;
   private Integer todate;
   private Integer fromyear;
   private Integer toyear;
   private String isactive;
   private Set basHolidayitems = new HashSet(0);
 
   public Integer getFromyear()
   {
     return this.fromyear;
   }
 
   public void setFromyear(Integer fromyear) {
     this.fromyear = fromyear;
   }
 
   public Integer getToyear() {
     return this.toyear;
   }
 
   public void setToyear(Integer toyear) {
     this.toyear = toyear;
   }
 
   public BasHoliday()
   {
   }
 
   public BasHoliday(String holidayname, Integer frommonth, Integer fromdate, Integer tomonth, Integer todate, String isactive)
   {
     this.holidayname = holidayname;
     this.frommonth = frommonth;
     this.fromdate = fromdate;
     this.tomonth = tomonth;
     this.todate = todate;
     this.isactive = isactive;
   }
 
   public BasHoliday(String holidayname, Integer frommonth, Integer fromdate, Integer tomonth, Integer todate, String isactive, Set basHolidayitems)
   {
     this.holidayname = holidayname;
     this.frommonth = frommonth;
     this.fromdate = fromdate;
     this.tomonth = tomonth;
     this.todate = todate;
     this.isactive = isactive;
     this.basHolidayitems = basHolidayitems;
   }
 
   public Integer getHolidayid()
   {
     return this.holidayid;
   }
 
   public void setHolidayid(Integer holidayid) {
     this.holidayid = holidayid;
   }
 
   public String getHolidayname() {
     return this.holidayname;
   }
 
   public void setHolidayname(String holidayname) {
     this.holidayname = holidayname;
   }
 
   public Integer getFrommonth() {
     return this.frommonth;
   }
 
   public void setFrommonth(Integer frommonth) {
     this.frommonth = frommonth;
   }
 
   public Integer getFromdate() {
     return this.fromdate;
   }
 
   public void setFromdate(Integer fromdate) {
     this.fromdate = fromdate;
   }
 
   public Integer getTomonth() {
     return this.tomonth;
   }
 
   public void setTomonth(Integer tomonth) {
     this.tomonth = tomonth;
   }
 
   public Integer getTodate() {
     return this.todate;
   }
 
   public void setTodate(Integer todate) {
     this.todate = todate;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public Set getBasHolidayitems() {
     return this.basHolidayitems;
   }
 
   public void setBasHolidayitems(Set basHolidayitems) {
     this.basHolidayitems = basHolidayitems;
   }
 }

