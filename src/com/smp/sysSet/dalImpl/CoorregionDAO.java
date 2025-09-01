 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coorregion;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.hibernate.SQLQuery;
 import org.hibernate.Session;
 import org.hibernate.SessionFactory;
 import org.hibernate.Transaction;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class CoorregionDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoorregionDAO.class);
   public static final String NAME = "name";
   public static final String HASWRITE = "haswrite";
   Transaction tx = null;
   Session session = null;
 
   protected void initDao()
   {
   }
 
   public void save(Coorregion transientInstance) {
     log.debug("saving Coorregion instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coorregion transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coorregion persistentInstance)
   {
     log.debug("deleting Coorregion instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public void deleteCross(Integer id) {
     log.debug("delete");
     try
     {
       String queryString = "delete  from CoordinationArea  a where a.rid= " + id;
       this.session = getHibernateTemplate().getSessionFactory().openSession();
       this.tx = this.session.beginTransaction();
       this.session.createSQLQuery(queryString).executeUpdate();
       this.tx.commit();
       this.session.close();
     } catch (RuntimeException re) {
       this.session.close();
       this.tx.rollback();
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Coorregion findById(Integer id) { log.debug("getting Coorregion instance with id: " + id);
     try {
       return (Coorregion)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Coorregion", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     } }
 
   public List findByExample(Coorregion instance)
   {
     log.debug("finding Coorregion instance by example");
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
     log.debug("finding Coorregion instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Coorregion as model where model.isactive = 1 and  model." + 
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
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Coorregion instances");
     try {
       String queryString = "from Coorregion model where model.isactive = 1";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coorregion merge(Coorregion detachedInstance) {
     log.debug("merging Coorregion instance");
     try {
       Coorregion result = (Coorregion)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coorregion instance) {
     log.debug("attaching dirty Coorregion instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coorregion instance) {
     log.debug("attaching clean Coorregion instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoorregionDAO getFromApplicationContext(ApplicationContext ctx) {
     return (CoorregionDAO)ctx.getBean("CoorregionDAO");
   }
 }

