 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalphaselab;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalphaselabDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalphaselabDAO.class);
   public static final String SHAPE = "shape";
   public static final String PHASENAME = "phasename";
   public static final String NLIGHT = "nlight";
   public static final String ELIGHT = "elight";
   public static final String SLIGHT = "slight";
   public static final String WLIGHT = "wlight";
 
   protected void initDao()
   {
   }
 
   public void save(Signalphaselab transientInstance)
   {
     log.debug("saving Signalphaselab instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalphaselab transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalphaselab persistentInstance)
   {
     log.debug("deleting Signalphaselab instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalphaselab findById(Integer id) {
     log.debug("getting Signalphaselab instance with id: " + id);
     try {
       return (Signalphaselab)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signalphaselab", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalphaselab instance) {
     log.debug("finding Signalphaselab instance by example");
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
     log.debug("finding Signalphaselab instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalphaselab as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByShape(Object shape) {
     return findByProperty("shape", shape);
   }
 
   public List findByPhasename(Object phasename) {
     return findByProperty("phasename", phasename);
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
     log.debug("finding all Signalphaselab instances");
     try {
       String queryString = "from Signalphaselab as model order by model.shape asc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findByCondition(String shape, String phaseName) {
     Object[] args = { shape, phaseName + "%" };
     List rtnlist = getHibernateTemplate().find("from Signalphaselab as model where model.shape = ? and model.phasename like ? order by model.shape asc", args);
     if (rtnlist.size() >= 1)
     {
       return rtnlist;
     }
 
     return null;
   }
 
   public Signalphaselab merge(Signalphaselab detachedInstance) {
     log.debug("merging Signalphaselab instance");
     try {
       Signalphaselab result = 
         (Signalphaselab)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalphaselab instance) {
     log.debug("attaching dirty Signalphaselab instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalphaselab instance) {
     log.debug("attaching clean Signalphaselab instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalphaselabDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalphaselabDAO)ctx.getBean("SignalphaselabDAO");
   }
 }

