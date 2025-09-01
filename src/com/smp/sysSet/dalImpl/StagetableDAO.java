 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Stagetable;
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
 
 public class StagetableDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(StagetableDAO.class);
   public static final String NAME = "name";
   public static final String SOURCETYPE = "sourcetype";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Stagetable transientInstance)
   {
     log.debug("saving Stagetable instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void saveorUpdate(Stagetable transientInstance) { log.debug("saving Stagetable instance");
     try {
       getHibernateTemplate().saveOrUpdate(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     } }
 
   public void update(Stagetable transientInstance) {
     log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     }
   }
 
   public void delete(Stagetable persistentInstance) {
     log.debug("deleting Stagetable instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public String DeleteSignalStage(Integer StageTableID)
   {
     final Integer _stagetableid = StageTableID;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call PROC_StageTable(?)}");
         sqlQuery.setInteger(0, _stagetableid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public Stagetable findById(Integer id) {
     log.debug("getting Stagetable instance with id: " + id);
     try {
       return (Stagetable)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Stagetable", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Stagetable instance) {
     log.debug("finding Stagetable instance by example");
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
     log.debug("finding Stagetable instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Stagetable as model where model.isactive= 1 and model." + 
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
 
   public List findBySourcetype(Object sourcetype) {
     return findByProperty("sourcetype", sourcetype);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Stagetable instances");
     try {
       String queryString = "from Stagetable instances where instances.isactive=1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Stagetable merge(Stagetable detachedInstance) {
     log.debug("merging Stagetable instance");
     try {
       Stagetable result = (Stagetable)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Stagetable instance) {
     log.debug("attaching dirty Stagetable instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Stagetable instance) {
     log.debug("attaching clean Stagetable instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static StagetableDAO getFromApplicationContext(ApplicationContext ctx) {
     return (StagetableDAO)ctx.getBean("StagetableDAO");
   }
 }

