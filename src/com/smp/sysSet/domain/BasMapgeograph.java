 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasMapgeograph
   implements Serializable
 {
   private Integer gisid;
   private String name;
   private String coordinatesys;
   private Integer isbitmap;
   private String gisserver;
   private String gisuser;
   private String gispassword;
   private String gispublish;
   private Integer gislevel;
   private String remark;
   private String screenshotfile;
   private String isactive;
   private Set basCrossmaps = new HashSet(0);
 
   public BasMapgeograph()
   {
   }
 
   public BasMapgeograph(String name, String coordinatesys, Integer isbitmap, String gisserver, String gisuser, String gispassword, String gispublish, Integer gislevel, String isactive)
   {
     this.name = name;
     this.coordinatesys = coordinatesys;
     this.isbitmap = isbitmap;
     this.gisserver = gisserver;
     this.gisuser = gisuser;
     this.gispassword = gispassword;
     this.gispublish = gispublish;
     this.gislevel = gislevel;
     this.isactive = isactive;
   }
 
   public BasMapgeograph(String name, String coordinatesys, Integer isbitmap, String gisserver, String gisuser, String gispassword, String gispublish, Integer gislevel, String remark, String screenshotfile, String isactive)
   {
     this.name = name;
     this.coordinatesys = coordinatesys;
     this.isbitmap = isbitmap;
     this.gisserver = gisserver;
     this.gisuser = gisuser;
     this.gispassword = gispassword;
     this.gispublish = gispublish;
     this.gislevel = gislevel;
     this.remark = remark;
     this.screenshotfile = screenshotfile;
     this.isactive = isactive;
   }
 
   public Integer getGisid()
   {
     return this.gisid;
   }
 
   public void setGisid(Integer gisid) {
     this.gisid = gisid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getCoordinatesys() {
     return this.coordinatesys;
   }
 
   public void setCoordinatesys(String coordinatesys) {
     this.coordinatesys = coordinatesys;
   }
 
   public Integer getIsbitmap() {
     return this.isbitmap;
   }
 
   public void setIsbitmap(Integer isbitmap) {
     this.isbitmap = isbitmap;
   }
 
   public String getGisserver() {
     return this.gisserver;
   }
 
   public void setGisserver(String gisserver) {
     this.gisserver = gisserver;
   }
 
   public String getGisuser() {
     return this.gisuser;
   }
 
   public void setGisuser(String gisuser) {
     this.gisuser = gisuser;
   }
 
   public String getGispassword() {
     return this.gispassword;
   }
 
   public void setGispassword(String gispassword) {
     this.gispassword = gispassword;
   }
 
   public String getGispublish() {
     return this.gispublish;
   }
 
   public void setGispublish(String gispublish) {
     this.gispublish = gispublish;
   }
 
   public Integer getGislevel() {
     return this.gislevel;
   }
 
   public void setGislevel(Integer gislevel) {
     this.gislevel = gislevel;
   }
 
   public String getRemark() {
     return this.remark;
   }
 
   public void setRemark(String remark) {
     this.remark = remark;
   }
 
   public String getScreenshotfile() {
     return this.screenshotfile;
   }
 
   public void setScreenshotfile(String screenshotfile) {
     this.screenshotfile = screenshotfile;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
   public Set getBasCrossmaps() {
     return this.basCrossmaps;
   }
 
   public void setBasCrossmaps(Set basCrossmaps) {
     this.basCrossmaps = basCrossmaps;
   }
 }

