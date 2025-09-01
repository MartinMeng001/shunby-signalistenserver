 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class BasCross
   implements Serializable
 {
   private Integer crossid;
   private String name;
   private String code;
   private String shape;
   private Double longtitude;
   private Double latitude;
   private Integer length;
   private String isvalid;
   private String isown;
   private String ip;
   private String fiveDirection;
   private Double fiangle;
   private Double foangle;
   private Double niangle;
   private Double noangle;
   private Double eiangle;
   private Double eoangle;
   private Double siangle;
   private Double soangle;
   private Double wiangle;
   private Double woangle;
   private Integer nsaturation;
   private Integer esaturation;
   private Integer ssaturation;
   private Integer wsaturation;
   private String isactive;
   private Set basCrossmaps = new HashSet(0);
   private Set<BasChannelization> basChannelizations = new HashSet(0);
   private Signal signal;
   private Set<Signal> crosssignal = new HashSet(0);
   private Set<BasVideo> basVideo = new HashSet(0);

 
   public String getIsActive()
   {
	   return this.isactive;
   }
   public Double getFiangle()
   {
     return this.fiangle;
   }
 
   public void setFiangle(Double fiangle) {
     this.fiangle = fiangle;
   }
 
   public String getFiveDirection()
   {
     return this.fiveDirection;
   }
 
   public void setFiveDirection(String fiveDirection) {
     this.fiveDirection = fiveDirection;
   }
 
   public Double getFoangle() {
     return this.foangle;
   }
 
   public void setFoangle(Double foangle) {
     this.foangle = foangle;
   }
 
   public Double getNiangle() {
     return this.niangle;
   }
 
   public void setNiangle(Double niangle) {
     this.niangle = niangle;
   }
 
   public Double getNoangle() {
     return this.noangle;
   }
 
   public void setNoangle(Double noangle) {
     this.noangle = noangle;
   }
 
   public Double getEiangle() {
     return this.eiangle;
   }
 
   public void setEiangle(Double eiangle) {
     this.eiangle = eiangle;
   }
 
   public Double getEoangle() {
     return this.eoangle;
   }
 
   public void setEoangle(Double eoangle) {
     this.eoangle = eoangle;
   }
 
   public Double getSiangle() {
     return this.siangle;
   }
 
   public void setSiangle(Double siangle) {
     this.siangle = siangle;
   }
 
   public Double getSoangle() {
     return this.soangle;
   }
 
   public void setSoangle(Double soangle) {
     this.soangle = soangle;
   }
 
   public Double getWiangle() {
     return this.wiangle;
   }
 
   public void setWiangle(Double wiangle) {
     this.wiangle = wiangle;
   }
 
   public Double getWoangle() {
     return this.woangle;
   }
 
   public void setWoangle(Double woangle) {
     this.woangle = woangle;
   }
 
   public String getIsown()
   {
     return this.isown;
   }
 
   public void setIsown(String isown) {
     this.isown = isown;
   }
 
   public String getIp() {
     return this.ip;
   }
 
   public void setIp(String ip) {
     this.ip = ip;
   }
 
   public Set<Signal> getCrosssignal()
   {
     return this.crosssignal;
   }
 
   public void setCrosssignal(Set<Signal> crosssignal) {
     this.crosssignal = crosssignal;
   }
 
   public BasCross()
   {
   }
 
   public BasCross(String name, String code, String shape, Double longtitude, Double latitude, String isvalid, String isactive, String isown, String ip)
   {
     this.name = name;
     this.code = code;
     this.shape = shape;
     this.longtitude = longtitude;
     this.latitude = latitude;
     this.isvalid = isvalid;
     this.isactive = isactive;
     this.isown = isown;
     this.ip = ip;
   }
 
   public BasCross(String name, String code, String shape, Double longtitude, Double latitude, Integer length, String isvalid, String isactive, Set crosssignal, Signal signal, Set basChannelizations, String isown, String ip)
   {
     this.name = name;
     this.code = code;
     this.shape = shape;
     this.longtitude = longtitude;
     this.latitude = latitude;
     this.length = length;
     this.isvalid = isvalid;
     this.isactive = isactive;
     this.crosssignal = crosssignal;
     this.signal = signal;
     this.basChannelizations = basChannelizations;
     this.isown = isown;
     this.ip = ip;
   }
 
   public Integer getCrossid()
   {
     return this.crossid;
   }
 
   public void setCrossid(Integer crossid) {
     this.crossid = crossid;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getCode() {
     return this.code;
   }
 
   public void setCode(String code) {
     this.code = code;
   }
 
   public String getShape() {
     return this.shape;
   }
 
   public void setShape(String shape) {
     this.shape = shape;
   }
 
   public Double getLongtitude() {
     return this.longtitude;
   }
   public float getLongtitudeF() {
	   return Double.valueOf(this.longtitude).floatValue();
	   }
 
   public void setLongtitude(Double longtitude) {
     this.longtitude = longtitude;
   }
 
   public Double getLatitude() {
     return this.latitude;
   }
   public float getLatitudeF() {
	     return Double.valueOf(this.latitude).floatValue();
	   }
 
   public void setLatitude(Double latitude) {
     this.latitude = latitude;
   }
 
   public Integer getLength() {
     return this.length;
   }
 
   public void setLength(Integer length) {
     this.length = length;
   }
 
   public String getIsvalid() {
     return this.isvalid;
   }
 
   public void setIsvalid(String isvalid) {
     this.isvalid = isvalid;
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
 
   public Set<BasChannelization> getBasChannelizations() {
     return this.basChannelizations;
   }
 
   public void setBasChannelizations(Set<BasChannelization> basChannelizations) {
     this.basChannelizations = basChannelizations;
   }
 
   public Set<BasVideo> getBasVideo() {
     return this.basVideo;
   }
 
   public void setBasVideo(Set<BasVideo> basVideo) {
     this.basVideo = basVideo;
   }

	public Integer getNsaturation() {
		return nsaturation;
	}
	
	public void setNsaturation(Integer nsaturation) {
		this.nsaturation = nsaturation;
	}
	
	public Integer getEsaturation() {
		return esaturation;
	}
	
	public void setEsaturation(Integer esaturation) {
		this.esaturation = esaturation;
	}
	
	public Integer getSsaturation() {
		return ssaturation;
	}
	
	public void setSsaturation(Integer ssaturation) {
		this.ssaturation = ssaturation;
	}

	public Integer getWsaturation() {
		return wsaturation;
	}

	public void setWsaturation(Integer wsaturation) {
		this.wsaturation = wsaturation;
	}

	public Signal getSignal() {
		return signal;
	}

	public void setSignal(Signal signal) {
		this.signal = signal;
	}
	
	

 }

