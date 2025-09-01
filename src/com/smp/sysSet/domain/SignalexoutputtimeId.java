 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.Date;
 
 public class SignalexoutputtimeId
   implements Serializable
 {
   private Signalexoutput signalexoutput;
   private Date starttime;
   private Date endtime;
 
   public SignalexoutputtimeId()
   {
   }
 
   public SignalexoutputtimeId(Signalexoutput signalexoutput, Date starttime, Date endtime)
   {
     this.signalexoutput = signalexoutput;
     this.starttime = starttime;
     this.endtime = endtime;
   }
 
   public Signalexoutput getSignalexoutput()
   {
     return this.signalexoutput;
   }
 
   public void setSignalexoutput(Signalexoutput signalexoutput) {
     this.signalexoutput = signalexoutput;
   }
 
   public Date getStarttime() {
     return this.starttime;
   }
 
   public void setStarttime(Date starttime) {
     this.starttime = starttime;
   }
 
   public Date getEndtime() {
     return this.endtime;
   }
 
   public void setEndtime(Date endtime) {
     this.endtime = endtime;
   }
 
   public boolean equals(Object other) {
     if (this == other)
       return true;
     if (other == null)
       return false;
     if (!(other instanceof SignalexoutputtimeId))
       return false;
     SignalexoutputtimeId castOther = (SignalexoutputtimeId)other;
 
     return ((getSignalexoutput() == castOther.getSignalexoutput()) || (
       (getSignalexoutput() != null) && 
       (castOther.getSignalexoutput() != null) && 
       (getSignalexoutput().equals(castOther.getSignalexoutput())))) && 
       ((getStarttime() == castOther.getStarttime()) || (
       (getStarttime() != null) && 
       (castOther.getStarttime() != null) && 
       (getStarttime().equals(castOther.getStarttime())))) && (
       (getEndtime() == castOther.getEndtime()) || (
       (getEndtime() != null) && 
       (castOther.getEndtime() != null) && 
       (getEndtime()
       .equals(castOther.getEndtime()))));
   }
 
   public int hashCode() {
     int result = 17;
 
     result = 37 * 
       result + (
       getSignalexoutput() == null ? 0 : getSignalexoutput()
       .hashCode());
     result = 37 * result + (
       getStarttime() == null ? 0 : getStarttime().hashCode());
     result = 37 * result + (
       getEndtime() == null ? 0 : getEndtime().hashCode());
     return result;
   }
 }

