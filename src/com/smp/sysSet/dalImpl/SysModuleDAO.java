 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.SysModule;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SysModuleDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SysModuleDAO.class);
   public static final String MODULENAME = "modulename";
   public static final String MODULENO = "moduleno";
   public static final String NEEDRIGHT = "needright";
 
   protected void initDao()
   {
   }
 
   public void save(SysModule transientInstance)
   {
     log.debug("saving SysModule instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(SysModule transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(SysModule persistentInstance)
   {
     log.debug("deleting SysModule instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public SysModule findById(BigDecimal id) {
     log.debug("getting SysModule instance with id: " + id);
     try {
       return (SysModule)getHibernateTemplate().get(
         "com.smp.sysSet.domain.SysModule", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(SysModule instance) {
     log.debug("finding SysModule instance by example");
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
     log.debug("finding SysModule instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from SysModule as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByModulename(Object modulename) {
     return findByProperty("modulename", modulename);
   }
 
   public List findByModuleno(Object moduleno) {
     return findByProperty("moduleno", moduleno);
   }
 
   public List findByNeedright(Object needright) {
     return findByProperty("needright", needright);
   }
 
   public List findAll() {
     log.debug("finding all SysModule instances");
     try {
       String queryString = "from SysModule";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public SysModule merge(SysModule detachedInstance) {
     log.debug("merging SysModule instance");
     try {
       SysModule result = (SysModule)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(SysModule instance) {
     log.debug("attaching dirty SysModule instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(SysModule instance) {
     log.debug("attaching clean SysModule instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SysModuleDAO getFromApplicationContext(ApplicationContext ctx) {
     return (SysModuleDAO)ctx.getBean("SysModuleDAO");
   }
 }

