 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalexoutput;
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
 
 public class SignalexoutputDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalexoutputDAO.class);
   public static final String CODE = "code";
   public static final String ISVMS = "isvms";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signalexoutput transientInstance)
   {
     log.debug("saving Signalexoutput instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalexoutput transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalexoutput persistentInstance)
   {
     log.debug("deleting Signalexoutput instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public String DeleteSignalExoutputTime(Integer ITemID) {
     final Integer _itemid = ITemID;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call PROC_SignalExOutput(?)}");
         sqlQuery.setInteger(0, _itemid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public Signalexoutput findById(Integer id) {
     log.debug("getting Signalexoutput instance with id: " + id);
     try {
       return (Signalexoutput)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signalexoutput", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalexoutput instance) {
     log.debug("finding Signalexoutput instance by example");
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
     log.debug("finding Signalexoutput instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalexoutput as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByIsvms(Object isvms) {
     return findByProperty("isvms", isvms);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signalexoutput instances");
     try {
       String queryString = "from Signalexoutput";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalexoutput merge(Signalexoutput detachedInstance) {
     log.debug("merging Signalexoutput instance");
     try {
       Signalexoutput result = 
         (Signalexoutput)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalexoutput instance) {
     log.debug("attaching dirty Signalexoutput instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalexoutput instance) {
     log.debug("attaching clean Signalexoutput instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalexoutputDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalexoutputDAO)ctx.getBean("SignalexoutputDAO");
   }
 }

