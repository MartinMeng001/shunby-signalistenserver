 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasRegion;
 import java.sql.SQLException;
 import java.util.ArrayList;
 import java.util.List;
 import org.hibernate.HibernateException;
 import org.hibernate.LockMode;
 import org.hibernate.SQLQuery;
 import org.hibernate.Session;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateCallback;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasRegionDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasRegionDAO.class);
   public static final String NAME = "name";
   public static final String REMARK = "remark";
 
   protected void initDao()
   {
   }
 
   public void save(BasRegion transientInstance)
   {
     log.debug("saving BasRegion instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasRegion transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(BasRegion persistentInstance)
   {
     log.debug("deleting BasRegion instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public BasRegion findById(Integer id) {
     log.debug("getting BasRegion instance with id: " + id);
     try {
       return (BasRegion)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasRegion", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasRegion instance) {
     log.debug("finding BasRegion instance by example");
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
     log.debug("finding BasRegion instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasRegion as model where model." + 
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
 
   public List findByCondition(String propertyName, Object value) {
     log.debug("finding BasRegion instance with condition: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "select BasCross from BasRegion as model join " + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findAll() {
     log.debug("finding all BasRegion instances");
     try {
       String queryString = "from BasRegion  as instances where instances.isactive=1 order by instances.name desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findAuthorityAll(Object value) {
     log.debug("finding all BasRegion instances");
     try {
       String queryString = "from BasRegion as instances where instances.isactive=1 and instances.id in(" + value + ") order by instances.name desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public BasRegion merge(BasRegion detachedInstance) {
     log.debug("merging BasRegion instance");
     try {
       BasRegion result = (BasRegion)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasRegion instance) {
     log.debug("attaching dirty BasRegion instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasRegion instance) {
     log.debug("attaching clean BasRegion instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public ArrayList<BasRegion> GetListByActorID(int actorid) {
     log.debug("finding  GetListByActorID from region");
     try
     {
       final String Sql = "select  distinct(t.id)  from pub_actorandarea t where t.actor_id=" + actorid;
       return (ArrayList<BasRegion>)getHibernateTemplate().execute(
         new HibernateCallback()
       {
         public Object doInHibernate(Session session) throws HibernateException, SQLException {
           ArrayList al = (ArrayList)session.createSQLQuery(
             Sql).list();
           String ids = "";
 
           for (int i = 0; i < al.size(); i++) {
             ids = ids + al.get(i) + ",";
           }
           if (ids.length() > 1) {
             String id = ids.substring(0, ids.length() - 1);
             String hql = "from BasRegion item where item.isactive='1' and item.id in (" + id + ")";
             return BasRegionDAO.this.getHibernateTemplate().find(hql);
           }
           return null;
         }
       });
     }
     catch (RuntimeException re) {
       log.error("find GetListByActorID failed", re);
       throw re;
     }
   }
 
   public static BasRegionDAO getFromApplicationContext(ApplicationContext ctx) {
     return (BasRegionDAO)ctx.getBean("BasRegionDAO");
   }
 }

