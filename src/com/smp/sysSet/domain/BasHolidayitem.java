 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class BasHolidayitem
   implements Serializable
 {
   private Integer itemid;
   private BasHoliday basHoliday;
   private BigDecimal hmonth;
   private BigDecimal hdate;
 
   public BasHolidayitem()
   {
   }
 
   public BasHolidayitem(BasHoliday basHoliday, BigDecimal hmonth, BigDecimal hdate)
   {
     this.basHoliday = basHoliday;
     this.hmonth = hmonth;
     this.hdate = hdate;
   }
 
   public Integer getItemid()
   {
     return this.itemid;
   }
 
   public void setItemid(Integer itemid) {
     this.itemid = itemid;
   }
 
   public BasHoliday getBasHoliday() {
     return this.basHoliday;
   }
 
   public void setBasHoliday(BasHoliday basHoliday) {
     this.basHoliday = basHoliday;
   }
 
   public BigDecimal getHmonth() {
     return this.hmonth;
   }
 
   public void setHmonth(BigDecimal hmonth) {
     this.hmonth = hmonth;
   }
 
   public BigDecimal getHdate() {
     return this.hdate;
   }
 
   public void setHdate(BigDecimal hdate) {
     this.hdate = hdate;
   }
 }

