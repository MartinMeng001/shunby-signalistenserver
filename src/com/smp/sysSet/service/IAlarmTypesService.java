package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.AlarmTypes;

/**
 * 报警类型管理服务接口
 */
public abstract interface IAlarmTypesService {
    /**
     * 保存报警类型
     * @param param 报警类型对象
     * @return 操作结果
     * @throws Exception 操作异常
     */
    public abstract String save(AlarmTypes param) throws Exception;

    /**
     * 删除报警类型
     * @param id 报警类型ID
     * @return 操作结果
     * @throws Exception 操作异常
     */
    public abstract String delete(Long id) throws Exception;

    /**
     * 更新报警类型
     * @param param 报警类型对象
     * @return 操作结果
     * @throws Exception 操作异常
     */
    public abstract String update(AlarmTypes param) throws Exception;

    /**
     * 查询所有报警类型
     * @return 报警类型列表
     * @throws Exception 查询异常
     */
    public abstract List<AlarmTypes> findAll() throws Exception;

    /**
     * 分页查询报警类型
     * @param fromIndex 起始索引
     * @param toIndex 结束索引
     * @return 报警类型列表
     * @throws Exception 查询异常
     */
    public abstract List<AlarmTypes> findBetween(int fromIndex, int toIndex) throws Exception;
    
    /**
     * 根据报警代码查找报警类型
     * @param alarmCode 报警代码
     * @return 报警类型对象
     * @throws Exception 查询异常
     */
    public abstract AlarmTypes findByAlarmCode(String alarmCode) throws Exception;
    
    /**
     * 根据报警类别查询报警类型列表
     * @param category 报警类别
     * @return 报警类型列表
     * @throws Exception 查询异常
     */
    public abstract List<AlarmTypes> findByCategory(String category) throws Exception;
    
    /**
     * 根据报警等级查询报警类型列表
     * @param alarmLevel 报警等级
     * @return 报警类型列表
     * @throws Exception 查询异常
     */
    public abstract List<AlarmTypes> findByAlarmLevel(Integer alarmLevel) throws Exception;
    
    /**
     * 查询启用状态的报警类型列表
     * @return 启用状态的报警类型列表
     * @throws Exception 查询异常
     */
    public abstract List<AlarmTypes> findActiveAlarmTypes() throws Exception;
    /**
     * 检查指定报警类型是否被启用
     * @param alarmCode 报警类型代码
     * @return true:启用；false:未启用
     * @throws Exception 查询异常
     */
    public abstract boolean isAlarmTypeEnabled(String alarmCode) throws Exception;
}