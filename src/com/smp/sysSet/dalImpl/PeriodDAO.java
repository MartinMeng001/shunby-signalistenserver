 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Period;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class PeriodDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(PeriodDAO.class);
   public static final String CONTROLMODE = "controlmode";
   public static final String ISACTIVE = "isactive";
 
   protected void initDao()
   {
   }
 
   public void save(Period transientInstance)
   {
     log.debug("saving Period instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Period transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Period persistentInstance)
   {
     log.debug("deleting Period instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Period findById(Integer id) {
     log.debug("getting Period instance with id: " + id);
     try {
       return (Period)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Period", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Period instance) {
     log.debug("finding Period instance by example");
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
     log.debug("finding Period instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Period as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByControlmode(Object controlmode) {
     return findByProperty("controlmode", controlmode);
   }
 
   public List findByIsactive(Object isactive) {
     return findByProperty("isactive", isactive);
   }
 
   public List findAll() {
     log.debug("finding all Period instances");
     try {
       String queryString = "from Period";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Period merge(Period detachedInstance) {
     log.debug("merging Period instance");
     try {
       Period result = (Period)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Period instance) {
     log.debug("attaching dirty Period instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Period instance) {
     log.debug("attaching clean Period instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static PeriodDAO getFromApplicationContext(ApplicationContext ctx) {
     return (PeriodDAO)ctx.getBean("PeriodDAO");
   }
 }

