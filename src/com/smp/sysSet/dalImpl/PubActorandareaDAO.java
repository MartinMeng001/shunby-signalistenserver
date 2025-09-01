 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.PubActorandarea;
 import com.smp.sysSet.domain.PubActorandareaId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class PubActorandareaDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(PubActorandareaDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(PubActorandarea transientInstance)
   {
     log.debug("saving PubActorandarea instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(PubActorandarea transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(PubActorandarea persistentInstance)
   {
     log.debug("deleting PubActorandarea instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public PubActorandarea findById(PubActorandareaId id) {
     log.debug("getting PubActorandarea instance with id: " + id);
     try {
       return (PubActorandarea)getHibernateTemplate()
         .get("com.smp.sysSet.domain.PubActorandarea", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(PubActorandarea instance) {
     log.debug("finding PubActorandarea instance by example");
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
     log.debug("finding PubActorandarea instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from PubActorandarea as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all PubActorandarea instances");
     try {
       String queryString = "from PubActorandarea";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public PubActorandarea merge(PubActorandarea detachedInstance) {
     log.debug("merging PubActorandarea instance");
     try {
       PubActorandarea result = 
         (PubActorandarea)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(PubActorandarea instance) {
     log.debug("attaching dirty PubActorandarea instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(PubActorandarea instance) {
     log.debug("attaching clean PubActorandarea instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static PubActorandareaDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (PubActorandareaDAO)ctx.getBean("PubActorandareaDAO");
   }
 }

