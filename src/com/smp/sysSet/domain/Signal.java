 package com.smp.sysSet.domain;
 
 import java.io.Serializable;
 import java.util.HashSet;
 import java.util.Set;
 
 public class Signal
   implements Serializable
 {
   private Integer sigid;
   private BasCross basCross;
   private String code;
   private String ip;
   private String serverip;
   private Integer port;
   private Integer serverport;
   private String ntype;
   private String etype;
   private String stype;
   private String wtype;
   private Double ntypetemp;
   private Double etypetemp;
   private Double stypetemp;
   private Double wtypetemp;
   private String isown;
   private String mac;
   private Integer detectcycle;
   private Double hightemperature;
   private Double lowtemperature;
   private String isactive;
   private String haswrite;
   private String available;
   private String ntcip;
   private String ip2;
   private String mac2;
   private String version;
   public String getIp2() {
	return ip2;
}

public void setIp2(String ip2) {
	this.ip2 = ip2;
}

public String getMac2() {
	return mac2;
}

public void setMac2(String mac2) {
	this.mac2 = mac2;
}

private Set signalvideos = new HashSet(0);
   private Set signalvmscontents = new HashSet(0);
   private Set signaldayplans = new HashSet(0);
   private Set signaldayschedules = new HashSet(0);
   private Set signalexoutputs = new HashSet(0);
   private Set signalperiodchedules = new HashSet(0);
   private Set signaldetectors = new HashSet(0);
   private Set stagetables = new HashSet(0);
   private Set signalphases = new HashSet(0);
   private Set signalschemes = new HashSet(0);
   private Set signallightsrules = new HashSet(0);
   private Set signallightses = new HashSet(0);
   private Set signalcontrolseqs = new HashSet(0);
   private Set specialservicecontrols = new HashSet(0);
   private String readtimestr;
 
   public String getIsown()
   {
     return this.isown;
   }
 
   public void setIsown(String isown) {
     this.isown = isown;
   }
 
   public Double getNtypetemp() {
     return this.ntypetemp;
   }
 
   public void setNtypetemp(Double ntypetemp) {
     this.ntypetemp = ntypetemp;
   }
 
   public Double getEtypetemp() {
     return this.etypetemp;
   }
 
   public void setEtypetemp(Double etypetemp) {
     this.etypetemp = etypetemp;
   }
 
   public Double getStypetemp() {
     return this.stypetemp;
   }
 
   public void setStypetemp(Double stypetemp) {
     this.stypetemp = stypetemp;
   }
 
   public Double getWtypetemp() {
     return this.wtypetemp;
   }
 
   public void setWtypetemp(Double wtypetemp) {
     this.wtypetemp = wtypetemp;
   }
 
   public String getNtype() {
     return this.ntype;
   }
 
   public void setNtype(String ntype) {
     this.ntype = ntype;
   }
 
   public String getEtype() {
     return this.etype;
   }
 
   public void setEtype(String etype) {
     this.etype = etype;
   }
 
   public String getStype() {
     return this.stype;
   }
 
   public void setStype(String stype) {
     this.stype = stype;
   }
 
   public String getWtype() {
     return this.wtype;
   }
 
   public void setWtype(String wtype) {
     this.wtype = wtype;
   }
 
   public String getServerip() {
     return this.serverip;
   }
 
   public void setServerip(String serverip) {
     this.serverip = serverip;
   }
 
   public Integer getPort() {
     return this.port;
   }
 
   public void setPort(Integer port) {
     this.port = port;
   }
 
   public Integer getServerport() {
     return this.serverport;
   }
 
   public void setServerport(Integer serverport) {
     this.serverport = serverport;
   }
 
   public String getNtcip()
   {
	   //if(this.ntcip.equals("G")) return "100";
	   return this.ntcip;
   }
 
   public void setNtcip(String ntcip) {
     this.ntcip = ntcip;
   }
 
   public String getVersion() {
//	   if("1".equals(version)) return "New";
//	   if("0".equals(version)) return "Old";
//	   if(version == null) return "";
	   return version;
   }
   public String getVersion2() {
	   if("1".equals(version)) return "New";
	   if("0".equals(version)) return "Old";
	   if(version == null) return "";
	   return version;
   }

	public void setVersion(String version) {
		this.version = version;
	}

	public String getReadtimestr()
   {
     return this.readtimestr;
   }
   public boolean is4GType() {
	   if(this.readtimestr==null) return false;
	   if(this.readtimestr.length()<=4) return false;
	   if(this.readtimestr.charAt(4)=='1' || this.readtimestr.charAt(4)=='3') return true;
	   return false;
   }
   public int set4GType(boolean be4G) {
	   String ret="0;0;0;";
	   if(this.readtimestr.length()<=4) {
		   this.readtimestr = ret;
	   }
	   char[] typeArray = ret.toCharArray();
	   if(be4G) typeArray[4]='1';
	   else typeArray[4]='0';
	   
	   this.readtimestr = String.valueOf(typeArray);
	   return 1;
   }
   public int setConnectionType(int type) {
	   String ret="0;0;0;";
	   if(this.readtimestr.length()<=4) {
		   this.readtimestr = ret;
	   }
	   char[] typeArray = ret.toCharArray();
	   if(type=='1') typeArray[4]='1';
	   else if(type=='2') typeArray[4]='2';
	   else typeArray[4]='0';
	   
	   this.readtimestr = String.valueOf(typeArray);
	   return 1; 
   }
   
   public char getConnectioType() {
	   if(this.readtimestr.length()<=4) return '0';
	   return this.readtimestr.charAt(4);
   }
 
   public void setReadtimestr(String readtimestr) {
     this.readtimestr = readtimestr;
   }
   
                      public int getTimeChkServerFlag(){
                             if(this.readtimestr==null) return 0;
                             String[] items = this.readtimestr.split(";");
                             if(items.length<1) return 0;
                             return Integer.parseInt(items[0]);
                     }
                     public int getTimeAsBasicFlag(){
                             if(this.readtimestr==null) return 0;
                             String[] items = this.readtimestr.split(";");
                             if(items.length<2) return 0;
                             return Integer.parseInt(items[1]);
                     }
   public Signal()
   {
   }
 
   public Signal(BasCross basCross, String code, String isactive, String haswrite)
   {
     this.basCross = basCross;
     this.code = code;
     this.isactive = isactive;
     this.haswrite = haswrite;
   }
 
   public Signal(BasCross basCross, String code, String ip, String mac, Integer detectcycle, Double hightemperature, Double lowtemperature, 
		   String isactive, String haswrite, String available, Set signalvideos, Set signalvmscontents, Set signaldayplans, Set signaldayschedules, 
		   Set signalexoutputs, Set signalperiodchedules, Set signaldetectors, Set stagetables, Set signalphases, Set signalschemes, Set signallightsrules, 
		   Set signallightses, Set signalcontrolseqs, String serverip, Integer port, Integer serverport, String readtimestr)
   {
     this.basCross = basCross;
     this.code = code;
     this.ip = ip;
     this.serverip = serverip;
     this.port = port;
     this.mac = mac;
     this.serverport = serverport;
     this.detectcycle = detectcycle;
     this.hightemperature = hightemperature;
     this.lowtemperature = lowtemperature;
     this.isactive = isactive;
     this.haswrite = haswrite;
     this.signalvideos = signalvideos;
     this.signalvmscontents = signalvmscontents;
     this.available = available;
     this.signaldayplans = signaldayplans;
 
     this.signaldayschedules = signaldayschedules;
     this.signalexoutputs = signalexoutputs;
     this.signalperiodchedules = signalperiodchedules;
     this.signaldetectors = signaldetectors;
     this.stagetables = stagetables;
     this.signalphases = signalphases;
     this.signalschemes = signalschemes;
     this.signallightsrules = signallightsrules;
     this.signallightses = signallightses;
 
     this.signalcontrolseqs = signalcontrolseqs;
     this.readtimestr = readtimestr;
   }
   public Signal(BasCross basCross, String code, String ip, String mac, Integer detectcycle, Double hightemperature, Double lowtemperature, 
		   String isactive, String haswrite, String available, String ip2, String mac2, Set signalvideos, Set signalvmscontents, Set signaldayplans, Set signaldayschedules, 
		   Set signalexoutputs, Set signalperiodchedules, Set signaldetectors, Set stagetables, Set signalphases, Set signalschemes, Set signallightsrules, 
		   Set signallightses, Set signalcontrolseqs, String serverip, Integer port, Integer serverport, String readtimestr)
   {
     this.basCross = basCross;
     this.code = code;
     this.ip = ip;
     this.serverip = serverip;
     this.port = port;
     this.mac = mac;
     this.serverport = serverport;
     this.detectcycle = detectcycle;
     this.hightemperature = hightemperature;
     this.lowtemperature = lowtemperature;
     this.isactive = isactive;
     this.haswrite = haswrite;
     this.signalvideos = signalvideos;
     this.signalvmscontents = signalvmscontents;
     this.available = available;
     this.signaldayplans = signaldayplans;
 
     this.signaldayschedules = signaldayschedules;
     this.signalexoutputs = signalexoutputs;
     this.signalperiodchedules = signalperiodchedules;
     this.signaldetectors = signaldetectors;
     this.stagetables = stagetables;
     this.signalphases = signalphases;
     this.signalschemes = signalschemes;
     this.signallightsrules = signallightsrules;
     this.signallightses = signallightses;
 
     this.signalcontrolseqs = signalcontrolseqs;
     this.readtimestr = readtimestr;
     this.ip2 = ip2;
     this.mac2 = mac2;
   }
 
   public Integer getSigid()
   {
     return this.sigid;
   }
 
   public void setSigid(Integer sigid) {
     this.sigid = sigid;
   }
 
   public BasCross getBasCross() {
     return this.basCross;
   }
 
   public void setBasCross(BasCross basCross) {
     this.basCross = basCross;
   }
 
   public String getCode() {
     return this.code;
   }
 
   public void setCode(String code) {
     this.code = code;
   }
 
   public String getIp() {
     return this.ip;
   }
 
   public void setIp(String ip)
   {
     this.ip = ip;
   }
 
   public String getMac() {
     return this.mac;
   }
 
   public void setMac(String mac) {
     this.mac = mac;
   }
 
   public Integer getDetectcycle() {
     return this.detectcycle;
   }
 
   public void setDetectcycle(Integer detectcycle) {
     this.detectcycle = detectcycle;
   }
 
   public Double getHightemperature() {
     return this.hightemperature;
   }
 
   public void setHightemperature(Double hightemperature) {
     this.hightemperature = hightemperature;
   }
 
   public Double getLowtemperature() {
     return this.lowtemperature;
   }
 
   public void setLowtemperature(Double lowtemperature) {
     this.lowtemperature = lowtemperature;
   }
 
   public String getIsactive() {
     return this.isactive;
   }
 
   public void setIsactive(String i) {
     this.isactive = i;
   }
 
   public String getHaswrite() {
     return this.haswrite;
   }
 
   public void setHaswrite(String haswrite) {
     this.haswrite = haswrite;
   }
 
   public String getAvailable()
   {
     return this.available;
   }
 
   public void setAvailable(String available) {
     this.available = available;
   }
 
   public Set getSignalvideos() {
     return this.signalvideos;
   }
 
   public void setSignalvideos(Set signalvideos) {
     this.signalvideos = signalvideos;
   }
 
   public Set getSignalvmscontents() {
     return this.signalvmscontents;
   }
 
   public void setSignalvmscontents(Set signalvmscontents) {
     this.signalvmscontents = signalvmscontents;
   }
 
   public Set getSignaldayplans()
   {
     return this.signaldayplans;
   }
 
   public void setSignaldayplans(Set signaldayplans) {
     this.signaldayplans = signaldayplans;
   }
 
   public Set getSignaldayschedules()
   {
     return this.signaldayschedules;
   }
 
   public void setSignaldayschedules(Set signaldayschedules) {
     this.signaldayschedules = signaldayschedules;
   }
 
   public Set getSignalexoutputs() {
     return this.signalexoutputs;
   }
 
   public void setSignalexoutputs(Set signalexoutputs) {
     this.signalexoutputs = signalexoutputs;
   }
 
   public Set getSignalperiodchedules()
   {
     return this.signalperiodchedules;
   }
 
   public void setSignalperiodchedules(Set signalperiodchedules) {
     this.signalperiodchedules = signalperiodchedules;
   }
 
   public Set getSignaldetectors() {
     return this.signaldetectors;
   }
 
   public void setSignaldetectors(Set signaldetectors) {
     this.signaldetectors = signaldetectors;
   }
 
   public Set getStagetables() {
     return this.stagetables;
   }
 
   public void setStagetables(Set stagetables) {
     this.stagetables = stagetables;
   }
 
   public Set getSignalphases() {
     return this.signalphases;
   }
 
   public void setSignalphases(Set signalphases) {
     this.signalphases = signalphases;
   }
 
   public Set getSignalschemes() {
     return this.signalschemes;
   }
 
   public void setSignalschemes(Set signalschemes) {
     this.signalschemes = signalschemes;
   }
 
   public Set getSignallightsrules() {
     return this.signallightsrules;
   }
 
   public void setSignallightsrules(Set signallightsrules) {
     this.signallightsrules = signallightsrules;
   }
 
   public Set getSignallightses() {
     return this.signallightses;
   }
 
   public void setSignallightses(Set signallightses) {
     this.signallightses = signallightses;
   }
 
   public Set getSignalcontrolseqs() {
     return this.signalcontrolseqs;
   }
 
   public void setSignalcontrolseqs(Set signalcontrolseqs) {
     this.signalcontrolseqs = signalcontrolseqs;
   }
 
   public Set getSpecialservicecontrols() {
     return this.specialservicecontrols;
   }
 
   public void setSpecialservicecontrols(Set specialservicecontrols) {
     this.specialservicecontrols = specialservicecontrols;
   }
 }

