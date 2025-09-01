 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalphase;
 import java.sql.SQLException;
 import java.util.List;
 import org.hibernate.HibernateException;
 import org.hibernate.LockMode;
 import org.hibernate.SQLQuery;
 import org.hibernate.Session;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateCallback;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalphaseDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalphaseDAO.class);
   public static final String PHASENAME = "phasename";
   public static final String PHASENO = "phaseno";
   public static final String NLIGHT = "nlight";
   public static final String ELIGHT = "elight";
   public static final String SLIGHT = "slight";
   public static final String WLIGHT = "wlight";
   public static final String NLIGHT2 = "nlight2";
   public static final String ELIGHT2 = "elight2";
   public static final String SLIGHT2 = "slight2";
   public static final String WLIGHT2 = "wlight2";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signalphase transientInstance)
   {
     log.debug("saving Signalphase instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalphase transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     }
   }
 
   public String updatePhaseCode(Integer Sigid)
   {
     final Integer _sigid = Sigid;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call UpdateSignalPhaseCode(?)}");
         sqlQuery.setInteger(0, _sigid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public void delete(Signalphase persistentInstance) {
     log.debug("deleting Signalphase instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalphase findById(Long id) {
     log.debug("getting Signalphase instance with id: " + id);
     try {
       return (Signalphase)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signalphase", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalphase instance) {
     log.debug("finding Signalphase instance by example");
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
     log.debug("finding Signalphase instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Signalphase as model where model." + 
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
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signalphase instances");
     try {
       String queryString = "from Signalphase";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalphase merge(Signalphase detachedInstance) {
     log.debug("merging Signalphase instance");
     try {
       Signalphase result = (Signalphase)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalphase instance) {
     log.debug("attaching dirty Signalphase instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalphase instance) {
     log.debug("attaching clean Signalphase instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalphaseDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalphaseDAO)ctx.getBean("SignalphaseDAO");
   }
 }

