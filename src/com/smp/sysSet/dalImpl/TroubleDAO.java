 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Trouble;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class TroubleDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(TroubleDAO.class);
   public static final String ISACTIVE = "isactive";
 
   protected void initDao()
   {
   }
 
   public void save(Trouble transientInstance)
   {
     log.debug("saving Trouble instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Trouble transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Trouble persistentInstance) {
     log.debug("deleting Trouble instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Trouble findById(BigDecimal id) {
     log.debug("getting Trouble instance with id: " + id);
     try {
       return (Trouble)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Trouble", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Trouble instance) {
     log.debug("finding Trouble instance by example");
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
     log.debug("finding Trouble instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Trouble as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByIsactive(Object isactive) {
     return findByProperty("isactive", isactive);
   }
 
   public List findAll() {
     log.debug("finding all Trouble instances");
     try {
       String queryString = "from Trouble";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Trouble merge(Trouble detachedInstance) {
     log.debug("merging Trouble instance");
     try {
       Trouble result = (Trouble)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Trouble instance) {
     log.debug("attaching dirty Trouble instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Trouble instance) {
     log.debug("attaching clean Trouble instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static TroubleDAO getFromApplicationContext(ApplicationContext ctx) {
     return (TroubleDAO)ctx.getBean("TroubleDAO");
   }
 }

