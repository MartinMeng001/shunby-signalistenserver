 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Specialline;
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
 
 public class SpeciallineDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SpeciallineDAO.class);
   public static final String NAME = "name";
   public static final String DIRECTION = "direction";
   public static final String SPEED = "speed";
   public static final String REMARK = "remark";
   public static final String ISACTIVE = "isactive";
   public static final String HASWRITE = "haswrite";
   Transaction tx = null;
   Session session = null;
 
   protected void initDao() {
   }
 
   public void save(Specialline transientInstance) {
     log.debug("saving Specialline instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Specialline transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Specialline persistentInstance)
   {
     log.debug("deleting Specialline instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public void deleteCrossAndRoute(Integer id) { log.debug("delete");
     try
     {
       String queryString = "delete  from SpecialServiceCross  a where a.rid= " + id;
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
     } }
 
   public Specialline findById(Integer id) {
     log.debug("getting Specialline instance with id: " + id);
     try {
       return (Specialline)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Specialline", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Specialline instance) {
     log.debug("finding Specialline instance by example");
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
     log.debug("finding Specialline instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Specialline as model where model." + 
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
 
   public List findByDirection(Object direction) {
     return findByProperty("direction", direction);
   }
 
   public List findBySpeed(Object speed) {
     return findByProperty("speed", speed);
   }
 
   public List findByRemark(Object remark) {
     return findByProperty("remark", remark);
   }
 
   public List findByIsactive(Object isactive) {
     return findByProperty("isactive", isactive);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Specialline instances");
     try {
       String queryString = "from Specialline where isactive='1'";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Specialline merge(Specialline detachedInstance) {
     log.debug("merging Specialline instance");
     try {
       Specialline result = (Specialline)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Specialline instance) {
     log.debug("attaching dirty Specialline instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Specialline instance) {
     log.debug("attaching clean Specialline instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SpeciallineDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SpeciallineDAO)ctx.getBean("SpeciallineDAO");
   }
 }

