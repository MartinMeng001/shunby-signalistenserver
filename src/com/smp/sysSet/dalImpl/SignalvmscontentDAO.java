 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalvmscontent;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalvmscontentDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalvmscontentDAO.class);
   public static final String CODE = "code";
   public static final String CONTENT = "content";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signalvmscontent transientInstance)
   {
     log.debug("saving Signalvmscontent instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalvmscontent transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalvmscontent persistentInstance)
   {
     log.debug("deleting Signalvmscontent instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalvmscontent findById(Long id) {
     log.debug("getting Signalvmscontent instance with id: " + id);
     try {
       return (Signalvmscontent)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signalvmscontent", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalvmscontent instance) {
     log.debug("finding Signalvmscontent instance by example");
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
     log.debug("finding Signalvmscontent instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalvmscontent as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByContent(Object content) {
     return findByProperty("content", content);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signalvmscontent instances");
     try {
       String queryString = "from Signalvmscontent";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalvmscontent merge(Signalvmscontent detachedInstance) {
     log.debug("merging Signalvmscontent instance");
     try {
       Signalvmscontent result = 
         (Signalvmscontent)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalvmscontent instance) {
     log.debug("attaching dirty Signalvmscontent instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalvmscontent instance) {
     log.debug("attaching clean Signalvmscontent instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalvmscontentDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalvmscontentDAO)ctx.getBean("SignalvmscontentDAO");
   }
 }

