package com.smp.sysSet.domain;

import java.io.Serializable;
import java.math.BigDecimal;

public class TrajectoryPoint implements Serializable {
    private Long pointId;
    private Long trajectoryId;
    private int sequenceNum;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private int version;
    // 添加关联属性
    private TrajectoryMain trajectoryMain;

    public TrajectoryPoint() {
    }

    public TrajectoryPoint(Long pointId, Long trajectoryId, int sequenceNum, 
            BigDecimal latitude, BigDecimal longitude, int version) {
        this.pointId = pointId;
        this.trajectoryId = trajectoryId;
        this.sequenceNum = sequenceNum;
        this.latitude = latitude;
        this.longitude = longitude;
        this.version = version;
    }

    public Long getPointId() {
        return this.pointId;
    }
    
    public void setPointId(Long pointId) {
        this.pointId = pointId;
    }

    public Long getTrajectoryId() {
        return this.trajectoryId;
    }
    
    public void setTrajectoryId(Long trajectoryId) {
        this.trajectoryId = trajectoryId;
    }

    public int getSequenceNum() {
        return this.sequenceNum;
    }
    
    public void setSequenceNum(int sequenceNum) {
        this.sequenceNum = sequenceNum;
    }

    public BigDecimal getLatitude() {
        return this.latitude;
    }
    
    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return this.longitude;
    }
    
    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public int getVersion() {
        return this.version;
    }
    
    public void setVersion(int version) {
        this.version = version;
    }
    // 添加getter和setter
    public TrajectoryMain getTrajectoryMain() {
        return this.trajectoryMain;
    }
    
    public void setTrajectoryMain(TrajectoryMain trajectoryMain) {
        this.trajectoryMain = trajectoryMain;
    }
}
