 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Eventtype;
 import com.smp.sysSet.domain.Handcontrol;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class HandcontrolDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(HandcontrolDAO.class);
   public static final String CONTROL = "control";
   public static final String PREPHASENO = "prephaseno";
   public static final String SCHEMENO = "schemeno";
 
   protected void initDao()
   {
   }
 
   public void save(Handcontrol transientInstance)
   {
     log.debug("saving Handcontrol instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Eventtype transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Handcontrol persistentInstance)
   {
     log.debug("deleting Handcontrol instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Handcontrol findById(Integer id) {
     log.debug("getting Handcontrol instance with id: " + id);
     try {
       return (Handcontrol)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Handcontrol", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Handcontrol instance) {
     log.debug("finding Handcontrol instance by example");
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
     log.debug("finding Handcontrol instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Handcontrol as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByControl(Object control) {
     return findByProperty("control", control);
   }
 
   public List findByPrephaseno(Object prephaseno) {
     return findByProperty("prephaseno", prephaseno);
   }
 
   public List findBySchemeno(Object schemeno) {
     return findByProperty("schemeno", schemeno);
   }
 
   public List findAll() {
     log.debug("finding all Handcontrol instances");
     try {
       String queryString = "from Handcontrol";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Handcontrol merge(Handcontrol detachedInstance) {
     log.debug("merging Handcontrol instance");
     try {
       Handcontrol result = (Handcontrol)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Handcontrol instance) {
     log.debug("attaching dirty Handcontrol instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Handcontrol instance) {
     log.debug("attaching clean Handcontrol instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static HandcontrolDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (HandcontrolDAO)ctx.getBean("HandcontrolDAO");
   }
 }

