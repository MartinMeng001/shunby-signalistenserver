 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.PubActor;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class PubActorDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(PubActorDAO.class);
   public static final String ACTORNAME = "actorname";
   public static final String REMARK = "remark";
 
   protected void initDao()
   {
   }
 
   public void save(PubActor transientInstance)
   {
     log.debug("saving PubActor instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(PubActor transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(PubActor persistentInstance)
   {
     log.debug("deleting PubActor instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public PubActor findById(BigDecimal id) {
     log.debug("getting PubActor instance with id: " + id);
     try {
       return (PubActor)getHibernateTemplate().get(
         "com.smp.sysSet.domain.PubActor", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(PubActor instance) {
     log.debug("finding PubActor instance by example");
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
     log.debug("finding PubActor instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from PubActor as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByActorname(Object actorname) {
     return findByProperty("actorname", actorname);
   }
 
   public List findByRemark(Object remark) {
     return findByProperty("remark", remark);
   }
 
   public List findAll() {
     log.debug("finding all PubActor instances");
     try {
       String queryString = "from PubActor";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public PubActor merge(PubActor detachedInstance) {
     log.debug("merging PubActor instance");
     try {
       PubActor result = (PubActor)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(PubActor instance) {
     log.debug("attaching dirty PubActor instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(PubActor instance) {
     log.debug("attaching clean PubActor instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static PubActorDAO getFromApplicationContext(ApplicationContext ctx) {
     return (PubActorDAO)ctx.getBean("PubActorDAO");
   }
 }

