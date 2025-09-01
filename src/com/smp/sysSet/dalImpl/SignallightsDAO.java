 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signallights;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignallightsDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignallightsDAO.class);
   public static final String CODE = "code";
   public static final String LIGHTS = "lights";
   public static final String DIRECTION = "direction";
   public static final String HASWRITE = "haswrite";
 
   public static SignallightsDAO getFromApplicationContext(ApplicationContext ctx) {
	   return (SignallightsDAO) ctx.getBean("SignallightsDAO");
   }
   protected void initDao()
   {
   }
 
   public void save(Signallights transientInstance)
   {
     log.debug("saving Signallights instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signallights transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signallights persistentInstance)
   {
     log.debug("deleting Signallights instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signallights findById(Long id) {
     log.debug("getting Signallights instance with id: " + id);
     try {
       return (Signallights)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signallights", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signallights instance) {
     log.debug("finding Signallights instance by example");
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
     log.debug("finding Signallights instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signallights as model where model." + 
         propertyName + "= ? order by model.seq asc";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByLights(Object lights) {
     return findByProperty("lights", lights);
   }
 
   public List findByDirection(Object direction) {
     return findByProperty("direction", direction);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signallights instances");
     try {
       String queryString = "from Signallights";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signallights merge(Signallights detachedInstance) {
     log.debug("merging Signallights instance");
     try {
       Signallights result = (Signallights)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signallights instance) {
     log.debug("attaching dirty Signallights instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signallights instance) {
     log.debug("attaching clean Signallights instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 }

