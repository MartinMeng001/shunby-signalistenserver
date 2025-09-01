 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationarea;
 import com.smp.sysSet.domain.CoordinationareaId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoordinationareaDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationareaDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(Coordinationarea transientInstance)
   {
     log.debug("saving Coordinationarea instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationarea transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationarea persistentInstance)
   {
     log.debug("deleting Coordinationarea instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coordinationarea findById(CoordinationareaId id) {
     log.debug("getting Coordinationarea instance with id: " + id);
     try {
       return (Coordinationarea)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationarea", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationarea instance) {
     log.debug("finding Coordinationarea instance by example");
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
     log.debug("finding Coordinationarea instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationarea as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all Coordinationarea instances");
     try {
       String queryString = "from Coordinationarea";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationarea merge(Coordinationarea detachedInstance) {
     log.debug("merging Coordinationarea instance");
     try {
       Coordinationarea result = 
         (Coordinationarea)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationarea instance) {
     log.debug("attaching dirty Coordinationarea instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationarea instance) {
     log.debug("attaching clean Coordinationarea instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationareaDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationareaDAO)ctx.getBean("CoordinationareaDAO");
   }
 }

