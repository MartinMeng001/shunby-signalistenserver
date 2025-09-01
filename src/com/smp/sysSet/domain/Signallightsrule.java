 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Signallightsrule
   implements Serializable
 {
   private long itemid;
   private Signal signal;
   private String lights;
   private String direction;
   private String validlights;
   private String validdirection;
   private String haswrite;
   private Integer lightno;
   private Integer vlightno;
 
   public Integer getVlightno()
   {
     return this.vlightno;
   }
 
   public void setVlightno(Integer vlightno) {
     this.vlightno = vlightno;
   }
 
   public Integer getLightno() {
     return this.lightno;
   }
 
   public void setLightno(Integer lightno) {
     this.lightno = lightno;
   }
 
   public Signallightsrule()
   {
   }
 
   public Signallightsrule(Signal signal, String lights, String direction, String validlights, String validdirection, String haswrite, Integer lightno, Integer vlightno)
   {
     this.signal = signal;
     this.lights = lights;
     this.direction = direction;
     this.validlights = validlights;
     this.validdirection = validdirection;
     this.haswrite = haswrite;
     this.lightno = lightno;
     this.vlightno = vlightno;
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
 
   public String getLights() {
     return this.lights;
   }
 
   public void setLights(String lights) {
     this.lights = lights;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public String getValidlights() {
     return this.validlights;
   }
 
   public void setValidlights(String validlights) {
     this.validlights = validlights;
   }
 
   public String getValiddirection() {
     return this.validdirection;
   }
 
   public void setValiddirection(String validdirection) {
     this.validdirection = validdirection;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 }

