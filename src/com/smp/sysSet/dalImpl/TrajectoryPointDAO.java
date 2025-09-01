package com.smp.sysSet.dalImpl;

import java.util.List;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.TrajectoryPoint;

public class TrajectoryPointDAO extends HibernateDaoSupport {
    
    public static TrajectoryPointDAO getFromApplicationContext(ApplicationContext ctx) {
        return (TrajectoryPointDAO) ctx.getBean("TrajectoryPointDAO");
    }

    protected void initDao() {
    }

    public void save(TrajectoryPoint transientInstance) throws Exception {
        try {
            getHibernateTemplate().save(transientInstance);
        } catch (RuntimeException re) {
            System.out.println("TrajectoryPointDAO save Exception: " + re.toString());
            throw re;
        }
    }

    public void update(TrajectoryPoint transientInstance) throws Exception {
        try {
            getHibernateTemplate().update(transientInstance);
        } catch (RuntimeException re) {
            System.out.println("TrajectoryPointDAO update Exception: " + re.toString());
            throw re;
        }
    }

    public void delete(TrajectoryPoint transientInstance) throws Exception {
        try {
            getHibernateTemplate().delete(transientInstance);
        } catch (RuntimeException re) {
            throw re;
        }
    }

    public TrajectoryPoint findById(long id) {
        try {
            return (TrajectoryPoint) getHibernateTemplate().get(
                "com.smp.sysSet.domain.TrajectoryPoint", Long.valueOf(id));
        } catch (RuntimeException re) {
            throw re;
        }
    }

    public List<TrajectoryPoint> findByTrajectoryId(Long trajectoryId) {
        try {
            String queryString = "from TrajectoryPoint where trajectoryId = ? order by sequenceNum asc";
            return getHibernateTemplate().find(queryString, trajectoryId);
        } catch (RuntimeException re) {
            System.out.println("TrajectoryPoint findByTrajectoryId Exception: " + re.toString());
        }
        return null;
    }

    public void deleteByTrajectoryId(Long trajectoryId) throws Exception {
        try {
            String queryString = "delete from TrajectoryPoint where trajectoryId = ?";
            getHibernateTemplate().bulkUpdate(queryString, trajectoryId);
        } catch (RuntimeException re) {
            System.out.println("TrajectoryPoint deleteByTrajectoryId Exception: " + re.toString());
            throw re;
        }
    }
}
