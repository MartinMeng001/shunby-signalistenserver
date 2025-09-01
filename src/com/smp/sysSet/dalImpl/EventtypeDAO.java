 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Eventtype;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class EventtypeDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(EventtypeDAO.class);
   public static final String NAME = "name";
   public static final String CODE = "code";
   public static final String CLEARSECOND = "clearsecond";
   public static final String REMARK = "remark";
 
   protected void initDao()
   {
   }
 
   public void save(Eventtype transientInstance)
   {
     log.debug("saving Eventtype instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Eventtype transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Eventtype persistentInstance)
   {
     log.debug("deleting Eventtype instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Eventtype findById(Integer id) {
     log.debug("getting Eventtype instance with id: " + id);
     try {
       return (Eventtype)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Eventtype", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public Eventtype FindByChildNo(int no, int childno) { log.debug("getting Eventtype instance with id: " + no + childno);
     try {
       List results = getHibernateTemplate().find(
         "from Eventtype as model where model.code =? and model.childcode=?  ", new Object[] { Integer.valueOf(no), Integer.valueOf(childno) });
       if (results.size() > 0) {
         return (Eventtype)results.get(0);
       }
 
       return null;
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     } }
 
   public List findByExample(Eventtype instance) {
     log.debug("finding Eventtype instance by example");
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
     log.debug("finding Eventtype instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Eventtype as model where model." + 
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
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByClearsecond(Object clearsecond) {
     return findByProperty("clearsecond", clearsecond);
   }
 
   public List findByRemark(Object remark) {
     return findByProperty("remark", remark);
   }
 
   public List findAll() {
     log.debug("finding all Eventtype instances");
     try {
       String queryString = "from Eventtype";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Eventtype merge(Eventtype detachedInstance) {
     log.debug("merging Eventtype instance");
     try {
       Eventtype result = (Eventtype)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Eventtype instance) {
     log.debug("attaching dirty Eventtype instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Eventtype instance) {
     log.debug("attaching clean Eventtype instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static EventtypeDAO getFromApplicationContext(ApplicationContext ctx) {
     return (EventtypeDAO)ctx.getBean("EventtypeDAO");
   }
 }

