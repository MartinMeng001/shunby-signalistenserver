 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasRoutemap;
 import com.smp.sysSet.domain.BasRoutemapId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasRoutemapDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasRoutemapDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(BasRoutemap transientInstance)
   {
     log.debug("saving BasRoutemap instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasRoutemap transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasRoutemap persistentInstance)
   {
     log.debug("deleting BasRoutemap instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasRoutemap findById(BasRoutemapId id) {
     log.debug("getting BasRoutemap instance with id: " + id);
     try {
       return (BasRoutemap)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasRoutemap", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasRoutemap instance) {
     log.debug("finding BasRoutemap instance by example");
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
     log.debug("finding BasRoutemap instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasRoutemap as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all BasRoutemap instances");
     try {
       String queryString = "from BasRoutemap";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasRoutemap merge(BasRoutemap detachedInstance) {
     log.debug("merging BasRoutemap instance");
     try {
       BasRoutemap result = (BasRoutemap)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasRoutemap instance) {
     log.debug("attaching dirty BasRoutemap instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasRoutemap instance) {
     log.debug("attaching clean BasRoutemap instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasRoutemapDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasRoutemapDAO)ctx.getBean("BasRoutemapDAO");
   }
 }

