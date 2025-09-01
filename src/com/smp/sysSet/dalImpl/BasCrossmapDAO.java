 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasCrossmap;
 import com.smp.sysSet.domain.BasCrossmapId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasCrossmapDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasCrossmapDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(BasCrossmap transientInstance)
   {
     log.debug("saving BasCrossmap instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasCrossmap transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasCrossmap persistentInstance)
   {
     log.debug("deleting BasCrossmap instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasCrossmap findById(BasCrossmapId id) {
     log.debug("getting BasCrossmap instance with id: " + id);
     try {
       return (BasCrossmap)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasCrossmap", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasCrossmap instance) {
     log.debug("finding BasCrossmap instance by example");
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
     log.debug("finding BasCrossmap instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasCrossmap as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all BasCrossmap instances");
     try {
       String queryString = "from BasCrossmap";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasCrossmap merge(BasCrossmap detachedInstance) {
     log.debug("merging BasCrossmap instance");
     try {
       BasCrossmap result = (BasCrossmap)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasCrossmap instance) {
     log.debug("attaching dirty BasCrossmap instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasCrossmap instance) {
     log.debug("attaching clean BasCrossmap instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasCrossmapDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasCrossmapDAO)ctx.getBean("BasCrossmapDAO");
   }
 }

