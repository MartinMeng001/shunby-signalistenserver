package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.TrajectoryMain;

public interface ITrajectoryMainService {
    public String save(TrajectoryMain param) throws Exception;
    public String delete(Long trajectoryId) throws Exception;
    public String update(TrajectoryMain param) throws Exception;
    public List<TrajectoryMain> findAll() throws Exception;
    public List<TrajectoryMain> findByStartEndCross(String startCrossId, String endCrossId) throws Exception;
    // 新增接口
    public TrajectoryMain findById(Long trajectoryId) throws Exception;
    public List<TrajectoryMain> findByStartEndCrossBidirectional(String startCrossId, String endCrossId) throws Exception;
}