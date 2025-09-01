 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasRegionandcross;
 import com.smp.sysSet.domain.BasRegionandcrossId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasRegionandcrossDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasRegionandcrossDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(BasRegionandcross transientInstance)
   {
     log.debug("saving BasRegionandcross instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasRegionandcross transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasRegionandcross persistentInstance)
   {
     log.debug("deleting BasRegionandcross instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasRegionandcross findById(BasRegionandcrossId id) {
     log.debug("getting BasRegionandcross instance with id: " + id);
     try {
       return (BasRegionandcross)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasRegionandcross", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasRegionandcross instance) {
     log.debug("finding BasRegionandcross instance by example");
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
     log.debug("finding BasRegionandcross instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasRegionandcross as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all BasRegionandcross instances");
     try {
       String queryString = "from BasRegionandcross";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasRegionandcross merge(BasRegionandcross detachedInstance) {
     log.debug("merging BasRegionandcross instance");
     try {
       BasRegionandcross result = 
         (BasRegionandcross)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasRegionandcross instance) {
     log.debug("attaching dirty BasRegionandcross instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasRegionandcross instance) {
     log.debug("attaching clean BasRegionandcross instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasRegionandcrossDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasRegionandcrossDAO)ctx.getBean("BasRegionandcrossDAO");
   }
 }

