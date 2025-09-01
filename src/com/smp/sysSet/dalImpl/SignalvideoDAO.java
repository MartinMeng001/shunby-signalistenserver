 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalvideo;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalvideoDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalvideoDAO.class);
   public static final String CODE = "code";
   public static final String DIRECTION = "direction";
   public static final String IP = "ip";
   public static final String MAC = "mac";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public void save(Signalvideo transientInstance)
   {
     log.debug("saving Signalvideo instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalvideo transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalvideo persistentInstance)
   {
     log.debug("deleting Signalvideo instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalvideo findById(Long id) {
     log.debug("getting Signalvideo instance with id: " + id);
     try {
       return (Signalvideo)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signalvideo", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalvideo instance) {
     log.debug("finding Signalvideo instance by example");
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
     log.debug("finding Signalvideo instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Signalvideo as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByDirection(Object direction) {
     return findByProperty("direction", direction);
   }
 
   public List findByIp(Object ip) {
     return findByProperty("ip", ip);
   }
 
   public List findByMac(Object mac) {
     return findByProperty("mac", mac);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Signalvideo instances");
     try {
       String queryString = "from Signalvideo";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalvideo merge(Signalvideo detachedInstance) {
     log.debug("merging Signalvideo instance");
     try {
       Signalvideo result = (Signalvideo)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalvideo instance) {
     log.debug("attaching dirty Signalvideo instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalvideo instance) {
     log.debug("attaching clean Signalvideo instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalvideoDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalvideoDAO)ctx.getBean("SignalvideoDAO");
   }
 }

