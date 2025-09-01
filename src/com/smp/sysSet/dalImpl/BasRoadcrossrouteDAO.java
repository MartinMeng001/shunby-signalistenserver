 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasRoadcrossroute;
 import com.smp.sysSet.domain.BasRoadcrossrouteId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasRoadcrossrouteDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasRoadcrossrouteDAO.class);
   public static final String INDIRECTION = "indirection";
   public static final String OUTDIRECTION = "outdirection";
 
   protected void initDao()
   {
   }
 
   public void save(BasRoadcrossroute transientInstance)
   {
     log.debug("saving BasRoadcrossroute instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasRoadcrossroute transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasRoadcrossroute persistentInstance)
   {
     log.debug("deleting BasRoadcrossroute instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasRoadcrossroute findById(BasRoadcrossrouteId id) {
     log.debug("getting BasRoadcrossroute instance with id: " + id);
     try {
       return (BasRoadcrossroute)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasRoadcrossroute", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasRoadcrossroute instance) {
     log.debug("finding BasRoadcrossroute instance by example");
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
     log.debug("finding BasRoadcrossroute instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasRoadcrossroute as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByIndirection(Object indirection) {
     return findByProperty("indirection", indirection);
   }
 
   public List findByOutdirection(Object outdirection) {
     return findByProperty("outdirection", outdirection);
   }
 
   public List findAll() {
     log.debug("finding all BasRoadcrossroute instances");
     try {
       String queryString = "from BasRoadcrossroute";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasRoadcrossroute merge(BasRoadcrossroute detachedInstance) {
     log.debug("merging BasRoadcrossroute instance");
     try {
       BasRoadcrossroute result = 
         (BasRoadcrossroute)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasRoadcrossroute instance) {
     log.debug("attaching dirty BasRoadcrossroute instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasRoadcrossroute instance) {
     log.debug("attaching clean BasRoadcrossroute instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasRoadcrossrouteDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasRoadcrossrouteDAO)ctx.getBean("BasRoadcrossrouteDAO");
   }
 }

