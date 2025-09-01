 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasRoad implements Serializable
 {
   private Integer id;
   private String name;
   private String class_;
   private String orientation;
   private String isactive;
   private Integer codenumx;
   private Integer codenumy;
   private Set basRoadcrossroutes = new HashSet(0);
 
   public BasRoad()
   {
   }
 
   public BasRoad(String name, String class_, String orientation, String isactive)
   {
     this.name = name;
     this.class_ = class_;
     this.orientation = orientation;
     this.isactive = isactive;
   }
   public BasRoad(String name, String class_, String orientation, String isactive, Integer codenumX, Integer codenumY)
   {
	     this.name = name;
	     this.class_ = class_;
	     this.orientation = orientation;
	     this.isactive = isactive;
	     this.codenumx=codenumX;
	     this.codenumy=codenumY;
   }
 
   public BasRoad(String name, String class_, String orientation, String isactive, Set basRoadcrossroutes)
   {
     this.name = name;
     this.class_ = class_;
     this.orientation = orientation;
     this.isactive = isactive;
     this.basRoadcrossroutes = basRoadcrossroutes;
   }
   public BasRoad(String name, String class_, String orientation, String isactive, Integer codenumX, Integer codenumY, Set basRoadcrossroutes)
   {
     this.name = name;
     this.class_ = class_;
     this.orientation = orientation;
     this.isactive = isactive;
     this.codenumx=codenumX;
     this.codenumy=codenumY;
     this.basRoadcrossroutes = basRoadcrossroutes;
   }
 
   public Integer getId(){return this.id;} 
   public void setId(Integer id) {this.id = id;}
   
//   public Integer getCodeNumX(){return this.codenumx;}
//   public void setCodeNumX(Integer x){this.codenumx=x;}
//   
//   public Integer getCodeNumY(){return this.codenumy;}
//   public void setCodeNumY(Integer y){this.codenumy=y;}
   
   public Integer getCodenumx(){return this.codenumx;}
   public void setCodenumx(Integer x){this.codenumx=x;}
   
   public Integer getCodenumy(){return this.codenumy;}
   public void setCodenumy(Integer y){this.codenumy=y;}
   
   public String getName() {return this.name;}
   public void setName(String name) {this.name = name;}
 
   public String getClass_() {return this.class_;}
   public void setClass_(String class_) {this.class_ = class_;}
 
   public String getOrientation() {return this.orientation;}
   public void setOrientation(String orientation) {this.orientation = orientation;}
 
   public String getIsactive() {return this.isactive;}
   public void setIsactive(String isactive) {this.isactive = isactive;}
 
   public Set getBasRoadcrossroutes() {return this.basRoadcrossroutes;}
   public void setBasRoadcrossroutes(Set basRoadcrossroutes) {this.basRoadcrossroutes = basRoadcrossroutes;}
 }

