 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasSpecialitemcontrol;
 import com.smp.sysSet.domain.BasSpecialitemcontrolId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasSpecialitemcontrolDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasSpecialitemcontrolDAO.class);
   public static final String SCHEMENO = "schemeno";
 
   protected void initDao()
   {
   }
 
   public void save(BasSpecialitemcontrol transientInstance)
   {
     log.debug("saving BasSpecialitemcontrol instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasSpecialitemcontrol transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasSpecialitemcontrol persistentInstance)
   {
     log.debug("deleting BasSpecialitemcontrol instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasSpecialitemcontrol findById(BasSpecialitemcontrolId id) {
     log.debug("getting BasSpecialitemcontrol instance with id: " + id);
     try {
       return (BasSpecialitemcontrol)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasSpecialitemcontrol", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasSpecialitemcontrol instance) {
     log.debug("finding BasSpecialitemcontrol instance by example");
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
     log.debug("finding BasSpecialitemcontrol instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasSpecialitemcontrol as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findBySchemeno(Object schemeno) {
     return findByProperty("schemeno", schemeno);
   }
 
   public List findAll() {
     log.debug("finding all BasSpecialitemcontrol instances");
     try {
       String queryString = "from BasSpecialitemcontrol";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasSpecialitemcontrol merge(BasSpecialitemcontrol detachedInstance) {
     log.debug("merging BasSpecialitemcontrol instance");
     try {
       BasSpecialitemcontrol result = 
         (BasSpecialitemcontrol)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasSpecialitemcontrol instance) {
     log.debug("attaching dirty BasSpecialitemcontrol instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasSpecialitemcontrol instance) {
     log.debug("attaching clean BasSpecialitemcontrol instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasSpecialitemcontrolDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasSpecialitemcontrolDAO)ctx
       .getBean("BasSpecialitemcontrolDAO");
   }
 }

