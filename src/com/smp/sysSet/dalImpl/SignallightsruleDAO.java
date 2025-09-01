 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signallightsrule;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignallightsruleDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignallightsruleDAO.class);
   public static final String LIGHTS = "lights";
   public static final String DIRECTION = "direction";
   public static final String VALIDLIGHTS = "validlights";
   public static final String VALIDDIRECTION = "validdirection";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signallightsrule transientInstance)
   {
     log.debug("saving Signallightsrule instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signallightsrule transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signallightsrule persistentInstance)
   {
     log.debug("deleting Signallightsrule instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signallightsrule findById(Long id)
   {
     log.debug("getting Signallightsrule instance with id: " + id);
     try {
       return (Signallightsrule)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signallightsrule", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signallightsrule instance) {
     log.debug("finding Signallightsrule instance by example");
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
     log.debug("finding Signallightsrule instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signallightsrule as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByLights(Object lights) {
     return findByProperty("lights", lights);
   }
 
   public List findByDirection(Object direction) {
     return findByProperty("direction", direction);
   }
 
   public List findByValidlights(Object validlights) {
     return findByProperty("validlights", validlights);
   }
 
   public List findByValiddirection(Object validdirection) {
     return findByProperty("validdirection", validdirection);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signallightsrule instances");
     try {
       String queryString = "from Signallightsrule";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signallightsrule merge(Signallightsrule detachedInstance) {
     log.debug("merging Signallightsrule instance");
     try {
       Signallightsrule result = 
         (Signallightsrule)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signallightsrule instance) {
     log.debug("attaching dirty Signallightsrule instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signallightsrule instance) {
     log.debug("attaching clean Signallightsrule instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignallightsruleDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignallightsruleDAO)ctx.getBean("SignallightsruleDAO");
   }
 }

