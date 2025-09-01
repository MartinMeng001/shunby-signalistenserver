 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasSpecialitem;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasSpecialitemDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasSpecialitemDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(BasSpecialitem transientInstance)
   {
     log.debug("saving BasSpecialitem instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasSpecialitem transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasSpecialitem persistentInstance)
   {
     log.debug("deleting BasSpecialitem instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasSpecialitem findById(Integer id) {
     log.debug("getting BasSpecialitem instance with id: " + id);
     try {
       return (BasSpecialitem)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasSpecialitem", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasSpecialitem instance) {
     log.debug("finding BasSpecialitem instance by example");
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
     log.debug("finding BasSpecialitem instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasSpecialitem as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all BasSpecialitem instances");
     try {
       String queryString = "from BasSpecialitem";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasSpecialitem merge(BasSpecialitem detachedInstance) {
     log.debug("merging BasSpecialitem instance");
     try {
       BasSpecialitem result = 
         (BasSpecialitem)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasSpecialitem instance) {
     log.debug("attaching dirty BasSpecialitem instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasSpecialitem instance) {
     log.debug("attaching clean BasSpecialitem instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasSpecialitemDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasSpecialitemDAO)ctx.getBean("BasSpecialitemDAO");
   }
 }

