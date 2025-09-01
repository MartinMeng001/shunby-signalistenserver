 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasMapgeograph;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasMapgeographDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasMapgeographDAO.class);
   public static final String NAME = "name";
   public static final String COORDINATESYS = "coordinatesys";
   public static final String GISSERVER = "gisserver";
   public static final String GISUSER = "gisuser";
   public static final String GISPASSWORD = "gispassword";
   public static final String GISPUBLISH = "gispublish";
   public static final String REMARK = "remark";
   public static final String SCREENSHOTFILE = "screenshotfile";
 
   protected void initDao()
   {
   }
 
   public void save(BasMapgeograph transientInstance)
   {
     log.debug("saving BasMapgeograph instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasMapgeograph transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasMapgeograph persistentInstance) {
     log.debug("deleting BasMapgeograph instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasMapgeograph findById(Integer id) {
     log.debug("getting BasMapgeograph instance with id: " + id);
     try {
       return (BasMapgeograph)getHibernateTemplate()
         .get("com.smp.sysSet.domain.BasMapgeograph", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasMapgeograph instance) {
     log.debug("finding BasMapgeograph instance by example");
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
     log.debug("finding BasMapgeograph instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from BasMapgeograph as model where model." + 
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
 
   public List findByCoordinatesys(Object coordinatesys) {
     return findByProperty("coordinatesys", coordinatesys);
   }
 
   public List findByGisserver(Object gisserver) {
     return findByProperty("gisserver", gisserver);
   }
 
   public List findByGisuser(Object gisuser) {
     return findByProperty("gisuser", gisuser);
   }
 
   public List findByGispassword(Object gispassword) {
     return findByProperty("gispassword", gispassword);
   }
 
   public List findByGispublish(Object gispublish) {
     return findByProperty("gispublish", gispublish);
   }
 
   public List findByRemark(Object remark) {
     return findByProperty("remark", remark);
   }
 
   public List findByScreenshotfile(Object screenshotfile) {
     return findByProperty("screenshotfile", screenshotfile);
   }
 
   public List findAll() {
     log.debug("finding all BasMapgeograph instances");
     try {
       String queryString = "from BasMapgeograph  as instances where instances.isactive=1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasMapgeograph merge(BasMapgeograph detachedInstance) {
     log.debug("merging BasMapgeograph instance");
     try {
       BasMapgeograph result = 
         (BasMapgeograph)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasMapgeograph instance) {
     log.debug("attaching dirty BasMapgeograph instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasMapgeograph instance) {
     log.debug("attaching clean BasMapgeograph instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasMapgeographDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasMapgeographDAO)ctx.getBean("BasMapgeographDAO");
   }
 }
