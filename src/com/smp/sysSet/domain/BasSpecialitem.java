 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasSpecialitem
   implements Serializable
 {
   private Integer itemid;
   private BasSpecialperiod basSpecialperiod;
   private BasSpecial basSpecial;
   private Set basSpecialitemcontrols = new HashSet(0);
 
   public BasSpecialitem()
   {
   }
 
   public BasSpecialitem(BasSpecialperiod basSpecialperiod, BasSpecial basSpecial)
   {
     this.basSpecialperiod = basSpecialperiod;
     this.basSpecial = basSpecial;
   }
 
   public BasSpecialitem(BasSpecialperiod basSpecialperiod, BasSpecial basSpecial, Set basSpecialitemcontrols)
   {
     this.basSpecialperiod = basSpecialperiod;
     this.basSpecial = basSpecial;
     this.basSpecialitemcontrols = basSpecialitemcontrols;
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
 
   public BasSpecial getBasSpecial() {
     return this.basSpecial;
   }
 
   public void setBasSpecial(BasSpecial basSpecial) {
     this.basSpecial = basSpecial;
   }
 
   public Set getBasSpecialitemcontrols() {
     return this.basSpecialitemcontrols;
   }
 
   public void setBasSpecialitemcontrols(Set basSpecialitemcontrols) {
     this.basSpecialitemcontrols = basSpecialitemcontrols;
   }
 }

