 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class CrossAndRoute
   implements Serializable
 {
   private Integer routeid;
   private Integer crossid;
   private String routename;
   private String crossname;
   private String indirection;
   private String outdirection;
 
   public String getRoutename()
   {
     return this.routename;
   }
 
   public void setRoutename(String routename)
   {
     this.routename = routename;
   }
 
   public String getCrossname()
   {
     return this.crossname;
   }
 
   public void setCrossname(String crossname)
   {
     this.crossname = crossname;
   }
 
   public Integer getRouteid()
   {
     return this.routeid;
   }
 
   public void setRouteid(Integer routeid)
   {
     this.routeid = routeid;
   }
 
   public Integer getCrossid()
   {
     return this.crossid;
   }
 
   public void setCrossid(Integer crossid)
   {
     this.crossid = crossid;
   }
 
   public String getIndirection()
   {
     return this.indirection;
   }
 
   public void setIndirection(String indirection)
   {
     this.indirection = indirection;
   }
 
   public String getOutdirection()
   {
     return this.outdirection;
   }
 
   public void setOutdirection(String outdirection)
   {
     this.outdirection = outdirection;
   }
 
   public CrossAndRoute()
   {
   }
 
   public CrossAndRoute(Integer basRoute, Integer basCross, String indirection, String outdirection, String crossname, String routename)
   {
     this.routeid = basRoute;
     this.crossid = basCross;
     this.indirection = indirection;
     this.outdirection = outdirection;
     this.routename = routename;
     this.crossname = crossname;
   }
 }

