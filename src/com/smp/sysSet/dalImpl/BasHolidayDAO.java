 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasHoliday;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasHolidayDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasHolidayDAO.class);
   public static final String HOLIDAYNAME = "holidayname";
 
   protected void initDao()
   {
   }
 
   public void save(BasHoliday transientInstance)
   {
     log.debug("saving BasHoliday instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasHoliday transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasHoliday persistentInstance)
   {
     log.debug("deleting BasHoliday instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasHoliday findById(Integer id) {
     log.debug("getting BasHoliday instance with id: " + id);
     try {
       return (BasHoliday)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasHoliday", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasHoliday instance) {
     log.debug("finding BasHoliday instance by example");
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
     log.debug("finding BasHoliday instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasHoliday as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByHolidayname(Object holidayname) {
     return findByProperty("holidayname", holidayname);
   }
 
   public List findAll() {
     log.debug("finding all BasHoliday instances");
     try {
       String queryString = "from BasHoliday where isactive='1' order by holidayname desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasHoliday merge(BasHoliday detachedInstance) {
     log.debug("merging BasHoliday instance");
     try {
       BasHoliday result = (BasHoliday)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasHoliday instance) {
     log.debug("attaching dirty BasHoliday instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasHoliday instance) {
     log.debug("attaching clean BasHoliday instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasHolidayDAO getFromApplicationContext(ApplicationContext ctx) {
     return (BasHolidayDAO)ctx.getBean("BasHolidayDAO");
   }
 }

