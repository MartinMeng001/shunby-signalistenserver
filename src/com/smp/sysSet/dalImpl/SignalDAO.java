 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalDAO.class);
   public static final String CODE = "code";
   public static final String IP = "ip";
   public static final String MAC = "mac";
   public static final String HIGHTEMPERATURE = "hightemperature";
   public static final String LOWTEMPERATURE = "lowtemperature";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signal transientInstance)
   {
     log.debug("saving Signal instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signal transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signal persistentInstance)
   {
     log.debug("deleting Signal instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signal findById(Integer id) {
     log.debug("getting Signal instance with id: " + id);
     try {
       return (Signal)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signal", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signal instance) {
     log.debug("finding Signal instance by example");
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
     log.debug("finding Signal instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Signal as model where model." + 
         propertyName + "= ?  and model.isown=1 ";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByIp(Object ip) {
     return findByProperty("ip", ip);
   }
 
   public List findByMac(Object mac) {
     return findByProperty("mac", mac);
   }
 
   public List findByHightemperature(Object hightemperature) {
     return findByProperty("hightemperature", hightemperature);
   }
 
   public List findByLowtemperature(Object lowtemperature) {
     return findByProperty("lowtemperature", lowtemperature);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signal instances");
     try {
       String queryString = "from Signal model where model.isactive= 1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signal merge(Signal detachedInstance) {
     log.debug("merging Signal instance");
     try {
       Signal result = (Signal)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signal instance) {
     log.debug("attaching dirty Signal instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signal instance) {
     log.debug("attaching clean Signal instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalDAO getFromApplicationContext(ApplicationContext ctx) {
     return (SignalDAO)ctx.getBean("SignalDAO");
   }
 }

