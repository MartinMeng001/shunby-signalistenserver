 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasChannelization;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasChannelizationDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasChannelizationDAO.class);
   public static final String DIRECTION = "direction";
   public static final String INCHANNEL = "inchannel";
   public static final String LENTHTOCENTER = "lenthtocenter";
 
   protected void initDao()
   {
   }
 
   public void save(BasChannelization transientInstance)
   {
     log.debug("saving BasChannelization instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasChannelization transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasChannelization persistentInstance)
   {
     log.debug("deleting BasChannelization instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasChannelization findById(Long id) {
     log.debug("getting BasChannelization instance with id: " + id);
     try {
       return (BasChannelization)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasChannelization", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasChannelization instance) {
     log.debug("finding BasChannelization instance by example");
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
     log.debug("finding BasChannelization instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasChannelization as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByDirection(Object direction) {
     return findByProperty("direction", direction);
   }
 
   public List findByInchannel(Object inchannel) {
     return findByProperty("inchannel", inchannel);
   }
 
   public List findByLenthtocenter(Object lenthtocenter) {
     return findByProperty("lenthtocenter", lenthtocenter);
   }
 
   public List findAll() {
     log.debug("finding all BasChannelization instances");
     try {
       String queryString = "from BasChannelization";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasChannelization merge(BasChannelization detachedInstance) {
     log.debug("merging BasChannelization instance");
     try {
       BasChannelization result = 
         (BasChannelization)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasChannelization instance) {
     log.debug("attaching dirty BasChannelization instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasChannelization instance) {
     log.debug("attaching clean BasChannelization instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasChannelizationDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasChannelizationDAO)ctx.getBean("BasChannelizationDAO");
   }
 }

