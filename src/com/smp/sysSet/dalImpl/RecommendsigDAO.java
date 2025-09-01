 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Recommendsig;
 import com.smp.sysSet.domain.RecommendsigId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class RecommendsigDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(RecommendsigDAO.class);
   public static final String AUTOEXECUTE = "autoexecute";
 
   protected void initDao()
   {
   }
 
   public void save(Recommendsig transientInstance)
   {
     log.debug("saving Recommendsig instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Recommendsig transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Recommendsig persistentInstance)
   {
     log.debug("deleting Recommendsig instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Recommendsig findById(RecommendsigId id) {
     log.debug("getting Recommendsig instance with id: " + id);
     try {
       return (Recommendsig)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Recommendsig", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Recommendsig instance) {
     log.debug("finding Recommendsig instance by example");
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
     log.debug("finding Recommendsig instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Recommendsig as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByAutoexecute(Object autoexecute) {
     return findByProperty("autoexecute", autoexecute);
   }
 
   public List findAll() {
     log.debug("finding all Recommendsig instances");
     try {
       String queryString = "from Recommendsig";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Recommendsig merge(Recommendsig detachedInstance) {
     log.debug("merging Recommendsig instance");
     try {
       Recommendsig result = (Recommendsig)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Recommendsig instance) {
     log.debug("attaching dirty Recommendsig instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Recommendsig instance) {
     log.debug("attaching clean Recommendsig instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static RecommendsigDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (RecommendsigDAO)ctx.getBean("RecommendsigDAO");
   }
 }

