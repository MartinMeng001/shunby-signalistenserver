 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.math.BigDecimal;
 import java.sql.Timestamp;
 import java.util.Date;
 import java.util.HashSet;
import java.util.Iterator;
 import java.util.Set;
 
 public class Specialline
   implements Serializable
 {
   private Integer sid;
   private String name;
   private String direction;
   private Short speed;
   private BigDecimal passsecond;
   private Date starttime;
   private Date endtime;
   private String remark;
   private String isactive;
   private String haswrite;
   private Set specialservicecontrols = new HashSet(0);
   private Set specialservicecrosses = new HashSet(0);
 
   public Specialline()
   {
   }
 
   public Specialline(String name, String direction, Short speed, BigDecimal passsecond, Date starttime, Date endtime, String isactive, String haswrite)
   {
     this.name = name;
     this.direction = direction;
     this.speed = speed;
     this.passsecond = passsecond;
     this.starttime = starttime;
     this.endtime = endtime;
     this.isactive = isactive;
     this.haswrite = haswrite;
   }
 
   public Specialline(String name, String direction, Short speed, BigDecimal passsecond, Date starttime, Date endtime, String remark, String isactive, String haswrite, Set specialservicecontrols, Set specialservicecrosses)
   {
     this.name = name;
     this.direction = direction;
     this.speed = speed;
     this.passsecond = passsecond;
     this.starttime = starttime;
     this.endtime = endtime;
     this.remark = remark;
     this.isactive = isactive;
     this.haswrite = haswrite;
     this.specialservicecontrols = specialservicecontrols;
     this.specialservicecrosses = specialservicecrosses;
   }
 
   public Integer getSid()
   {
     return this.sid;
   }
 
   public void setSid(Integer sid) {
     this.sid = sid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getDirection() {
     return this.direction;
   }
 
   public void setDirection(String direction) {
     this.direction = direction;
   }
 
   public Short getSpeed() {
     return this.speed;
   }
 
   public void setSpeed(Short speed) {
     this.speed = speed;
   }
 
   public BigDecimal getPasssecond() {
     return this.passsecond;
   }
 
   public void setPasssecond(BigDecimal passsecond) {
     this.passsecond = passsecond;
   }
 
   public Date getStarttime() {
     return this.starttime;
   }
 
   public void setStarttime(Date starttime)
   {
     this.starttime = new Timestamp(starttime.getTime());
   }
 
   public Date getEndtime() {
     return this.endtime;
   }
 
   public void setEndtime(Date endtime) {
     this.endtime = new Timestamp(endtime.getTime());
   }
 
   public String getRemark()
   {
     return this.remark;
   }
 
   public void setRemark(String remark) {
     this.remark = remark;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String isactive) {
     this.isactive = isactive;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public Set getSpecialservicecontrols() {
     return this.specialservicecontrols;
   }
 
   public void setSpecialservicecontrols(Set specialservicecontrols) {
     this.specialservicecontrols = specialservicecontrols;
   }
   public int setCross2Crosslist(int crossid, String indir, String outdir){
           if(this.specialservicecrosses==null)return 0;
           int ret=0;
           Iterator<Specialservicecross> iterator=this.specialservicecrosses.iterator();
           Specialservicecross next=null;
           while(iterator.hasNext()){
                   next=(Specialservicecross)iterator.next();
                   if(next.getBasCross().getCrossid()==crossid){
                           ret=1;
                           break;
                   }
           }
           if(ret==1){
                Specialservicecross newcross = new Specialservicecross(next.getId(), next.getBasRoute(), next.getBasCross(), indir, outdir);
                this.specialservicecrosses.remove(next);
                this.specialservicecrosses.add(newcross);
           }
           return ret;
   }
   public Set getSpecialservicecrosses() {
     return this.specialservicecrosses;
   }
 
   public void setSpecialservicecrosses(Set specialservicecrosses) {
     this.specialservicecrosses = specialservicecrosses;
   }
 }

