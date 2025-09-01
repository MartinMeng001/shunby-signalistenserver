 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationarterialcross;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoordinationarterialcrossDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationarterialcrossDAO.class);
   public static final String CROSSID = "crossid";
   public static final String ORD = "ord";
   public static final String DISTANCE = "distance";
   public static final String SPEED = "speed";
   public static final String PLANID = "planid";
   public static final String ISACTIVE = "isactive";
 
   protected void initDao()
   {
   }
 
   public void save(Coordinationarterialcross transientInstance)
   {
     log.debug("saving Coordinationarterialcross instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationarterialcross transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationarterialcross persistentInstance)
   {
     log.debug("deleting Coordinationarterialcross instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coordinationarterialcross findById(Integer id) {
     log.debug("getting Coordinationarterialcross instance with id: " + id);
     try {
       return (Coordinationarterialcross)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationarterialcross", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationarterialcross instance) {
     log.debug("finding Coordinationarterialcross instance by example");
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
     log.debug("finding Coordinationarterialcross instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationarterialcross as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByCrossid(Object crossid) {
     return findByProperty("crossid", crossid);
   }
 
   public List findByOrd(Object ord) {
     return findByProperty("ord", ord);
   }
 
   public List findByDistance(Object distance) {
     return findByProperty("distance", distance);
   }
 
   public List findBySpeed(Object speed) {
     return findByProperty("speed", speed);
   }
 
   public List findByPlanid(Object planid) {
     return findByProperty("planid", planid);
   }
 
   public List findByIsactive(Object isactive) {
     return findByProperty("isactive", isactive);
   }
 
   public List findAll() {
     log.debug("finding all Coordinationarterialcross instances");
     try {
       String queryString = "from Coordinationarterialcross";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationarterialcross merge(Coordinationarterialcross detachedInstance)
   {
     log.debug("merging Coordinationarterialcross instance");
     try {
       Coordinationarterialcross result = 
         (Coordinationarterialcross)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationarterialcross instance) {
     log.debug("attaching dirty Coordinationarterialcross instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationarterialcross instance) {
     log.debug("attaching clean Coordinationarterialcross instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationarterialcrossDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationarterialcrossDAO)ctx
       .getBean("CoordinationarterialcrossDAO");
   }
 }

