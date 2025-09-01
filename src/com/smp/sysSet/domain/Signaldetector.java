 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class Signaldetector
   implements Serializable
 {
   private long itemid;
   private Signal signal;
   private String code;
   private BigDecimal seq;
   private String type;
   private String feature;
   private String direction;
   private BigDecimal laneno;
   private Double lengthtocross;
   private String haswrite;
   private String available;
   private String ip;
   private Integer portno;
   private Integer lengthtostop;
   private Integer saturationrate;
   private Integer saturationsecond;
   private Integer saturationnum;
   private Integer isuse;
   private Integer phno;
 
   public Integer getPhno()
   {
     return this.phno;
   }
 
   public void setPhno(Integer phno) {
     this.phno = phno;
   }
 
   public Integer getPortno() {
     return this.portno;
   }
 
   public void setPortno(Integer portno) {
     this.portno = portno;
   }
 
   public String getIp() {
     return this.ip;
   }
 
   public void setIp(String ip) {
     this.ip = ip;
   }
 
   public String getAvailable() {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Signaldetector()
   {
   }
 
   public Signaldetector(Signal signal, String code, BigDecimal seq, String type, String feature, String direction, BigDecimal laneno, Double lengthtocross, String haswrite, String available, String ip, Integer portno)
   {
     this.signal = signal;
     this.code = code;
     this.seq = seq;
     this.type = type;
     this.feature = feature;
     this.direction = direction;
     this.laneno = laneno;
     this.lengthtocross = lengthtocross;
     this.haswrite = haswrite;
     this.available = available;
     this.ip = ip;
     this.portno = portno;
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
 
   public String getCode() {
     return this.code;
   }
 
   public void setCode(String code) {
     this.code = code;
   }
 
   public BigDecimal getSeq() {
     return this.seq;
   }
 
   public void setSeq(BigDecimal seq) {
     this.seq = seq;
   }
 
   public String getType() {
     return this.type;
   }
 
   public void setType(String type) {
     this.type = type;
   }
 
   public String getFeature() {
     return this.feature;
   }
 
   public void setFeature(String feature) {
     this.feature = feature;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public BigDecimal getLaneno() {
     return this.laneno;
   }
 
   public void setLaneno(BigDecimal laneno) {
     this.laneno = laneno;
   }
 
   public Double getLengthtocross() {
     return this.lengthtocross;
   }
 
   public void setLengthtocross(Double lengthtocross) {
     this.lengthtocross = lengthtocross;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public Integer getLengthtostop() {
     return this.lengthtostop;
   }
 
   public void setLengthtostop(Integer lengthtostop) {
     this.lengthtostop = lengthtostop;
   }
 
   public Integer getSaturationrate() {
     return this.saturationrate;
   }
 
   public void setSaturationrate(Integer saturationrate) {
     this.saturationrate = saturationrate;
   }
 
   public Integer getSaturationsecond() {
     return this.saturationsecond;
   }
 
   public void setSaturationsecond(Integer saturationsecond) {
     this.saturationsecond = saturationsecond;
   }
 
   public Integer getSaturationnum() {
     return this.saturationnum;
   }
 
   public void setSaturationnum(Integer saturationnum) {
     this.saturationnum = saturationnum;
   }
 
   public Integer getIsuse() {
     return this.isuse;
   }
 
   public void setIsuse(Integer isuse) {
     this.isuse = isuse;
   }
 }

