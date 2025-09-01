 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalperiodschedule;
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
 
 public class SignalperiodscheduleDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalperiodscheduleDAO.class);
   public static final String NAME = "name";
   public static final String WRITETCODE = "writetcode";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signalperiodschedule transientInstance)
   {
     log.debug("saving Signalperiodschedule instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalperiodschedule transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public String updateSchemeNo(Integer Sigid)
   {
     final Integer _sigid = Sigid;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call UpdateSignalPeriodScheduleNo(?)}");
         sqlQuery.setInteger(0, _sigid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public void delete(Signalperiodschedule persistentInstance)
   {
     log.debug("deleting Signalperiodschedule instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalperiodschedule findById(Long id) {
     log.debug("getting Signalperiodschedule instance with id: " + id);
     try {
       return (Signalperiodschedule)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signalperiodschedule", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalperiodschedule instance) {
     log.debug("finding Signalperiodschedule instance by example");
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
     log.debug("finding Signalperiodschedule instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalperiodschedule as model where model." + 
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
 
   public List findByWritetcode(Object writetcode) {
     return findByProperty("writetcode", writetcode);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signalperiodschedule instances");
     try {
       String queryString = "from Signalperiodschedule";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalperiodschedule merge(Signalperiodschedule detachedInstance) {
     log.debug("merging Signalperiodschedule instance");
     try {
       Signalperiodschedule result = 
         (Signalperiodschedule)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalperiodschedule instance) {
     log.debug("attaching dirty Signalperiodschedule instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalperiodschedule instance) {
     log.debug("attaching clean Signalperiodschedule instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalperiodscheduleDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalperiodscheduleDAO)ctx.getBean("SignalperiodscheduleDAO");
   }
 }

