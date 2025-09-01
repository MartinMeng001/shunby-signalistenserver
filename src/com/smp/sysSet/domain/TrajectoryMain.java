package com.smp.sysSet.domain;

import java.util.Date;
import java.io.Serializable;

public class TrajectoryMain implements Serializable {
    private Long trajectoryId;
    private String startCrossId;
    private String endCrossId;
    private Date updateTime;
    private int version;
    private int status;

    public TrajectoryMain() {
    }

    public TrajectoryMain(Long trajectoryId, String startCrossId, String endCrossId, Date updateTime, int version, int status) {
        this.trajectoryId = trajectoryId;
        this.startCrossId = startCrossId;
        this.endCrossId = endCrossId;
        this.updateTime = updateTime;
        this.version = version;
        this.status = status;
    }

    public Long getTrajectoryId() {
        return this.trajectoryId;
    }
    
    public void setTrajectoryId(Long trajectoryId) {
        this.trajectoryId = trajectoryId;
    }

    public String getStartCrossId() {
        return this.startCrossId;
    }
    
    public void setStartCrossId(String startCrossId) {
        this.startCrossId = startCrossId;
    }

    public String getEndCrossId() {
        return this.endCrossId;
    }
    
    public void setEndCrossId(String endCrossId) {
        this.endCrossId = endCrossId;
    }

    public Date getUpdateTime() {
        return this.updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public int getVersion() {
        return this.version;
    }
    
    public void setVersion(int version) {
        this.version = version;
    }

    public int getStatus() {
        return this.status;
    }
    
    public void setStatus(int status) {
        this.status = status;
    }
}
