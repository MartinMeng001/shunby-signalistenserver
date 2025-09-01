 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaldayplanperiod;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaldayplanperiodDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaldayplanperiodDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(Signaldayplanperiod transientInstance)
   {
     log.debug("saving Signaldayplanperiod instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signaldayplanperiod transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signaldayplanperiod persistentInstance)
   {
     log.debug("deleting Signaldayplanperiod instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signaldayplanperiod findById(BigDecimal id) {
     log.debug("getting Signaldayplanperiod instance with id: " + id);
     try {
       return (Signaldayplanperiod)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signaldayplanperiod", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signaldayplanperiod instance) {
     log.debug("finding Signaldayplanperiod instance by example");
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
     log.debug("finding Signaldayplanperiod instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayplanperiod as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all Signaldayplanperiod instances");
     try {
       String queryString = "from Signaldayplanperiod";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signaldayplanperiod merge(Signaldayplanperiod detachedInstance) {
     log.debug("merging Signaldayplanperiod instance");
     try {
       Signaldayplanperiod result = 
         (Signaldayplanperiod)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaldayplanperiod instance) {
     log.debug("attaching dirty Signaldayplanperiod instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaldayplanperiod instance) {
     log.debug("attaching clean Signaldayplanperiod instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaldayplanperiodDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaldayplanperiodDAO)ctx.getBean("SignaldayplanperiodDAO");
   }
 }

