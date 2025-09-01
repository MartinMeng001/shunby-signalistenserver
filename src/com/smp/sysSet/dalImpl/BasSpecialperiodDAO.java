 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasSpecialperiod;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasSpecialperiodDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasSpecialperiodDAO.class);
   public static final String SPECIALPERIODTITLE = "specialperiodtitle";
 
   protected void initDao()
   {
   }
 
   public void save(BasSpecialperiod transientInstance)
   {
     log.debug("saving BasSpecialperiod instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasSpecialperiod transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasSpecialperiod persistentInstance)
   {
     log.debug("deleting BasSpecialperiod instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasSpecialperiod findById(Integer id) {
     log.debug("getting BasSpecialperiod instance with id: " + id);
     try {
       return (BasSpecialperiod)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasSpecialperiod", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasSpecialperiod instance) {
     log.debug("finding BasSpecialperiod instance by example");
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
     log.debug("finding BasSpecialperiod instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasSpecialperiod as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findBySpecialperiodtitle(Object specialperiodtitle) {
     return findByProperty("specialperiodtitle", specialperiodtitle);
   }
 
   public List findAll() {
     log.debug("finding all BasSpecialperiod instances");
     try {
       String queryString = "from BasSpecialperiod as model where model.isactive = 1 order by model.specialperiodtitle desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasSpecialperiod merge(BasSpecialperiod detachedInstance) {
     log.debug("merging BasSpecialperiod instance");
     try {
       BasSpecialperiod result = 
         (BasSpecialperiod)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasSpecialperiod instance) {
     log.debug("attaching dirty BasSpecialperiod instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasSpecialperiod instance) {
     log.debug("attaching clean BasSpecialperiod instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasSpecialperiodDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasSpecialperiodDAO)ctx.getBean("BasSpecialperiodDAO");
   }
 }

