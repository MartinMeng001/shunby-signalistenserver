 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class BasVideo
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private Integer itmeid;
   private BasCross basCross;
   private String videoLocation;
   private Integer seq;
 
   public Integer getItmeid()
   {
     return this.itmeid;
   }
   public void setItmeid(Integer itmeid) {
     this.itmeid = itmeid;
   }
   public BasCross getBasCross() {
     return this.basCross;
   }
   public void setBasCross(BasCross basCross) {
     this.basCross = basCross;
   }
   public String getVideoLocation() {
     return this.videoLocation;
   }
   public void setVideoLocation(String videoLocation) {
     this.videoLocation = videoLocation;
   }
   public Integer getSeq() {
     return this.seq;
   }
   public void setSeq(Integer seq) {
     this.seq = seq;
   }
 }

