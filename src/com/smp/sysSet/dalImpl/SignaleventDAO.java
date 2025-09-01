 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalevent;
 import com.smp.sysSet.serviceImpl.CommonService;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.List;
 import org.hibernate.LockMode;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignaleventDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignaleventDAO.class);
   public static final String EVENTCODE = "eventcode";
   public static final String EVENTVALUE = "eventvalue";
 
   protected void initDao()
   {
   }
 
   public void save(Signalevent transientInstance)
   {
     log.debug("saving Signalevent instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalevent transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     } }
 
   public void delete(Signalevent persistentInstance)
   {
     log.debug("deleting Signalevent instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalevent findById(Integer id) {
     log.debug("getting Signalevent instance with id: " + id);
     try {
       return (Signalevent)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signalevent", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalevent instance) {
     log.debug("finding Signalevent instance by example");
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
 
   public List find(String hql, Object[] values) {
     log.debug("finding Signalevent instance with property: " + hql);
     try {
       return getHibernateTemplate().find(hql, values);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByProperty(String propertyName, Object value) {
     log.debug("finding Signalevent instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from Signalevent as model where model." + 
         propertyName + "= ? order by model.sigid desc,model.solvetime desc,model.eventtime desc";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByDate(Object fromdate, Object todate) {
     Object[] args = { fromdate, todate };
     List rtnlist = getHibernateTemplate().find("from Signalevent as model where model.eventtime between ? and ?", args);
     if (rtnlist.size() >= 1) {
       return rtnlist;
     }
     return null;
   }
 
   public List findByEventcode(Object eventcode)
   {
     return findByProperty("eventcode", eventcode);
   }
 
   public List findByEventvalue(Object eventvalue) {
     return findByProperty("eventvalue", eventvalue);
   }
 
   public List findAll() {
     log.debug("finding all Signalevent instances");
     try {
       String queryString = "from Signalevent order by sigid desc,solvetime desc,eventtime desc";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalevent merge(Signalevent detachedInstance) {
     log.debug("merging Signalevent instance");
     try {
       Signalevent result = (Signalevent)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalevent instance) {
     log.debug("attaching dirty Signalevent instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalevent instance) {
     log.debug("attaching clean Signalevent instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public List<Signalevent> FindByCondition(Date fromdate, Date todate) { Object[] args = { fromdate, todate };
     List rtnlist = getHibernateTemplate().find("from Signalevent as model where model.eventtime >= ? and model.eventtime <= ?", args);
     if (rtnlist.size() >= 1) {
       return rtnlist;
     }
     return null;
   }
 
   public List<Signalevent> FindByType(int no, int childno)
   {
     if (childno == 0) {
       Object[] args = { Integer.valueOf(no) };
       List rtnlist = getHibernateTemplate().find("from Signalevent as model where model.eventno= ? order by model.solvetime desc,model.eventtime desc", args);
       if (rtnlist.size() >= 1) {
         return rtnlist;
       }
       return new ArrayList(0);
     }
 
     Object[] args = { Integer.valueOf(no), Integer.valueOf(childno) };
     List rtnlist = getHibernateTemplate().find("from Signalevent as model where model.eventno= ? and model.eventchildno = ? order by model.solvetime desc,model.eventtime desc", args);
     if (rtnlist.size() >= 1) {
       return rtnlist;
     }
     return new ArrayList(0);
   }
 
   public static SignaleventDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignaleventDAO)ctx.getBean("SignaleventDAO");
   }
 
   public int IsCanInsert(int sigid, int eventno, int eventchildno, String eventContent, Date eventTime) throws Exception
   {
     String sql = "select * from signalevent t where t.sigid=? and t.eventno=? and t.eventchildno = ? and t.eventcontent = ? and t.eventtime = ? ";
     List params = new ArrayList();
     params.add(Integer.valueOf(sigid));
     params.add(Integer.valueOf(eventno));
     params.add(Integer.valueOf(eventchildno));
     params.add(eventContent);
     params.add(eventTime);
     int count = new CommonService().execSQLQuery(sql, params).size();
     return count;
   }
 }

