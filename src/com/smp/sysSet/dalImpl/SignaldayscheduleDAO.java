 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.domain.Signaldayschedule;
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
 
 public class SignaldayscheduleDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaldayscheduleDAO.class);
   public static final String NAME = "name";
   public static final String TYPE = "type";
   public static final String WRITETCODE = "writetcode";
   public static final String SOURCETYPE = "sourcetype";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signaldayschedule transientInstance)
   {
     log.debug("saving Signaldayschedule instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signaldayschedule transientInstance) { log.debug("update Trouble instance");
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
         SQLQuery sqlQuery = session.createSQLQuery("{call UpdateSignalDayScheduleNo(?)}");
         sqlQuery.setInteger(0, _sigid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public void delete(Signaldayschedule persistentInstance) {
     log.debug("deleting Signaldayschedule instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signaldayschedule findById(Long id) {
     log.debug("getting Signaldayschedule instance with id: " + id);
     try {
       return (Signaldayschedule)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signaldayschedule", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signaldayschedule instance) {
     log.debug("finding Signaldayschedule instance by example");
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
     log.debug("finding Signaldayschedule instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayschedule as model where  model.isactive = 1 and model.available = 1 and model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, (Signal)value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByName(Object name) {
     return findByProperty("name", name);
   }
 
   public List findByType(Object type) {
     return findByProperty("type", type);
   }
 
   public List findByWritetcode(Object writetcode) {
     return findByProperty("writetcode", writetcode);
   }
 
   public List findBySourcetype(Object sourcetype) {
     return findByProperty("sourcetype", sourcetype);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signaldayschedule instances ");
     try {
       String queryString = "from Signaldayschedule model where model.isactive= 1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signaldayschedule merge(Signaldayschedule detachedInstance) {
     log.debug("merging Signaldayschedule instance");
     try {
       Signaldayschedule result = 
         (Signaldayschedule)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaldayschedule instance) {
     log.debug("attaching dirty Signaldayschedule instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaldayschedule instance) {
     log.debug("attaching clean Signaldayschedule instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaldayscheduleDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaldayscheduleDAO)ctx.getBean("SignaldayscheduleDAO");
   }
 }

