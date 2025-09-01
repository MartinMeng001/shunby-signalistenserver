 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coorregionperiodcontrol;
 import com.smp.sysSet.domain.CoorregionperiodcontrolId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoorregionperiodcontrolDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoorregionperiodcontrolDAO.class);
   public static final String SCHEMENO = "schemeno";
 
   protected void initDao()
   {
   }
 
   public void save(Coorregionperiodcontrol transientInstance)
   {
     log.debug("saving Coorregionperiodcontrol instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coorregionperiodcontrol transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coorregionperiodcontrol persistentInstance)
   {
     log.debug("deleting Coorregionperiodcontrol instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coorregionperiodcontrol findById(CoorregionperiodcontrolId id)
   {
     log.debug("getting Coorregionperiodcontrol instance with id: " + id);
     try {
       return (Coorregionperiodcontrol)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coorregionperiodcontrol", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coorregionperiodcontrol instance) {
     log.debug("finding Coorregionperiodcontrol instance by example");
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
     log.debug("finding Coorregionperiodcontrol instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coorregionperiodcontrol as model where model." + 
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
     log.debug("finding all Coorregionperiodcontrol instances");
     try {
       String queryString = "from Coorregionperiodcontrol";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coorregionperiodcontrol merge(Coorregionperiodcontrol detachedInstance)
   {
     log.debug("merging Coorregionperiodcontrol instance");
     try {
       Coorregionperiodcontrol result = 
         (Coorregionperiodcontrol)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coorregionperiodcontrol instance) {
     log.debug("attaching dirty Coorregionperiodcontrol instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coorregionperiodcontrol instance) {
     log.debug("attaching clean Coorregionperiodcontrol instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoorregionperiodcontrolDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoorregionperiodcontrolDAO)ctx
       .getBean("CoorregionperiodcontrolDAO");
   }
 }

