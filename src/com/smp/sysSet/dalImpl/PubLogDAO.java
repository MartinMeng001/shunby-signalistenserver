 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.PubLog;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class PubLogDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(PubLogDAO.class);
   public static final String EVENTTYPE = "eventtype";
   public static final String USERIP = "userip";
   public static final String EVENTDETAIL = "eventdetail";
   public static final String EVENTSOURCE = "eventsource";
 
   protected void initDao()
   {
   }
 
   public void save(PubLog transientInstance)
   {
     log.debug("saving PubLog instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(PubLog transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(PubLog persistentInstance)
   {
     log.debug("deleting PubLog instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public PubLog findById(Integer id) {
     log.debug("getting PubLog instance with id: " + id);
     try {
       return (PubLog)getHibernateTemplate().get(
         "com.smp.sysSet.domain.PubLog", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(PubLog instance) {
     log.debug("finding PubLog instance by example");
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
     log.debug("finding PubLog instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from PubLog as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByEventtype(Object eventtype) {
     return findByProperty("eventtype", eventtype);
   }
 
   public List findByUserip(Object userip) {
     return findByProperty("userip", userip);
   }
 
   public List findByEventdetail(Object eventdetail) {
     return findByProperty("eventdetail", eventdetail);
   }
 
   public List findByEventsource(Object eventsource) {
     return findByProperty("eventsource", eventsource);
   }
 
   public List findAll() {
     log.debug("finding all PubLog instances");
     try {
       String queryString = "from PubLog";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public PubLog merge(PubLog detachedInstance) {
     log.debug("merging PubLog instance");
     try {
       PubLog result = (PubLog)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(PubLog instance) {
     log.debug("attaching dirty PubLog instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(PubLog instance) {
     log.debug("attaching clean PubLog instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static PubLogDAO getFromApplicationContext(ApplicationContext ctx) {
     return (PubLogDAO)ctx.getBean("PubLogDAO");
   }
 }

