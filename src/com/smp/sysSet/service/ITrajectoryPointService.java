package com.smp.sysSet.service;

import java.util.List;

import com.smp.sysSet.domain.TrajectoryPoint;

public interface ITrajectoryPointService {
    public String save(TrajectoryPoint param) throws Exception;
    public String delete(Long pointId) throws Exception;
    public String update(TrajectoryPoint param) throws Exception;
    public List<TrajectoryPoint> findByTrajectoryId(Long trajectoryId) throws Exception;
    public String deleteByTrajectoryId(Long trajectoryId) throws Exception;
}
