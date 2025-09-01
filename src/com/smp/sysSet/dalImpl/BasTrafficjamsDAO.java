 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasTrafficjams;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasTrafficjamsDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasTrafficjamsDAO.class);
   public static final String LEVELTITLE = "leveltitle";
   public static final String ALERTCOLOR = "alertcolor";
   public static final String ALERTFROMVALUE = "alertfromvalue";
   public static final String ALERTTOVALUE = "alerttovalue";
 
   protected void initDao()
   {
   }
 
   public void save(BasTrafficjams transientInstance)
   {
     log.debug("saving BasTrafficjams instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasTrafficjams transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasTrafficjams persistentInstance)
   {
     log.debug("deleting BasTrafficjams instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasTrafficjams findById(Integer id) {
     log.debug("getting BasTrafficjams instance with id: " + id);
     try {
       return (BasTrafficjams)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasTrafficjams", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasTrafficjams instance) {
     log.debug("finding BasTrafficjams instance by example");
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
     log.debug("finding BasTrafficjams instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasTrafficjams as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByLeveltitle(Object leveltitle) {
     return findByProperty("leveltitle", leveltitle);
   }
 
   public List findByAlertcolor(Object alertcolor) {
     return findByProperty("alertcolor", alertcolor);
   }
 
   public List findByAlertfromvalue(Object alertfromvalue) {
     return findByProperty("alertfromvalue", alertfromvalue);
   }
 
   public List findByAlerttovalue(Object alerttovalue) {
     return findByProperty("alerttovalue", alerttovalue);
   }
 
   public List findAll() {
     log.debug("finding all BasTrafficjams instances");
     try {
       String queryString = "from BasTrafficjams";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasTrafficjams merge(BasTrafficjams detachedInstance) {
     log.debug("merging BasTrafficjams instance");
     try {
       BasTrafficjams result = 
         (BasTrafficjams)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasTrafficjams instance) {
     log.debug("attaching dirty BasTrafficjams instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasTrafficjams instance) {
     log.debug("attaching clean BasTrafficjams instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasTrafficjamsDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasTrafficjamsDAO)ctx.getBean("BasTrafficjamsDAO");
   }
 }

