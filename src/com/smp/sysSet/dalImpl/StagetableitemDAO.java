 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Stagetableitem;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class StagetableitemDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(StagetableitemDAO.class);
   public static final String NLIGHT = "nlight";
   public static final String ELIGHT = "elight";
   public static final String SLIGHT = "slight";
   public static final String WLIGHT = "wlight";
 
   protected void initDao()
   {
   }
 
   public void save(Stagetableitem transientInstance)
   {
     log.debug("saving Stagetableitem instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Stagetableitem transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Stagetableitem persistentInstance)
   {
     log.debug("deleting Stagetableitem instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Stagetableitem findById(Integer id) {
     log.debug("getting Stagetableitem instance with id: " + id);
     try {
       return (Stagetableitem)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Stagetableitem", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Stagetableitem instance) {
     log.debug("finding Stagetableitem instance by example");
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
     log.debug("finding Stagetableitem instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Stagetableitem as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByNlight(Object nlight) {
     return findByProperty("nlight", nlight);
   }
 
   public List findByElight(Object elight) {
     return findByProperty("elight", elight);
   }
 
   public List findBySlight(Object slight) {
     return findByProperty("slight", slight);
   }
 
   public List findByWlight(Object wlight) {
     return findByProperty("wlight", wlight);
   }
 
   public List findAll() {
     log.debug("finding all Stagetableitem instances");
     try {
       String queryString = "from Stagetableitem";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Stagetableitem merge(Stagetableitem detachedInstance) {
     log.debug("merging Stagetableitem instance");
     try {
       Stagetableitem result = 
         (Stagetableitem)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Stagetableitem instance) {
     log.debug("attaching dirty Stagetableitem instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Stagetableitem instance) {
     log.debug("attaching clean Stagetableitem instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static StagetableitemDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (StagetableitemDAO)ctx.getBean("StagetableitemDAO");
   }
 }

