 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Recommendrec;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class RecommendrecDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(RecommendrecDAO.class);
   public static final String RECORDNO = "recordno";
 
   protected void initDao()
   {
   }
 
   public void save(Recommendrec transientInstance)
   {
     log.debug("saving Recommendrec instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Recommendrec transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Recommendrec persistentInstance)
   {
     log.debug("deleting Recommendrec instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Recommendrec findById(Integer id) {
     log.debug("getting Recommendrec instance with id: " + id);
     try {
       return (Recommendrec)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Recommendrec", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Recommendrec instance) {
     log.debug("finding Recommendrec instance by example");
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
     log.debug("finding Recommendrec instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Recommendrec as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByRecordno(Object recordno) {
     return findByProperty("recordno", recordno);
   }
 
   public List findAll() {
     log.debug("finding all Recommendrec instances");
     try {
       String queryString = "from Recommendrec";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Recommendrec merge(Recommendrec detachedInstance) {
     log.debug("merging Recommendrec instance");
     try {
       Recommendrec result = (Recommendrec)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Recommendrec instance) {
     log.debug("attaching dirty Recommendrec instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Recommendrec instance) {
     log.debug("attaching clean Recommendrec instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static RecommendrecDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (RecommendrecDAO)ctx.getBean("RecommendrecDAO");
   }
 }

