 package com.smp.sysSet.dalImpl;
 
 import com.smp.sysSet.domain.Signalscheme;
 import java.sql.SQLException;
 import java.util.List;
 import org.hibernate.HibernateException;
 import org.hibernate.LockMode;
 import org.hibernate.SQLQuery;
 import org.hibernate.Session;
 import org.hibernate.SessionFactory;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateCallback;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class SignalschemeDAO extends HibernateDaoSupport
 {
   private static final Logger log = LoggerFactory.getLogger(SignalschemeDAO.class);
   public static final String NAME = "name";
   public static final String WRITECODE = "writecode";
   public static final String CONTROLMODE = "controlmode";
   public static final String SOURCETYPE = "sourcetype";
   public static final String HASWRITE = "haswrite";
   public static final String PERSONPASSMODE = "personpassmode";
 
   protected void initDao()
   {
   }
 
   public void save(Signalscheme transientInstance)
   {
     log.debug("saving Signalscheme instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(Signalscheme transientInstance) { log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     }
   }
 
   public String updateSchemeNo(Integer Sigid)
   {
     final Integer _sigid = Sigid;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call UpdateSignalSchemeNo(?)}");
         sqlQuery.setInteger(0, _sigid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public String DeleteSignalStageTable(Integer SchemeID) {
     final Integer _schemeid = SchemeID;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery("{call PROC_SignalScheme(?)}");
         sqlQuery.setInteger(0, _schemeid.intValue());
 
         sqlQuery.executeUpdate();
         return "success";
       }
     });
     return "success";
   }
 
   public void delete(Signalscheme persistentInstance) {
     log.debug("deleting Signalscheme instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public Signalscheme findById(Integer id) {
     log.debug("getting Signalscheme instance with id: " + id);
     try {
       return (Signalscheme)getHibernateTemplate().get(
         "com.smp.sysSet.domain.Signalscheme", id);
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(Signalscheme instance) {
     log.debug("finding Signalscheme instance by example");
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
     log.debug("finding Signalscheme instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalscheme as model where model.isactive=1  and model." + 
         propertyName + "= ? order by model.writecode asc";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByPropertyEx(String propertyName, Object value) {
     log.debug("finding Signalscheme instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalscheme as model where model.controlmode<> 8  and  model.controlmode<> 7  and  model.controlmode<> 9 and model.isactive=1 and model.available = 1 and model." + 
         propertyName + "= ? order by model.writecode asc";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByNoSignal(String propertyName, Object value) {
     log.debug("finding Signalscheme instance with property: " + 
       propertyName + ", value: " + value);
     try {
       String queryString = "from Signalscheme as model where  model.isactive=1 and model.available =1 and  model." + 
         propertyName + "<> ? order by model.signal.basCross.name,model.name desc";
       return getHibernateTemplate().find(queryString, value);
     } catch (RuntimeException re) {
       log.error("find by property name failed", re);
       throw re;
     }
   }
 
   public List findByName(Object name)
   {
     return findByProperty("name", name);
   }
 
   public List findByWritecode(Object writecode) {
     return findByProperty("writecode", writecode);
   }
 
   public List findByControlmode(Object controlmode) {
     return findByProperty("controlmode", controlmode);
   }
 
   public List findBySourcetype(Object sourcetype) {
     return findByProperty("sourcetype", sourcetype);
   }
 
   public List findByHaswrite(Object haswrite) {
     return findByProperty("haswrite", haswrite);
   }
 
   public List findByPersonpassmode(Object personpassmode) {
     return findByProperty("personpassmode", personpassmode);
   }
 
   public List findAll() {
     log.debug("finding all Signalscheme instances");
     try {
       String queryString = "from Signalscheme";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public Signalscheme merge(Signalscheme detachedInstance) {
     log.debug("merging Signalscheme instance");
     try {
       Signalscheme result = (Signalscheme)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(Signalscheme instance) {
     log.debug("attaching dirty Signalscheme instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(Signalscheme instance) {
     log.debug("attaching clean Signalscheme instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public Signalscheme findBySchemeno(int sigid, short controlmode, int schemeno)
   {
     log.debug("find Signalscheme by sigid, controlMode, schemeno");
     String sql = "select * from signalscheme s where s.schemeno = " + schemeno + " and s.sigid = " + sigid + " and s.controlmode = " + controlmode;
     List signalschemes = null;
     Session session = null;
     try {
       session = getHibernateTemplate().getSessionFactory().openSession();
       SQLQuery query = session.createSQLQuery(sql);
       query.addEntity(Signalscheme.class);
       signalschemes = query.list();
       log.debug("find successful");
     } catch (RuntimeException re) {
       log.error("find failed", re);
       throw re;
     } finally {
       session.close();
     }
     return (Signalscheme)signalschemes.get(0);
   }
 
   public List findByControlEx(int sigid, short controlmode) {
     log.debug("find Signalscheme by sigid, controlMode");
     List signalschemes = null;
     Session session = null;
     try {
       String queryString = "select * from Signalscheme s where s.sigid = " + sigid + " and s.controlmode = " + controlmode + " and s.isactive=1 and s.available =1";
       session = getHibernateTemplate().getSessionFactory().openSession();
       SQLQuery query = session.createSQLQuery(queryString);
       query.addEntity(Signalscheme.class);
       signalschemes = query.list();
     } catch (RuntimeException re) {
       log.error("find failed", re);
       throw re;
     } finally {
       session.close();
     }
     return signalschemes;
   }
   
   public List findModeHeaderIndex(int sigid) {
	   List signalschemes = null;
	   Session session = null;
	   try {
		   String queryString = "select * from Signalscheme s where s.sigid = "+sigid+" and s.schemeno=1";
		   session = getHibernateTemplate().getSessionFactory().openSession();
		   SQLQuery query = session.createSQLQuery(queryString);
		   query.addEntity(Signalscheme.class);
		   signalschemes = query.list();
	   }catch(RuntimeException re) {
		   System.out.println("findModeHeaderIndex Exception:"+re.toString());
		   throw re;
	   }finally {
		   session.close();
	   }
	   return signalschemes;
   }
 
   public static SignalschemeDAO getFromApplicationContext(ApplicationContext ctx)
   {
     return (SignalschemeDAO)ctx.getBean("SignalschemeDAO");
   }
 }

