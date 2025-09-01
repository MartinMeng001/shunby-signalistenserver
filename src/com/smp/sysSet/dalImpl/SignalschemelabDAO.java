 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalschemelab;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalschemelabDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalschemelabDAO.class);
   public static final String NAME = "name";
   public static final String CONTROLMODE = "controlmode";
   public static final String SHAPE = "shape";
   public static final String STRATEGYTITLE = "strategytitle";
 
   protected void initDao()
   {
   }
 
   public void save(Signalschemelab transientInstance)
   {
     log.debug("saving Signalschemelab instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalschemelab transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalschemelab persistentInstance)
   {
     log.debug("deleting Signalschemelab instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalschemelab findById(Integer id) {
     log.debug("getting Signalschemelab instance with id: " + id);
     try {
       return (Signalschemelab)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signalschemelab", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalschemelab instance) {
     log.debug("finding Signalschemelab instance by example");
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
     log.debug("finding Signalschemelab instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalschemelab as model where model." + 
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
 
   public List findByControlmode(Object controlmode) {
     return findByProperty("controlmode", controlmode);
   }
 
   public List findByShape(Object shape) {
     return findByProperty("shape", shape);
   }
 
   public List findByStrategytitle(Object strategytitle) {
     return findByProperty("strategytitle", strategytitle);
   }
 
   public List findAll() {
     log.debug("finding all Signalschemelab instances");
     try {
       String queryString = "from Signalschemelab where isactive='1' order by shape,name";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findByCondition(String shape, String strategytitle) {
     Object[] args = { shape, strategytitle + "%" };
     List rtnlist = getHibernateTemplate().find("from Signalschemelab as model where model.shape = ? and model.strategytitle like ?", args);
     if (rtnlist.size() >= 1)
     {
       return rtnlist;
     }
 
     return null;
   }
 
   public Signalschemelab merge(Signalschemelab detachedInstance)
   {
     log.debug("merging Signalschemelab instance");
     try {
       Signalschemelab result = 
         (Signalschemelab)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalschemelab instance) {
     log.debug("attaching dirty Signalschemelab instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalschemelab instance) {
     log.debug("attaching clean Signalschemelab instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalschemelabDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalschemelabDAO)ctx.getBean("SignalschemelabDAO");
   }
 }

