 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Specialservicecontrol;
 import com.smp.sysSet.domain.SpecialservicecontrolId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SpecialservicecontrolDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SpecialservicecontrolDAO.class);
   public static final String PREPHASENO = "prephaseno";
 
   protected void initDao()
   {
   }
 
   public void save(Specialservicecontrol transientInstance)
   {
     log.debug("saving Specialservicecontrol instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Specialservicecontrol transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Specialservicecontrol persistentInstance)
   {
     log.debug("deleting Specialservicecontrol instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Specialservicecontrol findById(SpecialservicecontrolId id)
   {
     log.debug("getting Specialservicecontrol instance with id: " + id);
     try {
       return (Specialservicecontrol)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Specialservicecontrol", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Specialservicecontrol instance) {
     log.debug("finding Specialservicecontrol instance by example");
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
     log.debug("finding Specialservicecontrol instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Specialservicecontrol as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByPrephaseno(Object prephaseno) {
     return findByProperty("prephaseno", prephaseno);
   }
 
   public List findAll() {
     log.debug("finding all Specialservicecontrol instances");
     try {
       String queryString = "from Specialservicecontrol";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Specialservicecontrol merge(Specialservicecontrol detachedInstance) {
     log.debug("merging Specialservicecontrol instance");
     try {
       Specialservicecontrol result = 
         (Specialservicecontrol)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Specialservicecontrol instance) {
     log.debug("attaching dirty Specialservicecontrol instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Specialservicecontrol instance) {
     log.debug("attaching clean Specialservicecontrol instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SpecialservicecontrolDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SpecialservicecontrolDAO)ctx
       .getBean("SpecialservicecontrolDAO");
   }
 }

