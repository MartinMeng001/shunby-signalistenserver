 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.SignalschemeTrain;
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
 
 public class SignalschemeTrainDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalschemeTrainDAO.class);
   public static final String NAME = "name";
   public static final String WRITECODE = "writecode";
   public static final String CONTROLMODE = "controlmode";
   public static final String ISACTIVE = "isactive";
   public static final String SOURCETYPE = "sourcetype";
   public static final String HASWRITE = "haswrite";
   public static final String PERSONPASSMODE = "personpassmode";
   public static final String AVAILABLE = "available";
   public static final String SCHEMENO = "schemeno";
   public static final String MODESCHEMENO = "modeschemeno";
 
   protected void initDao()
   {
   }
 
   public void save(SignalschemeTrain transientInstance)
   {
     log.debug("saving SignalschemeTrain instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(SignalschemeTrain transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(SignalschemeTrain persistentInstance)
   {
     log.debug("deleting SignalschemeTrain instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public SignalschemeTrain findById(Integer id) {
     log.debug("getting SignalschemeTrain instance with id: " + id);
     try {
       return (SignalschemeTrain)getHibernateTemplate()
         .get("com.smp.sysSet.domain.SignalschemeTrain", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public String DeleteSignalStageTable(Integer SchemeID) { final Integer _schemeid = SchemeID;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call PROC_SignalSchemeTrain(?)}");
         sqlQuery.setInteger(0, _schemeid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success"; }
 
   public List findByExample(SignalschemeTrain instance) {
     log.debug("finding SignalschemeTrain instance by example");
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
     log.debug("finding SignalschemeTrain instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from SignalschemeTrain as model where model." + 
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
 
   public List findByControlmode(Object controlmode) {
     return findByProperty("controlmode", controlmode);
   }
 
   public List findByIsactive(Object isactive) {
     return findByProperty("isactive", isactive);
   }
 
   public List findBySourcetype(Object sourcetype) {
     return findByProperty("sourcetype", sourcetype);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findByPersonpassmode(Object personpassmode) {
     return findByProperty("personpassmode", personpassmode);
   }
 
   public List findByAvailable(Object available) {
     return findByProperty("available", available);
   }
 
   public List findBySchemeno(Object schemeno) {
     return findByProperty("schemeno", schemeno);
   }
 
   public List findByModeschemeno(Object modeschemeno) {
     return findByProperty("modeschemeno", modeschemeno);
   }
 
   public List findAll() {
     log.debug("finding all SignalschemeTrain instances");
     try {
       String queryString = "from SignalschemeTrain";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public SignalschemeTrain merge(SignalschemeTrain detachedInstance) {
     log.debug("merging SignalschemeTrain instance");
     try {
       SignalschemeTrain result = 
         (SignalschemeTrain)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(SignalschemeTrain instance) {
     log.debug("attaching dirty SignalschemeTrain instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(SignalschemeTrain instance) {
     log.debug("attaching clean SignalschemeTrain instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public List findByPropertyEx(String propertyName, Object value) { log.debug("finding SignalschemeTrain instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from SignalschemeTrain as model where  model.isactive=1 and model.available = 1 and model." + 
         propertyName + "= ? order by model.writecode asc";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     } }
 
   public static SignalschemeTrainDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalschemeTrainDAO)ctx.getBean("SignalschemeTrainDAO");
   }
 }

