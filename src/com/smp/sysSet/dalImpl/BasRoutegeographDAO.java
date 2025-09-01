 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasRoutegeograph;
 import com.smp.sysSet.domain.BasRoutegeographId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasRoutegeographDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasRoutegeographDAO.class);
   public static final String LONGTITUDE = "longtitude";
   public static final String LATITUDE = "latitude";
 
   protected void initDao()
   {
   }
 
   public void save(BasRoutegeograph transientInstance)
   {
     log.debug("saving BasRoutegeograph instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasRoutegeograph transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasRoutegeograph persistentInstance)
   {
     log.debug("deleting BasRoutegeograph instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasRoutegeograph findById(BasRoutegeographId id) {
     log.debug("getting BasRoutegeograph instance with id: " + id);
     try {
       return (BasRoutegeograph)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasRoutegeograph", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasRoutegeograph instance) {
     log.debug("finding BasRoutegeograph instance by example");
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
     log.debug("finding BasRoutegeograph instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasRoutegeograph as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByLongtitude(Object longtitude) {
     return findByProperty("longtitude", longtitude);
   }
 
   public List findByLatitude(Object latitude) {
     return findByProperty("latitude", latitude);
   }
 
   public List findAll() {
     log.debug("finding all BasRoutegeograph instances");
     try {
       String queryString = "from BasRoutegeograph";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasRoutegeograph merge(BasRoutegeograph detachedInstance) {
     log.debug("merging BasRoutegeograph instance");
     try {
       BasRoutegeograph result = 
         (BasRoutegeograph)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasRoutegeograph instance) {
     log.debug("attaching dirty BasRoutegeograph instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasRoutegeograph instance) {
     log.debug("attaching clean BasRoutegeograph instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasRoutegeographDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasRoutegeographDAO)ctx.getBean("BasRoutegeographDAO");
   }
 }

