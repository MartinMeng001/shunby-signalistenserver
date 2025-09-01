 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasRoad;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasRoadDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasRoadDAO.class);
   public static final String NAME = "name";
   public static final String CLASS_ = "class_";
   public static final String ORIENTATION = "orientation";
   public static final Integer CODENUMX = 0;
   public static final Integer CODENUMY = 0;
 
   protected void initDao()
   {
   }
 
   public void save(BasRoad transientInstance)
   {
     log.debug("saving BasRoad instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasRoad transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasRoad persistentInstance)
   {
     log.debug("deleting BasRoad instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasRoad findById(Integer id) {
     log.debug("getting BasRoad instance with id: " + id);
     try {
       return (BasRoad)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasRoad", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasRoad instance) {
     log.debug("finding BasRoad instance by example");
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
     log.debug("finding BasRoad instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasRoad as model where model." + 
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
 
   public List findByClass_(Object class_) {
     return findByProperty("class_", class_);
   }
 
   public List findByOrientation(Object orientation) {
     return findByProperty("orientation", orientation);
   }
   public List findByCodeNumX(Object codenumx){
	   return findByProperty("codenumx", codenumx);
   }
   public List findByCodeNumY(Object codenumy){
	   return findByProperty("codenumy", codenumy);
   }
   public List findAll() {
     log.debug("finding all BasRoad instances");
     try {
       String queryString = "from BasRoad  as instances where instances.isactive=1 order by instances.name desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasRoad merge(BasRoad detachedInstance) {
     log.debug("merging BasRoad instance");
     try {
       BasRoad result = (BasRoad)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasRoad instance) {
     log.debug("attaching dirty BasRoad instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasRoad instance) {
     log.debug("attaching clean BasRoad instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasRoadDAO getFromApplicationContext(ApplicationContext ctx) {
     return (BasRoadDAO)ctx.getBean("BasRoadDAO");
   }
 }

