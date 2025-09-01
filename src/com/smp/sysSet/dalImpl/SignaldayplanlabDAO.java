 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaldayplanlab;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaldayplanlabDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaldayplanlabDAO.class);
   public static final String NAME = "name";
   public static final String TYPE = "type";
   public static final String SHAPE = "shape";
   public static final String STRATEGYTITLE = "strategytitle";
 
   protected void initDao()
   {
   }
 
   public void save(Signaldayplanlab transientInstance)
   {
     log.debug("saving Signaldayplanlab instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signaldayplanlab transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signaldayplanlab persistentInstance)
   {
     log.debug("deleting Signaldayplanlab instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signaldayplanlab findById(Integer id) {
     log.debug("getting Signaldayplanlab instance with id: " + id);
     try {
       return (Signaldayplanlab)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signaldayplanlab", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signaldayplanlab instance) {
     log.debug("finding Signaldayplanlab instance by example");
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
     log.debug("finding Signaldayplanlab instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayplanlab as model where model." + 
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
 
   public List findByType(Object type) {
     return findByProperty("type", type);
   }
 
   public List findByShape(Object shape) {
     return findByProperty("shape", shape);
   }
 
   public List findByStrategytitle(Object strategytitle) {
     return findByProperty("strategytitle", strategytitle);
   }
 
   public List findAll() {
     log.debug("finding all Signaldayplanlab instances");
     try {
       String queryString = "from Signaldayplanlab model where model.isactive= 1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findByCondition(String shape, String dayplanName)
   {
     Object[] args = { shape, dayplanName };
     List rtnlist = getHibernateTemplate().find("from Signaldayplanlab as model where model.shape = ? and model.dayplanName = ?", args);
     if (rtnlist.size() >= 1) {
       return rtnlist;
     }
     return null;
   }
 
   public Signaldayplanlab merge(Signaldayplanlab detachedInstance)
   {
     log.debug("merging Signaldayplanlab instance");
     try {
       Signaldayplanlab result = 
         (Signaldayplanlab)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaldayplanlab instance) {
     log.debug("attaching dirty Signaldayplanlab instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaldayplanlab instance) {
     log.debug("attaching clean Signaldayplanlab instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaldayplanlabDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaldayplanlabDAO)ctx.getBean("SignaldayplanlabDAO");
   }
 }

