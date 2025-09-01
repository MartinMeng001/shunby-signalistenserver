package com.smp.sysSet.dalImpl;

import java.util.List;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
import com.smp.sysSet.domain.TrajectoryMain;

public class TrajectoryMainDAO extends HibernateDaoSupport {
    
    public static TrajectoryMainDAO getFromApplicationContext(ApplicationContext ctx) {
        return (TrajectoryMainDAO) ctx.getBean("TrajectoryMainDAO");
    }

    protected void initDao() {
    }

    public void save(TrajectoryMain transientInstance) throws Exception {
        try {
            getHibernateTemplate().save(transientInstance);
        } catch (RuntimeException re) {
            System.out.println("TrajectoryMainDAO save Exception: " + re.toString());
            throw re;
        }
    }

    public void update(TrajectoryMain transientInstance) throws Exception {
        try {
            getHibernateTemplate().update(transientInstance);
        } catch (RuntimeException re) {
            System.out.println("TrajectoryMainDAO update Exception: " + re.toString());
            throw re;
        }
    }

    public void delete(TrajectoryMain transientInstance) throws Exception {
        try {
            getHibernateTemplate().delete(transientInstance);
        } catch (RuntimeException re) {
            throw re;
        }
    }

    public TrajectoryMain findById(long id) {
        try {
            return (TrajectoryMain) getHibernateTemplate().get(
                "com.smp.sysSet.domain.TrajectoryMain", Long.valueOf(id));
        } catch (RuntimeException re) {
            throw re;
        }
    }

    public List<TrajectoryMain> findAll() {
        try {
            String queryString = "from TrajectoryMain order by trajectoryId asc";
            return getHibernateTemplate().find(queryString);
        } catch (RuntimeException re) {
            // throw re;
        }
        return null;
    }

    public List<TrajectoryMain> findByStartEndCross(String startCrossId, String endCrossId) {
        try {
            Object[] args = { startCrossId, endCrossId };
            return getHibernateTemplate().find(
                "from TrajectoryMain where startCrossId = ? and endCrossId = ? order by updateTime desc",
                args);
        } catch (RuntimeException re) {
            System.out.println("TrajectoryMain findByStartEndCross Exception: " + re.toString());
        }
        return null;
    }
}
