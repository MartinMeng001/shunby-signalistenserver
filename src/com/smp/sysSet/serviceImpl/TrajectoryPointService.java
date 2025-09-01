package com.smp.sysSet.serviceImpl;

import java.util.List;
import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.TrajectoryPointDAO;
import com.smp.sysSet.domain.TrajectoryPoint;
import com.smp.sysSet.service.ITrajectoryPointService;

public class TrajectoryPointService implements ITrajectoryPointService {

    @Override
    public String save(TrajectoryPoint param) throws Exception {
        try {
            TrajectoryPointDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).save(param);
            return "success";
        } catch (Exception e) {
            System.out.println("TrajectoryPointService save exception: " + e.toString());
        }
        return "error";
    }

    @Override
    public String delete(Long pointId) throws Exception {
        try {
            TrajectoryPoint transientInstance = TrajectoryPointDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findById(pointId);
            TrajectoryPointDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).delete(transientInstance);
            return "success";
        } catch (Exception e) {
        }
        return "error";
    }

    @Override
    public String update(TrajectoryPoint param) throws Exception {
        try {
            TrajectoryPointDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).update(param);
            return "success";
        } catch (Exception e) {
        }
        return "error";
    }

    @Override
    public List<TrajectoryPoint> findByTrajectoryId(Long trajectoryId) throws Exception {
        try {
            return TrajectoryPointDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findByTrajectoryId(trajectoryId);
        } catch (Exception ex) {
            System.out.println("TrajectoryPointService findByTrajectoryId exception: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public String deleteByTrajectoryId(Long trajectoryId) throws Exception {
        try {
            TrajectoryPointDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).deleteByTrajectoryId(trajectoryId);
            return "success";
        } catch (Exception e) {
            System.out.println("TrajectoryPointService deleteByTrajectoryId exception: " + e.toString());
        }
        return "error";
    }
}
