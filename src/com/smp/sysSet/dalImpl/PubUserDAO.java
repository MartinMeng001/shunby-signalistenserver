 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.PubUser;
 import java.math.BigDecimal;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class PubUserDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(PubUserDAO.class);
   public static final String LOGINNAME = "loginname";
   public static final String PWD = "pwd";
   public static final String ORGNAME = "orgname";
   public static final String EMPNAME = "empname";
   public static final String CONTACTDETAIL = "contactdetail";
   public static final String REMARK = "remark";
 
   protected void initDao()
   {
   }
 
   public void save(PubUser transientInstance)
   {
     log.debug("saving PubUser instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(PubUser transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(PubUser persistentInstance)
   {
     log.debug("deleting PubUser instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public PubUser findById(BigDecimal id) {
     log.debug("getting PubUser instance with id: " + id);
     try {
       return (PubUser)getHibernateTemplate().get(
         "com.smp.sysSet.domain.PubUser", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(PubUser instance) {
     log.debug("finding PubUser instance by example");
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
     log.debug("finding PubUser instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from PubUser as model where model." + 
         propertyName + "= ?";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByLoginname(Object loginname) {
     return findByProperty("loginname", loginname);
   }
 
   public List findByPwd(Object pwd) {
     return findByProperty("pwd", pwd);
   }
 
   public List findByOrgname(Object orgname) {
     return findByProperty("orgname", orgname);
   }
 
   public List findByEmpname(Object empname) {
     return findByProperty("empname", empname);
   }
 
   public List findByContactdetail(Object contactdetail) {
     return findByProperty("contactdetail", contactdetail);
   }
 
   public List findByRemark(Object remark) {
     return findByProperty("remark", remark);
   }
 
   public List findAll() {
     log.debug("finding all PubUser instances");
     try {
       String queryString = "from PubUser";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public PubUser merge(PubUser detachedInstance) {
     log.debug("merging PubUser instance");
     try {
       PubUser result = (PubUser)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(PubUser instance) {
     log.debug("attaching dirty PubUser instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(PubUser instance) {
     log.debug("attaching clean PubUser instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static PubUserDAO getFromApplicationContext(ApplicationContext ctx) {
     return (PubUserDAO)ctx.getBean("PubUserDAO");
   }
 }

