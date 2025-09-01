 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Recommendhistory;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class RecommendhistoryDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(RecommendhistoryDAO.class);
   public static final String SEQMARK = "seqmark";
   public static final String SEQSTRATEGY = "seqstrategy";
 
   protected void initDao()
   {
   }
 
   public void save(Recommendhistory transientInstance)
   {
     log.debug("saving Recommendhistory instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Recommendhistory transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Recommendhistory persistentInstance)
   {
     log.debug("deleting Recommendhistory instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Recommendhistory findById(Integer id) {
     log.debug("getting Recommendhistory instance with id: " + id);
     try {
       return (Recommendhistory)getHibernateTemplate()
         .get("com.smp.sysSet.domain.Recommendhistory", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Recommendhistory instance) {
     log.debug("finding Recommendhistory instance by example");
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
     log.debug("finding Recommendhistory instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Recommendhistory as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findBySeqmark(Object seqmark) {
     return findByProperty("seqmark", seqmark);
   }
 
   public List findBySeqstrategy(Object seqstrategy) {
     return findByProperty("seqstrategy", seqstrategy);
   }
 
   public List findAll() {
     log.debug("finding all Recommendhistory instances");
     try {
       String queryString = "from Recommendhistory";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Recommendhistory merge(Recommendhistory detachedInstance) {
     log.debug("merging Recommendhistory instance");
     try {
       Recommendhistory result = 
         (Recommendhistory)getHibernateTemplate()
         .merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Recommendhistory instance) {
     log.debug("attaching dirty Recommendhistory instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Recommendhistory instance) {
     log.debug("attaching clean Recommendhistory instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static RecommendhistoryDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (RecommendhistoryDAO)ctx.getBean("RecommendhistoryDAO");
   }
 }

