 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaltraincontrol;
 import java.io.PrintStream;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaltraincontrolDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaltraincontrolDAO.class);
   public static final String ISNO1USE = "isno1use";
   public static final String ISNO2USE = "isno2use";
   public static final String ISNO3USE = "isno3use";
   public static final String ISNO4USE = "isno4use";
 
   protected void initDao()
   {
   }
 
   public void save(Signaltraincontrol transientInstance)
   {
     log.debug("saving Signaltraincontrol instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void saveorupdate(Signaltraincontrol transientInstance) { log.debug("saving Signaltraincontrol instance");
     try {
       getHibernateTemplate().saveOrUpdate(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     } }
 
   public void delete(Signaltraincontrol persistentInstance) {
     log.debug("deleting Signaltraincontrol instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signaltraincontrol findById(Integer id) {
     log.debug("getting Signaltraincontrol instance with id: " + id);
     try {
       return (Signaltraincontrol)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Signaltraincontrol", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signaltraincontrol instance) {
     log.debug("finding Signaltraincontrol instance by example");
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
     log.debug("finding Signaltraincontrol instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signaltraincontrol as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       System.out.print(re);
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findBySigId(Integer id)
   {
     log.debug("getting Signaltraincontrol instance with id: " + id);
     try {
       String queryString = "from Signaltraincontrol as model where model.sigid= ?";
       return getHibernateTemplate().find(queryString, id);
     } catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByIsno1use(Object isno1use) {
     return findByProperty("isno1use", isno1use);
   }
 
   public List findByIsno2use(Object isno2use) {
     return findByProperty("isno2use", isno2use);
   }
 
   public List findByIsno3use(Object isno3use) {
     return findByProperty("isno3use", isno3use);
   }
 
   public List findByIsno4use(Object isno4use) {
     return findByProperty("isno4use", isno4use);
   }
 
   public List findAll() {
     log.debug("finding all Signaltraincontrol instances");
     try {
       String queryString = "from Signaltraincontrol";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signaltraincontrol merge(Signaltraincontrol detachedInstance) {
     log.debug("merging Signaltraincontrol instance");
     try {
       Signaltraincontrol result = 
         (Signaltraincontrol)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signaltraincontrol instance) {
     log.debug("attaching dirty Signaltraincontrol instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signaltraincontrol instance) {
     log.debug("attaching clean Signaltraincontrol instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignaltraincontrolDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaltraincontrolDAO)ctx.getBean("SignaltraincontrolDAO");
   }
 }

