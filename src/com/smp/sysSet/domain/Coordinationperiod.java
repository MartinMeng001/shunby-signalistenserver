 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Coordinationperiod
   implements Serializable
 {
   private Integer itemid;
   private BasSpecialperiod basSpecialperiod;
   private Coordinationline coordinationline;
   private BasHoliday basHoliday;
   private Integer dayweek;
   private Integer starthour;
   private Integer startminute;
   private Integer startsecond;
   private Integer endhour;
   private Integer endminute;
   private Integer endsecond;
   private Short speed;
   private Integer seq;
   private Set coordinationperiodcontrols = new HashSet(0);
 
   public Coordinationperiod()
   {
   }
 
   public Coordinationperiod(Coordinationline coordinationline, Integer starthour, Integer startminute, Integer startsecond, Short speed, Integer seq)
   {
     this.coordinationline = coordinationline;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.speed = speed;
     this.seq = seq;
   }
 
   public Coordinationperiod(BasSpecialperiod basSpecialperiod, Coordinationline coordinationline, BasHoliday basHoliday, Integer dayweek, Integer starthour, Integer startminute, Integer startsecond, Integer endhour, Integer endminute, Integer endsecond, Short speed, Integer seq, Set coordinationperiodcontrols)
   {
     this.basSpecialperiod = basSpecialperiod;
     this.coordinationline = coordinationline;
     this.basHoliday = basHoliday;
     this.dayweek = dayweek;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.endhour = endhour;
     this.endminute = endminute;
     this.endsecond = endsecond;
     this.speed = speed;
     this.seq = seq;
     this.coordinationperiodcontrols = coordinationperiodcontrols;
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
 
   public Coordinationline getCoordinationline() {
     return this.coordinationline;
   }
 
   public void setCoordinationline(Coordinationline coordinationline) {
     this.coordinationline = coordinationline;
   }
 
   public BasHoliday getBasHoliday() {
     return this.basHoliday;
   }
 
   public void setBasHoliday(BasHoliday basHoliday) {
     this.basHoliday = basHoliday;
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
 
   public Short getSpeed() {
     return this.speed;
   }
 
   public void setSpeed(Short speed) {
     this.speed = speed;
   }
 
   public Integer getSeq() {
     return this.seq;
   }
 
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
 
   public Set getCoordinationperiodcontrols() {
     return this.coordinationperiodcontrols;
   }
 
   public void setCoordinationperiodcontrols(Set coordinationperiodcontrols) {
     this.coordinationperiodcontrols = coordinationperiodcontrols;
   }
 }

