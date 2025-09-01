 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signalperiodschedule
   implements Serializable
 {
   private long itemid;
   private Signal signal;
   private Signalscheme signalscheme;
   private String name;
   private Integer year;
   private Integer month;
   private Integer day;
   private Integer endyear;
   private Integer endmonth;
   private Integer schemeno;
   private Integer endday;
   private Short writetcode;
   private Integer starthour;
   private Integer startminute;
   private Integer startsecond;
   private Integer endhour;
   private Integer endminute;
   private Integer endsecond;
   private String haswrite;
   private String isactive;
   private String available;
 
   public Integer getYear()
   {
     return this.year;
   }
 
   public void setYear(Integer year) {
     this.year = year;
   }
 
   public Integer getEndyear() {
     return this.endyear;
   }
 
   public void setEndyear(Integer endyear) {
     this.endyear = endyear;
   }
 
   public Integer getSchemeno()
   {
     return this.schemeno;
   }
 
   public void setSchemeno(Integer schemeno) {
     this.schemeno = schemeno;
   }
 
   public Integer getEndmonth() {
     return this.endmonth;
   }
 
   public void setEndmonth(Integer endmonth) {
     this.endmonth = endmonth;
   }
 
   public Integer getEndday() {
     return this.endday;
   }
 
   public void setEndday(Integer endday) {
     this.endday = endday;
   }
 
   public String getAvailable()
   {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Signalperiodschedule()
   {
   }
 
   public Signalperiodschedule(Signal signal, Signalscheme signalscheme, String name, Integer starthour, Integer startminute, Integer startsecond, String haswrite, String isactive, String available)
   {
     this.signal = signal;
     this.signalscheme = signalscheme;
     this.name = name;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.haswrite = haswrite;
     this.isactive = isactive;
     this.available = available;
   }
 
   public Signalperiodschedule(Signal signal, Signalscheme signalscheme, String name, Integer month, Integer day, Integer endmonth, Integer endday, Short writetcode, Integer starthour, Integer startminute, Integer startsecond, Integer endhour, Integer endminute, Integer endsecond, String haswrite, String isactive, String available)
   {
     this.signal = signal;
     this.signalscheme = signalscheme;
     this.name = name;
     this.month = month;
     this.day = day;
     this.endmonth = endmonth;
     this.endday = endday;
     this.writetcode = writetcode;
     this.starthour = starthour;
     this.startminute = startminute;
     this.startsecond = startsecond;
     this.endhour = endhour;
     this.endminute = endminute;
     this.endsecond = endsecond;
     this.haswrite = haswrite;
     this.isactive = isactive;
     this.available = available;
   }
 
   public long getItemid()
   {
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
 
   public Signalscheme getSignalscheme() {
     return this.signalscheme;
   }
 
   public void setSignalscheme(Signalscheme signalscheme) {
     this.signalscheme = signalscheme;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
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
 
   public Short getWritetcode() {
     return this.writetcode;
   }
 
   public void setWritetcode(Short writetcode) {
     this.writetcode = writetcode;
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
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 }

