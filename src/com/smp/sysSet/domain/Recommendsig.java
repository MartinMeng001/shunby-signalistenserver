 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Recommendsig
   implements Serializable
 {
   private RecommendsigId id;
   private String autoexecute;
 
   public Recommendsig()
   {
   }
 
   public Recommendsig(RecommendsigId id, String autoexecute)
   {
     this.id = id;
     this.autoexecute = autoexecute;
   }
 
   public RecommendsigId getId()
   {
     return this.id;
   }
 
   public void setId(RecommendsigId id) {
     this.id = id;
   }
 
   public String getAutoexecute() {
     return this.autoexecute;
   }
 
   public void setAutoexecute(String autoexecute) {
     this.autoexecute = autoexecute;
   }
 }

