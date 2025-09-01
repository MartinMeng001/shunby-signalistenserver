 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.BasVideo;
 import java.util.List;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasVideoDao extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(BasVideoDao.class);
 
   protected void initDao()
   {
   }
 
   public List<BasVideo> FindById(Integer id) throws Exception
   {
     log.debug("finding BasVideo instance with bascrossid");
     try {
       BasCross cross = new BasCross();
       cross.setCrossid(id);
       String queryString = "from BasVideo as model where model.basCross = ? ";
       return getHibernateTemplate().find(queryString, cross);
     }
     catch (RuntimeException re) {
       log.error("find by BasVideo  failed", re);
       throw re;
     }
   }
 
   public void Update(BasVideo persistentInstance) throws Exception {
     log.debug("saving BasVideo instance");
     try {
       getHibernateTemplate().update(persistentInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public static BasVideoDao getFromApplicationContext(ApplicationContext ctx)
   {
     return (BasVideoDao)ctx.getBean("BasVideoDao");
   }
 }

