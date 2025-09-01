 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalstagetable;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalstagetableDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalstagetableDAO.class);
   public static final String PHASENAME = "phasename";
   public static final String PHASENO = "phaseno";
   public static final String GREENTIME = "greentime";
   public static final String GREENFLASHTIME = "greenflashtime";
   public static final String MINGREEN = "mingreen";
   public static final String MAXGREEN = "maxgreen";
   public static final String SENSEINTERVAL = "senseinterval";
   public static final String YELLOWTIME = "yellowtime";
   public static final String ALLREDTIME = "allredtime";
   public static final String PEDDALAY = "peddalay";
   public static final String PEDGREEN = "pedgreen";
   public static final String PEDGREENFLASH = "pedgreenflash";
   public static final String PEDEARLYEND = "pedearlyend";
   public static final String NLIGHT = "nlight";
   public static final String ELIGHT = "elight";
   public static final String SLIGHT = "slight";
   public static final String WLIGHT = "wlight";
   public static final String ISCOOR = "iscoor";
   public static final String COORTIME = "coortime";
 
   protected void initDao()
   {
   }
 
   public void save(Signalstagetable transientInstance)
   {
     log.debug("saving Signalstagetable instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalstagetable transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalstagetable persistentInstance)
   {
     log.debug("deleting Signalstagetable instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalstagetable findById(Integer id)
   {
     log.debug("getting Signalstagetable instance with id: " + id);
     try {
       return (Signalstagetable)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signalstagetable", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalstagetable instance) {
     log.debug("finding Signalstagetable instance by example");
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
     log.debug("finding Signalstagetable instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalstagetable as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByPhasename(Object phasename) {
     return findByProperty("phasename", phasename);
   }
 
   public List findByPhaseno(Object phaseno) {
     return findByProperty("phaseno", phaseno);
   }
 
   public List findByGreentime(Object greentime) {
     return findByProperty("greentime", greentime);
   }
 
   public List findByGreenflashtime(Object greenflashtime) {
     return findByProperty("greenflashtime", greenflashtime);
   }
 
   public List findByMingreen(Object mingreen) {
     return findByProperty("mingreen", mingreen);
   }
 
   public List findByMaxgreen(Object maxgreen) {
     return findByProperty("maxgreen", maxgreen);
   }
 
   public List findBySenseinterval(Object senseinterval) {
     return findByProperty("senseinterval", senseinterval);
   }
 
   public List findByYellowtime(Object yellowtime) {
     return findByProperty("yellowtime", yellowtime);
   }
 
   public List findByAllredtime(Object allredtime) {
     return findByProperty("allredtime", allredtime);
   }
 
   public List findByPeddalay(Object peddalay) {
     return findByProperty("peddalay", peddalay);
   }
 
   public List findByPedgreen(Object pedgreen) {
     return findByProperty("pedgreen", pedgreen);
   }
 
   public List findByPedgreenflash(Object pedgreenflash) {
     return findByProperty("pedgreenflash", pedgreenflash);
   }
 
   public List findByPedearlyend(Object pedearlyend) {
     return findByProperty("pedearlyend", pedearlyend);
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
 
   public List findByIscoor(Object iscoor) {
     return findByProperty("iscoor", iscoor);
   }
 
   public List findAll() {
     log.debug("finding all Signalstagetable instances");
     try {
       String queryString = "from Signalstagetable";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalstagetable merge(Signalstagetable detachedInstance) {
     log.debug("merging Signalstagetable instance");
     try {
       Signalstagetable result = 
         (Signalstagetable)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalstagetable instance) {
     log.debug("attaching dirty Signalstagetable instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalstagetable instance) {
     log.debug("attaching clean Signalstagetable instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalstagetableDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalstagetableDAO)ctx.getBean("SignalstagetableDAO");
   }
 }

