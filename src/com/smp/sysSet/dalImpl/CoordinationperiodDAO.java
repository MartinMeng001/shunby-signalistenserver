 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationline;
 import com.smp.sysSet.domain.Coordinationperiod;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoordinationperiodDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationperiodDAO.class);
   public static final String SPEED = "speed";
 
   protected void initDao()
   {
   }
 
   public void save(Coordinationperiod transientInstance)
   {
     log.debug("saving Coordinationperiod instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationperiod transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationperiod persistentInstance)
   {
     log.debug("deleting Coordinationperiod instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coordinationperiod findById(Integer id) {
     log.debug("getting Coordinationperiod instance with id: " + id);
     try {
       return (Coordinationperiod)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationperiod", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationperiod instance) {
     log.debug("finding Coordinationperiod instance by example");
     try {
       List results = getHibernateTemplate().findByExample(instance);
       log.debug("find by example successful, result size: " + 
         results.size());
       return results;
     } catch (RuntimeException re) {
       log.error("find by example failed", re);
       throw re;
     }
   }
 
   public List findByProperty(String propertyName, Object value) {
     log.debug("finding Coordinationperiod instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationperiod as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByLineSpeed(Coordinationline line, Double speed) {
     Object[] args = { line, speed };
     List rtnlist = getHibernateTemplate().find("from Coordinationperiod as model where model.coordinationline=? and model.speed=?", args);
     if (rtnlist.size() >= 1) {
       return rtnlist;
     }
     return null;
   }
 
   public List findBySpeed(Object speed)
   {
     return findByProperty("speed", speed);
   }
 
   public List findAll() {
     log.debug("finding all Coordinationperiod instances");
     try {
       String queryString = "from Coordinationperiod";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationperiod merge(Coordinationperiod detachedInstance) {
     log.debug("merging Coordinationperiod instance");
     try {
       Coordinationperiod result = 
         (Coordinationperiod)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationperiod instance) {
     log.debug("attaching dirty Coordinationperiod instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationperiod instance) {
     log.debug("attaching clean Coordinationperiod instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationperiodDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationperiodDAO)ctx.getBean("CoordinationperiodDAO");
   }
 }

