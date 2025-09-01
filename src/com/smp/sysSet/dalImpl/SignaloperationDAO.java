 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signaloperation;
 import java.util.List;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaloperationDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaloperationDAO.class);
   public static final String CODE = "code";
   public static final String TYPE = "type";
   public static final String FEATURE = "feature";
   public static final String DIRECTION = "direction";
   public static final String LENGTHTOCROSS = "lengthtocross";
   public static final String HASWRITE = "haswrite";
 
   protected void initDao()
   {
   }
 
   public List<Signaloperation> FindAll()
     throws Exception
   {
     log.debug("findall Signaloperation ");
     try
     {
       String queryString = "from Signaloperation as model";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find  failed", re);
       throw re;
     }
   }
 
   public void Update(Signaloperation signaloperation) throws Exception
   {
     log.debug("update Signaloperation instance");
     try {
       getHibernateTemplate().update(signaloperation);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     }
   }
 
   public static SignaloperationDAO getFromApplicationContext(ApplicationContext ctx) {
     return (SignaloperationDAO)ctx.getBean("SignaloperationDAO");
   }
 }

