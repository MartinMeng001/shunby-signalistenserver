 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 
 public class Eventtype
   implements Serializable
 {
   private Integer id;
   private String name;
   private int code;
   private Long clearsecond;
   private Integer maxlength;
   private String remark;
   private Integer childcode;
 
   public Eventtype()
   {
   }
 
   public Eventtype(String name, Short code)
   {
     this.name = name;
     this.code = code.shortValue();
   }
 
   public Eventtype(String name, Short code, Long clearsecond, Integer maxlength, String remark)
   {
     this.name = name;
     this.code = code.shortValue();
     this.clearsecond = clearsecond;
     this.maxlength = maxlength;
     this.remark = remark;
   }
 
   public Integer getId()
   {
     return this.id;
   }
 
   public void setId(Integer id) {
     this.id = id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public int getCode() {
     return this.code;
   }
 
   public void setCode(int code) {
     this.code = code;
   }
 
   public Long getClearsecond() {
     return this.clearsecond;
   }
 
   public void setClearsecond(Long clearsecond) {
     this.clearsecond = clearsecond;
   }
 
   public Integer getMaxlength() {
     return this.maxlength;
   }
 
   public void setMaxlength(Integer maxlength) {
     this.maxlength = maxlength;
   }
 
   public String getRemark() {
     return this.remark;
   }
 
   public void setRemark(String remark) {
     this.remark = remark;
   }
 
   public Integer getChildcode() {
     return this.childcode;
   }
 
   public void setChildcode(Integer childcode) {
     this.childcode = childcode;
   }
 }

