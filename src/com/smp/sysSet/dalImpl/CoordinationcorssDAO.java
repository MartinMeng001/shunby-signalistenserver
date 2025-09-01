 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationcorss;
 import com.smp.sysSet.domain.CoordinationcorssId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoordinationcorssDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationcorssDAO.class);
   public static final String INDIRECTION = "indirection";
   public static final String OUTDIRECTION = "outdirection";
 
   protected void initDao()
   {
   }
 
   public void save(Coordinationcorss transientInstance)
   {
     log.debug("saving Coordinationcorss instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationcorss transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationcorss persistentInstance)
   {
     log.debug("deleting Coordinationcorss instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coordinationcorss findById(CoordinationcorssId id) {
     log.debug("getting Coordinationcorss instance with id: " + id);
     try {
       return (Coordinationcorss)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationcorss", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationcorss instance) {
     log.debug("finding Coordinationcorss instance by example");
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
     log.debug("finding Coordinationcorss instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationcorss as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByIndirection(Object indirection) {
     return findByProperty("indirection", indirection);
   }
 
   public List findByOutdirection(Object outdirection) {
     return findByProperty("outdirection", outdirection);
   }
 
   public List findAll() {
     log.debug("finding all Coordinationcorss instances");
     try {
       String queryString = "from Coordinationcorss";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationcorss merge(Coordinationcorss detachedInstance) {
     log.debug("merging Coordinationcorss instance");
     try {
       Coordinationcorss result = 
         (Coordinationcorss)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationcorss instance) {
     log.debug("attaching dirty Coordinationcorss instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationcorss instance) {
     log.debug("attaching clean Coordinationcorss instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationcorssDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationcorssDAO)ctx.getBean("CoordinationcorssDAO");
   }
 }

