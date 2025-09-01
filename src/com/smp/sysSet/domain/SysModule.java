 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 
 public class SysModule
   implements Serializable
 {
   private BigDecimal moduleId;
   private SysModule sysModule;
   private String modulename;
   private String moduleno;
   private BigDecimal seq;
   private String needright;
   private Integer versionno;
 
   public SysModule()
   {
   }
 
   public Integer getVersionno()
   {
     return this.versionno;
   }
 
   public void setVersionno(Integer versionno) {
     this.versionno = versionno;
   }
 
   public SysModule(String modulename, BigDecimal seq, String needright)
   {
     this.modulename = modulename;
     this.seq = seq;
     this.needright = needright;
   }
 
   public SysModule(SysModule sysModule, String modulename, String moduleno, BigDecimal seq, String needright)
   {
     this.sysModule = sysModule;
     this.modulename = modulename;
     this.moduleno = moduleno;
     this.seq = seq;
     this.needright = needright;
   }
 
   public BigDecimal getModuleId()
   {
     return this.moduleId;
   }
 
   public void setModuleId(BigDecimal moduleId) {
     this.moduleId = moduleId;
   }
 
   public SysModule getSysModule() {
     return this.sysModule;
   }
 
   public void setSysModule(SysModule sysModule) {
     this.sysModule = sysModule;
   }
 
   public String getModulename() {
     return this.modulename;
   }
 
   public void setModulename(String modulename) {
     this.modulename = modulename;
   }
 
   public String getModuleno() {
     return this.moduleno;
   }
 
   public void setModuleno(String moduleno) {
     this.moduleno = moduleno;
   }
 
   public BigDecimal getSeq() {
     return this.seq;
   }
 
   public void setSeq(BigDecimal seq) {
     this.seq = seq;
   }
 
   public String getNeedright() {
     return this.needright;
   }
 
   public void setNeedright(String needright) {
     this.needright = needright;
   }
 }

