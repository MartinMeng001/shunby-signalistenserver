 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalexoutputtime;
 import com.smp.sysSet.domain.SignalexoutputtimeId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalexoutputtimeDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalexoutputtimeDAO.class);
 
   protected void initDao()
   {
   }
 
   public void save(Signalexoutputtime transientInstance)
   {
     log.debug("saving Signalexoutputtime instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalexoutputtime transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalexoutputtime persistentInstance)
   {
     log.debug("deleting Signalexoutputtime instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalexoutputtime findById(SignalexoutputtimeId id) {
     log.debug("getting Signalexoutputtime instance with id: " + id);
     try {
       return (Signalexoutputtime)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signalexoutputtime", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalexoutputtime instance) {
     log.debug("finding Signalexoutputtime instance by example");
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
     log.debug("finding Signalexoutputtime instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalexoutputtime as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all Signalexoutputtime instances");
     try {
       String queryString = "from Signalexoutputtime";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalexoutputtime merge(Signalexoutputtime detachedInstance) {
     log.debug("merging Signalexoutputtime instance");
     try {
       Signalexoutputtime result = 
         (Signalexoutputtime)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalexoutputtime instance) {
     log.debug("attaching dirty Signalexoutputtime instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalexoutputtime instance) {
     log.debug("attaching clean Signalexoutputtime instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalexoutputtimeDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalexoutputtimeDAO)ctx.getBean("SignalexoutputtimeDAO");
   }
 }

