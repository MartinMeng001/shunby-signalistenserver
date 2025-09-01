 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Coordinationline;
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
 
 public class CoordinationlineDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(CoordinationlineDAO.class);
   public static final String NAME = "name";
   public static final String DIRECTION = "direction";
   public static final String SPEED = "speed";
   public static final String HASWRITE = "haswrite";
   Transaction tx = null;
   Session session = null;
 
   protected void initDao() {
   }
 
   public void save(Coordinationline transientInstance) {
     log.debug("saving Coordinationline instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Coordinationline transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Coordinationline persistentInstance)
   {
     log.debug("deleting Coordinationline instance");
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
       String queryString = "delete  from CoordinationCorss  a where a.rid= " + id;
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
 
   public Coordinationline findById(Integer id)
   {
     log.debug("getting Coordinationline instance with id: " + id);
     try {
       return (Coordinationline)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Coordinationline", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Coordinationline instance) {
     log.debug("finding Coordinationline instance by example");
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
     log.debug("finding Coordinationline instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Coordinationline as model where model.isactive = 1 and model." + 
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
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findAll() {
     log.debug("finding all Coordinationline instances");
     try {
       String queryString = "from Coordinationline where isactive = 1 order by name desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Coordinationline merge(Coordinationline detachedInstance) {
     log.debug("merging Coordinationline instance");
     try {
       Coordinationline result = 
         (Coordinationline)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Coordinationline instance) {
     log.debug("attaching dirty Coordinationline instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Coordinationline instance) {
     log.debug("attaching clean Coordinationline instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static CoordinationlineDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (CoordinationlineDAO)ctx.getBean("CoordinationlineDAO");
   }
 }

