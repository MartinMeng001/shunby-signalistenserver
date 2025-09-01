 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Coorregionperiod
   implements Serializable
 {
   private Integer itemid;
   private BasSpecialperiod basSpecialperiod;
   private BasHoliday basHoliday;
   private Coorregion coorregion;
   private Integer dayweek;
   private Integer starthour;
   private Integer startminute;
   private Integer startsecond;
   private Integer endhour;
   private Integer endminute;
   private Integer endsecond;
   private Integer seq;
   private Set coorregionperiodcontrols = new HashSet(0);
 
   public Coorregionperiod()
   {
   }
 
   public Coorregionperiod(Coorregion coorregion, Integer starthour, Integer startminute, Integer startsecond, Integer seq)
   {
     this.coorregion = coorregion;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.seq = seq;
   }
 
   public Coorregionperiod(BasSpecialperiod basSpecialperiod, BasHoliday basHoliday, Coorregion coorregion, Integer dayweek, Integer starthour, Integer startminute, Integer startsecond, Integer endhour, Integer endminute, Integer endsecond, Integer seq, Set coorregionperiodcontrols)
   {
     this.basSpecialperiod = basSpecialperiod;
     this.basHoliday = basHoliday;
     this.coorregion = coorregion;
     this.dayweek = dayweek;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.endhour = endhour;
     this.endminute = endminute;
     this.endsecond = endsecond;
     this.seq = seq;
     this.coorregionperiodcontrols = coorregionperiodcontrols;
   }
 
   public Integer getItemid()
   {
     return this.itemid;
   }
 
   public void setItemid(Integer itemid) {
     this.itemid = itemid;
   }
 
   public BasSpecialperiod getBasSpecialperiod() {
     return this.basSpecialperiod;
   }
 
   public void setBasSpecialperiod(BasSpecialperiod basSpecialperiod) {
     this.basSpecialperiod = basSpecialperiod;
   }
 
   public BasHoliday getBasHoliday() {
     return this.basHoliday;
   }
 
   public void setBasHoliday(BasHoliday basHoliday) {
     this.basHoliday = basHoliday;
   }
 
   public Coorregion getCoorregion() {
     return this.coorregion;
   }
 
   public void setCoorregion(Coorregion coorregion) {
     this.coorregion = coorregion;
   }
 
   public Integer getDayweek() {
     return this.dayweek;
   }
 
   public void setDayweek(Integer dayweek) {
     this.dayweek = dayweek;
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
 
   public Integer getSeq() {
     return this.seq;
   }
 
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
 
   public Set getCoorregionperiodcontrols() {
     return this.coorregionperiodcontrols;
   }
 
   public void setCoorregionperiodcontrols(Set coorregionperiodcontrols) {
     this.coorregionperiodcontrols = coorregionperiodcontrols;
   }
 }

