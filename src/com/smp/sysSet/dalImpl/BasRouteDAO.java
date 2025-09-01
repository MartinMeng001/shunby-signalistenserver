 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.dal.IBasRouteDAO;
 import com.smp.sysSet.domain.BasRoute;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasRouteDAO extends HibernateDaoSupport
   implements IBasRouteDAO
 {
   private static final Logger log = LoggerFactory.getLogger(BasRouteDAO.class);
   public static final String NAME = "name";
   public static final String CODE = "code";
   public static final String INDIRECTION = "indirection";
   public static final String OUTDIRECTION = "outdirection";
   public static final String ISVALID = "isvalid";
 
   protected void initDao()
   {
   }
 
   public void save(BasRoute transientInstance)
   {
     log.debug("saving BasRoute instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void delete(BasRoute persistentInstance)
   {
     log.debug("deleting BasRoute instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public void update(BasRoute transientInstance)
   {
     log.debug("updating BasRoute instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update failed", re);
       throw re;
     }
   }
 
   public BasRoute findById(int id)
   {
     log.debug("getting BasRoute instance with id: " + id);
     try {
       return (BasRoute)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasRoute", Integer.valueOf(id));
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasRoute instance) {
     log.debug("finding BasRoute instance by example");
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
     log.debug("finding BasRoute instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasRoute as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByName(Object name) {
     return findByProperty("name", name);
   }
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByIndirection(Object indirection) {
     return findByProperty("indirection", indirection);
   }
 
   public List findByOutdirection(Object outdirection) {
     return findByProperty("outdirection", outdirection);
   }
 
   public List findByIsvalid(Object isvalid) {
     return findByProperty("isvalid", isvalid);
   }
 
   public List findAll() {
     log.debug("finding all BasRoute instances");
     try {
       String queryString = "from BasRoute where isactive='1' order by name desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasRoute merge(BasRoute detachedInstance) {
     log.debug("merging BasRoute instance");
     try {
       BasRoute result = (BasRoute)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasRoute instance) {
     log.debug("attaching dirty BasRoute instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasRoute instance) {
     log.debug("attaching clean BasRoute instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasRouteDAO getFromApplicationContext(ApplicationContext ctx) {
     return (BasRouteDAO)ctx.getBean("BasRouteDAO");
   }
 }

