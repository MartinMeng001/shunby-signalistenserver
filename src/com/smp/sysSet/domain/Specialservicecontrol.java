 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.Date;
 
 public class Specialservicecontrol
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private SpecialservicecontrolId id;
   private Short prephaseno;
   private Date prephasetime;
   private Date prephaseclosetime;
 
   public Specialservicecontrol()
   {
   }
 
   public Specialservicecontrol(SpecialservicecontrolId id, Short prephaseno, Date prephasetime, Date prephaseclosetime)
   {
     this.id = id;
     this.prephaseno = prephaseno;
     this.prephasetime = prephasetime;
     this.prephaseclosetime = prephaseclosetime;
   }
 
   public SpecialservicecontrolId getId()
   {
     return this.id;
   }
 
   public void setId(SpecialservicecontrolId id) {
     this.id = id;
   }
 
   public Short getPrephaseno() {
     return this.prephaseno;
   }
 
   public void setPrephaseno(Short prephaseno) {
     this.prephaseno = prephaseno;
   }
 
   public Date getPrephasetime() {
     return this.prephasetime;
   }
 
   public void setPrephasetime(Date prephasetime) {
     this.prephasetime = prephasetime;
   }
 
   public Date getPrephaseclosetime() {
     return this.prephaseclosetime;
   }
 
   public void setPrephaseclosetime(Date prephaseclosetime) {
     this.prephaseclosetime = prephaseclosetime;
   }
 }

