 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coorregionperiod;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoorregionperiodDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoorregionperiodDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(Coorregionperiod transientInstance)
   {
     log.debug("saving Coorregionperiod instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coorregionperiod transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coorregionperiod persistentInstance)
   {
     log.debug("deleting Coorregionperiod instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coorregionperiod findById(Integer id) {
     log.debug("getting Coorregionperiod instance with id: " + id);
     try {
       return (Coorregionperiod)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coorregionperiod", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coorregionperiod instance) {
     log.debug("finding Coorregionperiod instance by example");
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
     log.debug("finding Coorregionperiod instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coorregionperiod as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all Coorregionperiod instances");
     try {
       String queryString = "from Coorregionperiod";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coorregionperiod merge(Coorregionperiod detachedInstance) {
     log.debug("merging Coorregionperiod instance");
     try {
       Coorregionperiod result = 
         (Coorregionperiod)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coorregionperiod instance) {
     log.debug("attaching dirty Coorregionperiod instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coorregionperiod instance) {
     log.debug("attaching clean Coorregionperiod instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoorregionperiodDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoorregionperiodDAO)ctx.getBean("CoorregionperiodDAO");
   }
 }

