 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaldayplan;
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
 
 public class SignaldayplanDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaldayplanDAO.class);
   public static final String NAME = "name";
   public static final String WRITECODE = "writecode";
   public static final String SOURCETYPE = "sourcetype";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signaldayplan transientInstance)
   {
     log.debug("saving Signaldayplan instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signaldayplan transientInstance) { log.debug("update Trouble instance");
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
         SQLQuery sqlQuery = session.createSQLQuery("{call UpdateSignalDayPlanNo(?)}");
         sqlQuery.setInteger(0, _sigid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public void delete(Signaldayplan persistentInstance) {
     log.debug("deleting Signaldayplan instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public String DeleteSignalDayPlanPeriod(Integer DayPlanID) {
     final Integer _dayplanid = DayPlanID;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call PROC_SignalDayPlan(?)}");
         sqlQuery.setInteger(0, _dayplanid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public Signaldayplan findById(Integer id) {
     log.debug("getting Signaldayplan instance with id: " + id);
     try {return (Signaldayplan)getHibernateTemplate().get("com.smp.sysSet.domain.Signaldayplan", id);}
     catch (RuntimeException re) {log.error("get failed", re);throw re;}
   }
 
   public List findByExample(Signaldayplan instance) {
     log.debug("finding Signaldayplan instance by example");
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
     log.debug("finding Signaldayplan instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayplan as model where  model.isactive = 1 and model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByPropertyEx(String propertyName, Object value) { log.debug("finding Signaldayplan instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayplan as model where  model.isactive = 1 and model.available = 1 and model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     } }
 
   public List findByPropertyAndAvailable(String propertyName, Object value)
   {
     log.debug("finding Signaldayplan instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayplan as model where model.isactive = 1 and model.available = 1 and model." + 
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
 
   public List findByWritecode(Object writecode) {
     return findByProperty("writecode", writecode);
   }
 
   public List findBySourcetype(Object sourcetype) {
     return findByProperty("sourcetype", sourcetype);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signaldayplan instances");
     try {
       String queryString = "from Signaldayplan model where model.isactive= 1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signaldayplan merge(Signaldayplan detachedInstance) {
     log.debug("merging Signaldayplan instance");
     try {
       Signaldayplan result = 
         (Signaldayplan)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaldayplan instance) {
     log.debug("attaching dirty Signaldayplan instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaldayplan instance) {
     log.debug("attaching clean Signaldayplan instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaldayplanDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaldayplanDAO)ctx.getBean("SignaldayplanDAO");
   }
 }

