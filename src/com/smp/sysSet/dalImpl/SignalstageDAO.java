 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalstage;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalstageDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalstageDAO.class);
   public static final String PHASENAME = "phasename";
   public static final String PHASENO = "phaseno";
   public static final String NLIGHT = "nlight";
   public static final String ELIGHT = "elight";
   public static final String SLIGHT = "slight";
   public static final String WLIGHT = "wlight";
 
   protected void initDao()
   {
   }
 
   public void save(Signalstage transientInstance)
   {
     log.debug("saving Signalstage instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalstage transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalstage persistentInstance)
   {
     log.debug("deleting Signalstage instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalstage findById(Integer id) {
     log.debug("getting Signalstage instance with id: " + id);
     try {
       return (Signalstage)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signalstage", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalstage instance) {
     log.debug("finding Signalstage instance by example");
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
     log.debug("finding Signalstage instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Signalstage as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByPhasename(Object phasename) {
     return findByProperty("phasename", phasename);
   }
 
   public List findByPhaseno(Object phaseno) {
     return findByProperty("phaseno", phaseno);
   }
 
   public List findByNlight(Object nlight) {
     return findByProperty("nlight", nlight);
   }
 
   public List findByElight(Object elight) {
     return findByProperty("elight", elight);
   }
 
   public List findBySlight(Object slight) {
     return findByProperty("slight", slight);
   }
 
   public List findByWlight(Object wlight) {
     return findByProperty("wlight", wlight);
   }
 
   public List findAll() {
     log.debug("finding all Signalstage instances");
     try {
       String queryString = "from Signalstage";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalstage merge(Signalstage detachedInstance) {
     log.debug("merging Signalstage instance");
     try {
       Signalstage result = (Signalstage)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalstage instance) {
     log.debug("attaching dirty Signalstage instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalstage instance) {
     log.debug("attaching clean Signalstage instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalstageDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalstageDAO)ctx.getBean("SignalstageDAO");
   }
 }

