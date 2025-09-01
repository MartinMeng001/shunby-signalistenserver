 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaldayschedulelab;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaldayschedulelabDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaldayschedulelabDAO.class);
   public static final String SHAPE = "shape";
   public static final String STRATEGYTITLE = "strategytitle";
   public static final String NAME = "name";
   public static final String TYPE = "type";
 
   protected void initDao()
   {
   }
 
   public void save(Signaldayschedulelab transientInstance)
   {
     log.debug("saving Signaldayschedulelab instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signaldayschedulelab transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signaldayschedulelab persistentInstance)
   {
     log.debug("deleting Signaldayschedulelab instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signaldayschedulelab findById(Integer id) {
     log.debug("getting Signaldayschedulelab instance with id: " + id);
     try {
       return (Signaldayschedulelab)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signaldayschedulelab", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signaldayschedulelab instance) {
     log.debug("finding Signaldayschedulelab instance by example");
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
     log.debug("finding Signaldayschedulelab instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldayschedulelab as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByShape(Object shape) {
     return findByProperty("shape", shape);
   }
 
   public List findByStrategytitle(Object strategytitle) {
     return findByProperty("strategytitle", strategytitle);
   }
 
   public List findByName(Object name) {
     return findByProperty("name", name);
   }
 
   public List findByType(Object type) {
     return findByProperty("type", type);
   }
 
   public List findAll() {
     log.debug("finding all Signaldayschedulelab instances");
     try {
       String queryString = "from Signaldayschedulelab model where model.isactive= 1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findByCondition(String shape, String strategytitle) {
     Object[] args = { shape, strategytitle + "%" };
     List rtnlist = getHibernateTemplate().find("from Signaldayschedulelab as model where model.shape = ? and model.strategytitle like ?", args);
     if (rtnlist.size() >= 1) {
       return rtnlist;
     }
     return null;
   }
 
   public Signaldayschedulelab merge(Signaldayschedulelab detachedInstance)
   {
     log.debug("merging Signaldayschedulelab instance");
     try {
       Signaldayschedulelab result = 
         (Signaldayschedulelab)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaldayschedulelab instance) {
     log.debug("attaching dirty Signaldayschedulelab instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaldayschedulelab instance) {
     log.debug("attaching clean Signaldayschedulelab instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaldayschedulelabDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaldayschedulelabDAO)ctx.getBean("SignaldayschedulelabDAO");
   }
 }

