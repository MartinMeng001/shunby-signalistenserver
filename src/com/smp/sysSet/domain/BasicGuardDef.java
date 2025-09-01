package com.smp.sysSet.domain;

import java.io.Serializable;

public class BasicGuardDef implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private Integer sigId;
    private Integer guardId;
    private String guardName;
    private String guardChannels;
    private Integer used;
    
    // Default constructor
    public BasicGuardDef() {}
    public BasicGuardDef(Long id, int sigid, int guardId, String guardname, String guardChannels, int used) {
    	this.id = id;
    	this.sigId = sigid;
    	this.guardId = guardId;
    	this.guardName = guardname;
    	this.guardChannels = guardChannels;
    	this.used = used;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getSigId() {
        return sigId;
    }
    
    public void setSigId(Integer sigId) {
        this.sigId = sigId;
    }
    
    public Integer getGuardId() {
        return guardId;
    }
    
    public void setGuardId(Integer guardId) {
        this.guardId = guardId;
    }
    
    public String getGuardName() {
        return guardName;
    }
    
    public void setGuardName(String guardName) {
        this.guardName = guardName;
    }
    
    public String getGuardChannels() {
        return guardChannels;
    }
    
    public void setGuardChannels(String guardChannels) {
        this.guardChannels = guardChannels;
    }
    
    public Integer getUsed() {
        return used;
    }
    
    public void setUsed(Integer used) {
        this.used = used;
    }
}
