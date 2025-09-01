 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signal;
 import com.smp.sysSet.domain.Signalbrt;
 import com.smp.sysSet.serviceImpl.CommonService;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalbrtDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalbrtDAO.class);
   public static final String ISUSE = "isuse";
   public static final String UPDIRECTION = "updirection";
   public static final String DOWNDIRECTION = "downdirection";
   public static final String SPEED = "speed";
   public static final String SAMEPHASEDEDUCT = "samephasededuct";
 
   protected void initDao()
   {
   }
 
   public void save(Signalbrt transientInstance)
   {
     log.debug("saving Signalbrt instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalbrt transientInstance) {
     log.debug("update Signalbrt instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     }
   }
 
   public void delete(Signalbrt persistentInstance) {
     log.debug("deleting Signalbrt instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalbrt findById(Integer id) {
     log.debug("getting Signalbrt instance with id: " + id);
     try {
       return (Signalbrt)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signalbrt", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalbrt instance) {
     log.debug("finding Signal instance by example");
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
 
   public List findByProperty(String propertyName, Object value)
   {
     log.debug("finding Signalbrt instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Signalbrt as model where model." + 
         propertyName + "= ? order by BRTLINE";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByIsuse(Object isuse) {
     return findByProperty("isuse", isuse);
   }
 
   public List findByUpdirection(Object updirection) {
     return findByProperty("updirection", updirection);
   }
 
   public List findByDowndirection(Object downdirection) {
     return findByProperty("downdirection", downdirection);
   }
 
   public List findBySpeed(Object speed) {
     return findByProperty("speed", speed);
   }
 
   public List findBySamephasededuct(Object samephasededuct) {
     return findByProperty("samephasededuct", samephasededuct);
   }
 
   public List findAll() {
     log.debug("finding all Signalbrt instances");
     try {
       String queryString = "from Signalbrt";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalbrt merge(Signalbrt detachedInstance) {
     log.debug("merging Signalbrt instance");
     try {
       Signalbrt result = (Signalbrt)getHibernateTemplate().merge(detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalbrt instance) {
     log.debug("attaching dirty Signalbrt instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalbrt instance) {
     log.debug("attaching clean Signalbrt instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static SignalbrtDAO getFromApplicationContext(ApplicationContext ctx) {
     return (SignalbrtDAO)ctx.getBean("SignalbrtDAO");
   }
 
   public Integer findByUniqueProperty(Signalbrt instance) throws Exception {
     log.debug("finding Signalbrt instance with property: ");
     try {
       String sql = "select * from Signalbrt model where model.sigid=? and model.brtline=? and model.priority=? and model.updirection=? and model.downdirection=? and rownum<2";
 
       System.out.println(sql);
       List params = new ArrayList();
       params.add(instance.getSignal().getSigid());
       params.add(instance.getBrtline());
       params.add(instance.getPriority());
       params.add(instance.getUpdirection());
       params.add(instance.getDowndirection());
 
       int count = new CommonService().execSQLQuery(sql, params).size();
       return Integer.valueOf(count);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public boolean isRouteIdExist(Integer sigid, Integer signalbrtid, Integer brtline) throws Exception {
     log.debug("find out if signalbrtid is exist");
     boolean isExist = false;
     if (signalbrtid == null) {
       signalbrtid = Integer.valueOf(-1);
     }
     try
     {
       String sql = "select * from Signalbrt model where model.sigid = ? and model.signalbrtid != ? and model.brtline = ? and rownum < 2";
 
       System.out.println(sql);
       List params = new ArrayList();
       params.add(sigid);
       params.add(signalbrtid);
       params.add(brtline);
 
       int count = new CommonService().execSQLQuery(sql, params).size();
       if (count > 0)
         isExist = true;
     }
     catch (RuntimeException re) {
       log.error("failed to find out if signalbrtid is exist", re);
       throw re;
     }
     return isExist;
   }
 }

