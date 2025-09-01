 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.SysModuleevent;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SysModuleeventDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SysModuleeventDAO.class);
   public static final String EVENT = "event";
 
   protected void initDao()
   {
   }
 
   public void save(SysModuleevent transientInstance)
   {
     log.debug("saving SysModuleevent instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(SysModuleevent transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(SysModuleevent persistentInstance)
   {
     log.debug("deleting SysModuleevent instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public SysModuleevent findById(BigDecimal id) {
     log.debug("getting SysModuleevent instance with id: " + id);
     try {
       return (SysModuleevent)getHibernateTemplate()
         .get("com.smp.sysSet.domain.SysModuleevent", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(SysModuleevent instance) {
     log.debug("finding SysModuleevent instance by example");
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
     log.debug("finding SysModuleevent instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from SysModuleevent as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByEvent(Object event) {
     return findByProperty("event", event);
   }
 
   public List findAll() {
     log.debug("finding all SysModuleevent instances");
     try {
       String queryString = "from SysModuleevent";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public SysModuleevent merge(SysModuleevent detachedInstance) {
     log.debug("merging SysModuleevent instance");
     try {
       SysModuleevent result = 
         (SysModuleevent)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(SysModuleevent instance) {
     log.debug("attaching dirty SysModuleevent instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(SysModuleevent instance) {
     log.debug("attaching clean SysModuleevent instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SysModuleeventDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SysModuleeventDAO)ctx.getBean("SysModuleeventDAO");
   }
 }

