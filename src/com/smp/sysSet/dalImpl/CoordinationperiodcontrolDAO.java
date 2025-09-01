 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationperiodcontrol;
 import com.smp.sysSet.domain.CoordinationperiodcontrolId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoordinationperiodcontrolDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationperiodcontrolDAO.class);
   public static final String SCHEMENO = "schemeno";
 
   protected void initDao()
   {
   }
 
   public void save(Coordinationperiodcontrol transientInstance)
   {
     log.debug("saving Coordinationperiodcontrol instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationperiodcontrol transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationperiodcontrol persistentInstance)
   {
     log.debug("deleting Coordinationperiodcontrol instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coordinationperiodcontrol findById(CoordinationperiodcontrolId id)
   {
     log.debug("getting Coordinationperiodcontrol instance with id: " + id);
     try {
       return (Coordinationperiodcontrol)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationperiodcontrol", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationperiodcontrol instance) {
     log.debug("finding Coordinationperiodcontrol instance by example");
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
     log.debug("finding Coordinationperiodcontrol instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationperiodcontrol as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findBySchemeno(Object schemeno) {
     return findByProperty("schemeno", schemeno);
   }
 
   public List findAll() {
     log.debug("finding all Coordinationperiodcontrol instances");
     try {
       String queryString = "from Coordinationperiodcontrol";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationperiodcontrol merge(Coordinationperiodcontrol detachedInstance)
   {
     log.debug("merging Coordinationperiodcontrol instance");
     try {
       Coordinationperiodcontrol result = 
         (Coordinationperiodcontrol)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationperiodcontrol instance) {
     log.debug("attaching dirty Coordinationperiodcontrol instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationperiodcontrol instance) {
     log.debug("attaching clean Coordinationperiodcontrol instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationperiodcontrolDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationperiodcontrolDAO)ctx
       .getBean("CoordinationperiodcontrolDAO");
   }
 }

