 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaldayplanitem;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaldayplanitemDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaldayplanitemDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(Signaldayplanitem transientInstance)
   {
     log.debug("saving Signaldayplanitem instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signaldayplanitem transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signaldayplanitem persistentInstance)
   {
     log.debug("deleting Signaldayplanitem instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signaldayplanitem findById(BigDecimal id) {
     log.debug("getting Signaldayplanitem instance with id: " + id);
     try {
       return (Signaldayplanitem)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signaldayplanitem", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signaldayplanitem instance) {
     log.debug("finding Signaldayplanitem instance by example");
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
     log.debug("finding Signaldayplanitem instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayplanitem as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all Signaldayplanitem instances");
     try {
       String queryString = "from Signaldayplanitem";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signaldayplanitem merge(Signaldayplanitem detachedInstance) {
     log.debug("merging Signaldayplanitem instance");
     try {
       Signaldayplanitem result = 
         (Signaldayplanitem)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaldayplanitem instance) {
     log.debug("attaching dirty Signaldayplanitem instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaldayplanitem instance) {
     log.debug("attaching clean Signaldayplanitem instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaldayplanitemDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaldayplanitemDAO)ctx.getBean("SignaldayplanitemDAO");
   }
 }

