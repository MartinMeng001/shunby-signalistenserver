 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationlinesim;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoordinationlinesimDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationlinesimDAO.class);
   public static final String SIMVALUE = "simvalue";
   public static final String SIMVALUE1 = "simvalue1";
   public static final String SIMVALUE2 = "simvalue2";
   public static final String SIMVALUE3 = "simvalue3";
 
   protected void initDao()
   {
   }
 
   public void save(Coordinationlinesim transientInstance)
   {
     log.debug("saving Coordinationlinesim instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationlinesim transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationlinesim persistentInstance)
   {
     log.debug("deleting Coordinationlinesim instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coordinationlinesim findById(BigDecimal id) {
     log.debug("getting Coordinationlinesim instance with id: " + id);
     try {
       return (Coordinationlinesim)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationlinesim", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationlinesim instance) {
     log.debug("finding Coordinationlinesim instance by example");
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
     log.debug("finding Coordinationlinesim instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationlinesim as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findBySimvalue(Object simvalue) {
     return findByProperty("simvalue", simvalue);
   }
 
   public List findBySimvalue1(Object simvalue1) {
     return findByProperty("simvalue1", simvalue1);
   }
 
   public List findBySimvalue2(Object simvalue2) {
     return findByProperty("simvalue2", simvalue2);
   }
 
   public List findBySimvalue3(Object simvalue3) {
     return findByProperty("simvalue3", simvalue3);
   }
 
   public List findAll() {
     log.debug("finding all Coordinationlinesim instances");
     try {
       String queryString = "from Coordinationlinesim";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationlinesim merge(Coordinationlinesim detachedInstance) {
     log.debug("merging Coordinationlinesim instance");
     try {
       Coordinationlinesim result = 
         (Coordinationlinesim)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationlinesim instance) {
     log.debug("attaching dirty Coordinationlinesim instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationlinesim instance) {
     log.debug("attaching clean Coordinationlinesim instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationlinesimDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationlinesimDAO)ctx.getBean("CoordinationlinesimDAO");
   }
 }

