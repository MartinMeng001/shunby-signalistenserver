 package com.smp.sysSet.dalImpl;
 
 import com.smp.common.ApplicationContextFactory;
 import com.smp.sysSet.dal.IBasCrossDAO;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.BasRegion;
 import java.sql.SQLException;
 import java.util.List;
 import org.hibernate.HibernateException;
 import org.hibernate.LockMode;
 import org.hibernate.Query;
 import org.hibernate.SQLQuery;
 import org.hibernate.Session;
 import org.slf4j.Logger;
 import org.slf4j.LoggerFactory;
 import org.springframework.context.ApplicationContext;
 import org.springframework.orm.hibernate3.HibernateCallback;
 import org.springframework.orm.hibernate3.HibernateTemplate;
 import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
 
 public class BasCrossDAO extends HibernateDaoSupport
   implements IBasCrossDAO
 {
   private static final Logger log = LoggerFactory.getLogger(BasCrossDAO.class);
   public static final String NAME = "name";
   public static final String CODE = "code";
   public static final String SHAPE = "shape";
   public static final String LONGTITUDE = "longtitude";
   public static final String LATITUDE = "latitude";
   public static final String LENGTH = "length";
   public static final String ISVALID = "isvalid";
   public static final String ISACTIVE = "isactive";
 
   protected void initDao()
   {
   }
 
   public void save(BasCross transientInstance)
   {
     log.debug("saving BasCross instance");
     try {
       getHibernateTemplate().save(transientInstance);
       log.debug("save successful");
     } catch (RuntimeException re) {
       log.error("save failed", re);
       throw re;
     }
   }
 
   public void update(BasCross transientInstance) {
     log.debug("update Trouble instance");
     try {
       getHibernateTemplate().update(transientInstance);
       log.debug("update successful");
     } catch (RuntimeException re) {
       log.error("update  failed", re);
       throw re;
     }
   }
 
   public void delete(BasCross persistentInstance) {
     log.debug("deleting BasCross instance");
     try {
       getHibernateTemplate().delete(persistentInstance);
 
       log.debug("delete successful");
     } catch (RuntimeException re) {
       log.error("delete failed", re);
       throw re;
     }
   }
 
   public void deleteChannel(Integer CrossID) {
     final Integer _crossid = CrossID;
     getHibernateTemplate().execute(new HibernateCallback()
     {
       public Object doInHibernate(Session session) throws HibernateException, SQLException {
         SQLQuery sqlQuery = session.createSQLQuery(" delete from bas_channelization where crossid=?  ");
         sqlQuery.setInteger(0, _crossid.intValue());
         return Integer.valueOf(sqlQuery.executeUpdate());
       }
     });
   }
 
   public BasCross findById(int id) {
     log.debug("getting BasCross instance with id: " + id);
     try {
       return (BasCross)getHibernateTemplate().get(
         "com.smp.sysSet.domain.BasCross", Integer.valueOf(id));
     }
     catch (RuntimeException re) {
       log.error("get failed", re);
       throw re;
     }
   }
 
   public List findByExample(BasCross instance) {
     log.debug("finding BasCross instance by example");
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
     log.debug("finding BasCross instance with property: " + propertyName + 
       ", value: " + value);
     try {
       String queryString = "from BasCross as model where model." + 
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
 
   public List findByCode(Object code) {
     return findByProperty("code", code);
   }
 
   public List findByShape(Object shape) {
     return findByProperty("shape", shape);
   }
 
   public List findByLongtitude(Object longtitude) {
     return findByProperty("longtitude", longtitude);
   }
 
   public List findByLatitude(Object latitude) {
     return findByProperty("latitude", latitude);
   }
 
   public List findByLength(Object length) {
     return findByProperty("length", length);
   }
 
   public List findByIsvalid(Object isvalid) {
     return findByProperty("isvalid", isvalid);
   }
 
   public List findByIsactive(Object isactive) {
     return findByProperty("isactive", isactive);
   }
 
   public List findAll() {
     log.debug("finding all BasCross instances where instances.isactive=1 order by instances.name desc");
     try {
       //String queryString = "from BasCross as instances where instances.isactive=1";
       String queryString = "from BasCross as instances";
       return getHibernateTemplate().find(queryString);
     } catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findAllWithSignal() { log.debug("finding all BasCross with signal");
     try {
       String queryString = "select b.*, a.*  from bas_cross a join signal b on a.crossid=b.crossid  where a.isactive=1 and b.isactive=1 and a.isown= 1 order by a.name desc";
 
       return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Find(queryString, 5);
     }
     catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     } }
 
   public List findAllWithSbAndOwnSignal()
   {
     log.debug("finding all BasCross with signal");
     try {
       String queryString = "select b.*, a.*  from bas_cross a join signal b on a.crossid=b.crossid  where a.isactive=1 and b.isactive=1 order by a.name desc";
 
       return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Find(queryString, 5);
     }
     catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
   public List findByIDS(String ids) {
     log.debug("finding all BasCross with signal");
     try {
       String queryString = "select a.* from bas_cross a where a.crossid in (" + ids + ")";
       return CommonDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).Find(queryString, 19);
     }
     catch (RuntimeException re) {
       log.error("find all failed", re);
       throw re;
     }
   }
 
//   public List findByRegionID(int id) { 
//           log.debug("finding all Signal from region");
//     try
//     {
//       final int regionid = id;
//       String queryString = "select a.*,c.* from bas_cross a  join bas_regionandcross r on a.crossid = r.crossid join bas_region c on  r.id = c.id where a.isactive=1 and c.isactive=1 and c.id=:regionid";
// 
//       return (List)getHibernateTemplate().execute(new HibernateCallback()
//       {
//         public Object doInHibernate(Session session) throws HibernateException, SQLException
//         {
//           return session.createSQLQuery("select {a.*},{c.*} from bas_cross a  join bas_regionandcross r on a.crossid = r.crossid join bas_region c on  r.id = c.id where a.isactive=1 and c.isactive=1 and c.id=:regionid").addEntity("a", BasCross.class).addEntity("c", BasRegion.class).setInteger("regionid", regionid).list();
//         }
//       });
//     }
//     catch (RuntimeException re) {
//       log.error("find all failed", re);
//       throw re;
//     } }
   public List<Object[]> findByRegionID(int id) {
	    log.debug("finding all Signal from region: {}", id);
	    try {
	        // 优化的原生SQL查询
	        String sql = "SELECT {c.*}, {r.*} FROM bas_cross c " +
	                    "INNER JOIN bas_regionandcross rc ON c.crossid = rc.crossid " +
	                    "INNER JOIN bas_region r ON rc.id = r.id " +
	                    "WHERE c.isactive = 1 AND r.isactive = 1 AND r.id = :regionId";
	        
	        return (List<Object[]>) getHibernateTemplate().execute(new HibernateCallback() {
	            public Object doInHibernate(Session session) throws HibernateException {
	                return session.createSQLQuery(sql)
	                             .addEntity("c", BasCross.class)
	                             .addEntity("r", BasRegion.class)
	                             .setParameter("regionId", id)
	                             .list();
	            }
	        });
	    }
	    catch (RuntimeException re) {
	        log.error("find by region failed for id: " + id, re);
	        throw re;
	    }
	}
 
   public BasCross merge(BasCross detachedInstance) {
     log.debug("merging BasCross instance");
     try {
       BasCross result = (BasCross)getHibernateTemplate().merge(
         detachedInstance);
       log.debug("merge successful");
       return result;
     } catch (RuntimeException re) {
       log.error("merge failed", re);
       throw re;
     }
   }
 
   public void attachDirty(BasCross instance) {
     log.debug("attaching dirty BasCross instance");
     try {
       getHibernateTemplate().saveOrUpdate(instance);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public void attachClean(BasCross instance) {
     log.debug("attaching clean BasCross instance");
     try {
       getHibernateTemplate().lock(instance, LockMode.NONE);
       log.debug("attach successful");
     } catch (RuntimeException re) {
       log.error("attach failed", re);
       throw re;
     }
   }
 
   public static BasCrossDAO getFromApplicationContext(ApplicationContext ctx) { return (BasCrossDAO)ctx.getBean("BasCrossDAO"); }
 
 }

