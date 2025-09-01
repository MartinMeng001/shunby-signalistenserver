 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Specialservicecross;
 import com.smp.sysSet.domain.SpecialservicecrossId;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SpecialservicecrossDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SpecialservicecrossDAO.class);
   public static final String INDIRECTION = "indirection";
   public static final String OUTDIRECTION = "outdirection";
 
   protected void initDao()
   {
   }
 
   public void save(Specialservicecross transientInstance)
   {
     log.debug("saving Specialservicecross instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Specialservicecross transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Specialservicecross persistentInstance)
   {
     log.debug("deleting Specialservicecross instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
   public void deleteById(SpecialservicecrossId id){
           try{
                   Specialservicecross item = findById(id);
                   if(item!=null)delete(item);
           }catch(RuntimeException e){
                   System.out.println(e.toString());
                   throw e;
           }
   }
 
   public Specialservicecross findById(SpecialservicecrossId id) {
     log.debug("getting Specialservicecross instance with id: " + id);
     try {
       return (Specialservicecross)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Specialservicecross", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Specialservicecross instance) {
     log.debug("finding Specialservicecross instance by example");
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
     log.debug("finding Specialservicecross instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Specialservicecross as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByIndirection(Object indirection) {
     return findByProperty("indirection", indirection);
   }
 
   public List findByOutdirection(Object outdirection) {
     return findByProperty("outdirection", outdirection);
   }
 
   public List findAll() {
     log.debug("finding all Specialservicecross instances");
     try {
       String queryString = "from Specialservicecross";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Specialservicecross merge(Specialservicecross detachedInstance) {
     log.debug("merging Specialservicecross instance");
     try {
       Specialservicecross result = 
         (Specialservicecross)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Specialservicecross instance) {
     log.debug("attaching dirty Specialservicecross instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Specialservicecross instance) {
     log.debug("attaching clean Specialservicecross instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SpecialservicecrossDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SpecialservicecrossDAO)ctx.getBean("SpecialservicecrossDAO");
   }
 }

