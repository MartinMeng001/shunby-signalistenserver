 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class EventBuffer implements Serializable
 {
   private Integer sigid;
   private int findtime;
   private int no;
   private int childno;
 
   public Integer getSigid()
   {
     return this.sigid;
   }
 
   public void setSigid(Integer sigid) {
     this.sigid = sigid;
   }
 
   public int getFindtime() {
     return this.findtime;
   }
 
   public void setFindtime(int findtime) {
     this.findtime = findtime;
   }
 
   public int getNo() {
     return this.no;
   }
 
   public void setNo(int no) {
     this.no = no;
   }
 
   public int getChildno() {
     return this.childno;
   }
 
   public void setChildno(int childno) {
     this.childno = childno;
   }
 
   public EventBuffer(Integer sigid, int findtime, int no, int childno)
   {
     this.sigid = sigid;
     this.findtime = findtime;
     this.no = no;
     this.childno = childno;
   }
 }

