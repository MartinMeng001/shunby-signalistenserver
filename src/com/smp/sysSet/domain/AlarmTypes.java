package com.smp.sysSet.domain;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * 报警类型管理实体类
 * 对应数据库表ALARM_TYPES
 */
public class AlarmTypes implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    // 报警类型唯一标识符
    private Long id;
    
    // 报警类型代码
    private String alarmCode;
    
    // 报警类型名称
    private String alarmName;
    
    // 报警等级：1-低级，2-中级，3-高级，4-严重
    private Integer alarmLevel;
    
    // 报警类别（系统报警、业务报警、安全报警等）
    private String category;
    
    // 子类别，如管控类报警的子类别
    private String subCategory;
    
    // 负责部门
    private String department;
    
    // 报警类型描述
    private String description;
    
    // 处理指南
    private String handlingGuide;
    
    // 是否启用：1-启用，0-禁用
    private Integer isActive;
    
    // 创建时间
    private Timestamp createdAt;
    
    // 更新时间
    private Timestamp updatedAt;
    
    /**
     * 默认构造函数
     */
    public AlarmTypes() {
    }
    
    /**
     * 带参数的构造函数
     */
    public AlarmTypes(String alarmCode, String alarmName, Integer alarmLevel, 
                    String category, String description, Integer isActive) {
        this.alarmCode = alarmCode;
        this.alarmName = alarmName;
        this.alarmLevel = alarmLevel;
        this.category = category;
        this.description = description;
        this.isActive = isActive;
    }
    
    // Getter和Setter方法
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getAlarmCode() {
        return alarmCode;
    }
    
    public void setAlarmCode(String alarmCode) {
        this.alarmCode = alarmCode;
    }
    
    public String getAlarmName() {
        return alarmName;
    }
    
    public void setAlarmName(String alarmName) {
        this.alarmName = alarmName;
    }
    
    public Integer getAlarmLevel() {
        return alarmLevel;
    }
    
    public void setAlarmLevel(Integer alarmLevel) {
        this.alarmLevel = alarmLevel;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public String getSubCategory() {
        return subCategory;
    }
    
    public void setSubCategory(String subCategory) {
        this.subCategory = subCategory;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getHandlingGuide() {
        return handlingGuide;
    }
    
    public void setHandlingGuide(String handlingGuide) {
        this.handlingGuide = handlingGuide;
    }
    
    public Integer getIsActive() {
        return isActive;
    }
    
    public void setIsActive(Integer isActive) {
        this.isActive = isActive;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "AlarmTypes [id=" + id + ", alarmCode=" + alarmCode + ", alarmName=" + alarmName + 
               ", alarmLevel=" + alarmLevel + ", category=" + category + 
               ", isActive=" + isActive + "]";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        AlarmTypes other = (AlarmTypes) obj;
        return id != null && id.equals(other.getId());
    }
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}