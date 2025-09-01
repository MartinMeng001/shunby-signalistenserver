 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaldetector;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaldetectorDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaldetectorDAO.class);
   public static final String CODE = "code";
   public static final String TYPE = "type";
   public static final String FEATURE = "feature";
   public static final String DIRECTION = "direction";
   public static final String LENGTHTOCROSS = "lengthtocross";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signaldetector transientInstance)
   {
     log.debug("saving Signaldetector instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signaldetector transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signaldetector persistentInstance)
   {
     log.debug("deleting Signaldetector instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signaldetector findById(Long id) {
     log.debug("getting Signaldetector instance with id: " + id);
     try {
       return (Signaldetector)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signaldetector", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signaldetector instance) {
     log.debug("finding Signaldetector instance by example");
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
     log.debug("finding Signaldetector instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaldetector as model  where model." + 
         propertyName + "= ?  order by model.itemid asc";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByType(Object type) {
     return findByProperty("type", type);
   }
 
   public List findByFeature(Object feature) {
     return findByProperty("feature", feature);
   }
 
   public List findByDirection(Object direction) {
     return findByProperty("direction", direction);
   }
 
   public List findByLengthtocross(Object lengthtocross) {
     return findByProperty("lengthtocross", lengthtocross);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signaldetector instances");
     try {
       String queryString = "from Signaldetector";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signaldetector merge(Signaldetector detachedInstance) {
     log.debug("merging Signaldetector instance");
     try {
       Signaldetector result = 
         (Signaldetector)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaldetector instance) {
     log.debug("attaching dirty Signaldetector instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaldetector instance) {
     log.debug("attaching clean Signaldetector instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaldetectorDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaldetectorDAO)ctx.getBean("SignaldetectorDAO");
   }
 }

