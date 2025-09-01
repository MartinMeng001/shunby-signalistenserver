 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationarterialroad;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoordinationarterialroadDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationarterialroadDAO.class);
   public static final String NAME = "name";
   public static final String REMARK = "remark";
   public static final String ISACTIVE = "isactive";
 
   protected void initDao()
   {
   }
 
   public void save(Coordinationarterialroad transientInstance)
   {
     log.debug("saving Coordinationarterialroad instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationarterialroad transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationarterialroad persistentInstance)
   {
     log.debug("deleting Coordinationarterialroad instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coordinationarterialroad findById(Integer id) {
     log.debug("getting Coordinationarterialroad instance with id: " + id);
     try {
       return (Coordinationarterialroad)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationarterialroad", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationarterialroad instance) {
     log.debug("finding Coordinationarterialroad instance by example");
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
     log.debug("finding Coordinationarterialroad instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationarterialroad as model where model." + 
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
 
   public List findByRemark(Object remark) {
     return findByProperty("remark", remark);
   }
 
   public List findByIsactive(Object isactive) {
     return findByProperty("isactive", isactive);
   }
 
   public List findAll() {
     log.debug("finding all Coordinationarterialroad instances");
     try {
       String queryString = "from Coordinationarterialroad";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationarterialroad merge(Coordinationarterialroad detachedInstance)
   {
     log.debug("merging Coordinationarterialroad instance");
     try {
       Coordinationarterialroad result = 
         (Coordinationarterialroad)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationarterialroad instance) {
     log.debug("attaching dirty Coordinationarterialroad instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationarterialroad instance) {
     log.debug("attaching clean Coordinationarterialroad instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationarterialroadDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationarterialroadDAO)ctx
       .getBean("CoordinationarterialroadDAO");
   }
 }

