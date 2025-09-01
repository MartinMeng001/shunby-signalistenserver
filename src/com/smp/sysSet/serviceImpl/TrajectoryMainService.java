package com.smp.sysSet.serviceImpl;

import java.util.List;
import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.TrajectoryMainDAO;
import com.smp.sysSet.domain.TrajectoryMain;
import com.smp.sysSet.service.ITrajectoryMainService;

public class TrajectoryMainService implements ITrajectoryMainService {

    @Override
    public String save(TrajectoryMain param) throws Exception {
        try {
            TrajectoryMainDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).save(param);
            return "success";
        } catch (Exception e) {
            System.out.println("TrajectoryMainService save exception: " + e.toString());
        }
        return "error";
    }

    @Override
    public String delete(Long trajectoryId) throws Exception {
        try {
            TrajectoryMain transientInstance = TrajectoryMainDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findById(trajectoryId);
            TrajectoryMainDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).delete(transientInstance);
            return "success";
        } catch (Exception e) {
        }
        return "error";
    }

    @Override
    public String update(TrajectoryMain param) throws Exception {
        try {
            TrajectoryMainDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).update(param);
            return "success";
        } catch (Exception e) {
        }
        return "error";
    }

    @Override
    public List<TrajectoryMain> findAll() throws Exception {
        try {
            return TrajectoryMainDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findAll();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public List<TrajectoryMain> findByStartEndCross(String startCrossId, String endCrossId) throws Exception {
        try {
            return TrajectoryMainDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findByStartEndCross(startCrossId, endCrossId);
        } catch (Exception ex) {
            System.out.println("TrajectoryMainService findByStartEndCross exception: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }
    
    @Override
    public TrajectoryMain findById(Long trajectoryId) throws Exception {
        try {
            return TrajectoryMainDAO.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findById(trajectoryId);
        } catch (Exception ex) {
            System.out.println("TrajectoryMainService findById exception: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }
    
    @Override
    public List<TrajectoryMain> findByStartEndCrossBidirectional(String startCrossId, String endCrossId) throws Exception {
        try {
            // 先查正向
            List<TrajectoryMain> forward = findByStartEndCross(startCrossId, endCrossId);
            if (forward != null && !forward.isEmpty()) {
                return forward;
            }
            // 找不到正向，查反向
            return findByStartEndCross(endCrossId, startCrossId);
        } catch (Exception ex) {
            System.out.println("TrajectoryMainService findByStartEndCrossBidirectional exception: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }
}
