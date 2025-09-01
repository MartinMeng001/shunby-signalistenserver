 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Stagetablelab;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class StagetablelabDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(StagetablelabDAO.class);
   public static final String NAME = "name";
   public static final String SHAPE = "shape";
   public static final String STRATEGYTITLE = "strategytitle";
 
   protected void initDao()
   {
   }
 
   public void save(Stagetablelab transientInstance)
   {
     log.debug("saving Stagetablelab instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Stagetablelab transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Stagetablelab persistentInstance)
   {
     log.debug("deleting Stagetablelab instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Stagetablelab findById(Integer id)
   {
     log.debug("getting Stagetablelab instance with id: " + id);
     try {
       return (Stagetablelab)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Stagetablelab", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Stagetablelab instance) {
     log.debug("finding Stagetablelab instance by example");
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
     log.debug("finding Stagetablelab instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Stagetablelab as model where isactive='1' and model." + 
         propertyName + "= ? order by shape,name";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByName(Object name) {
     return findByProperty("name", name);
   }
 
   public List findByShape(Object shape) {
     return findByProperty("shape", shape);
   }
 
   public List findByStrategytitle(Object strategytitle) {
     return findByProperty("strategytitle", strategytitle);
   }
 
   public List findAll() {
     log.debug("finding all Stagetablelab instances");
     try {
       String queryString = "from Stagetablelab where isactive='1' order by shape,name";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findByCondition(String shape, String stageName) {
     Object[] args = { shape, stageName };
     List rtnlist = getHibernateTemplate().find("from Stagetablelab as model where model.shape = ? and model.stageName = ?", args);
     if (rtnlist.size() >= 1)
     {
       return rtnlist;
     }
 
     return null;
   }
 
   public Stagetablelab merge(Stagetablelab detachedInstance)
   {
     log.debug("merging Stagetablelab instance");
     try {
       Stagetablelab result = 
         (Stagetablelab)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Stagetablelab instance) {
     log.debug("attaching dirty Stagetablelab instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Stagetablelab instance) {
     log.debug("attaching clean Stagetablelab instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static StagetablelabDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (StagetablelabDAO)ctx.getBean("StagetablelabDAO");
   }
 }

