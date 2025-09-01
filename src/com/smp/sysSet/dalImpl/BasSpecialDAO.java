 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasSpecial;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasSpecialDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasSpecialDAO.class);
   public static final String NAME = "name";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(BasSpecial transientInstance)
   {
     log.debug("saving BasSpecial instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasSpecial transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasSpecial persistentInstance)
   {
     log.debug("deleting BasSpecial instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasSpecial findById(Integer id) {
     log.debug("getting BasSpecial instance with id: " + id);
     try {
       return (BasSpecial)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasSpecial", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasSpecial instance) {
     log.debug("finding BasSpecial instance by example");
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
     log.debug("finding BasSpecial instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasSpecial as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByName(Object name) {
     return findByProperty("name", name);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all BasSpecial instances");
     try {
       String queryString = "from BasSpecial";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasSpecial merge(BasSpecial detachedInstance) {
     log.debug("merging BasSpecial instance");
     try {
       BasSpecial result = (BasSpecial)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasSpecial instance) {
     log.debug("attaching dirty BasSpecial instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasSpecial instance) {
     log.debug("attaching clean BasSpecial instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasSpecialDAO getFromApplicationContext(ApplicationContext ctx) {
     return (BasSpecialDAO)ctx.getBean("BasSpecialDAO");
   }
 }

