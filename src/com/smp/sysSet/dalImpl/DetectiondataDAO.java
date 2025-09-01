package com.smp.sysSet.dalImpl;

import com.smp.common.Common;
import com.smp.sysSet.domain.Detectiondata;
import com.smp.sysSet.serviceImpl.CommonService;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.HibernateTemplate;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

public class DetectiondataDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory.getLogger(DetectiondataDAO.class);
	public static final String DIRECTION = "direction";
	public static final String SPEED = "speed";
	public static final String FLOW = "flow";
	public static final String OCCUPANCY = "occupancy";
	public static final String DENSITY = "density";
	public static final String VEHICLELENGTH = "vehiclelength";
	public static final String VEHICLETIMESPAN = "vehicletimespan";
	public static final String BIGVEHICLE = "bigvehicle";
	public static final String MIDDLEVEHICLE = "middlevehicle";
	public static final String SMALLVEHICLE = "smallvehicle";

	protected void initDao() {
	}

	public void save(Detectiondata transientInstance) {
		log.debug("saving Detectiondata instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void update(Detectiondata transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(Detectiondata persistentInstance) {
		log.debug("deleting Detectiondata instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public Detectiondata findById(Integer id) {
		log.debug("getting Detectiondata instance with id: " + id);
		try {
			return (Detectiondata) getHibernateTemplate().get("com.smp.sysSet.domain.Detectiondata", id);
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(Detectiondata instance) {
		log.debug("finding Detectiondata instance by example");
		try {
			List results = getHibernateTemplate().findByExample(instance);
			log.debug("find by example successful, result size: " + results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	public List findByProperty(String propertyName, Object value) {
		log.debug("finding Detectiondata instance with property: " + propertyName + ", value: " + value);
		try {
			String queryString = "from Detectiondata as model where model." + propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findByDirection(Object direction) {
		return findByProperty("direction", direction);
	}

	public List findBySpeed(Object speed) {
		return findByProperty("speed", speed);
	}

	public List findByFlow(Object flow) {
		return findByProperty("flow", flow);
	}

	public List findByOccupancy(Object occupancy) {
		return findByProperty("occupancy", occupancy);
	}

	public List findByDensity(Object density) {
		return findByProperty("density", density);
	}

	public List findByVehiclelength(Object vehiclelength) {
		return findByProperty("vehiclelength", vehiclelength);
	}

	public List findByVehicletimespan(Object vehicletimespan) {
		return findByProperty("vehicletimespan", vehicletimespan);
	}

	public List findByBigvehicle(Object bigvehicle) {
		return findByProperty("bigvehicle", bigvehicle);
	}

	public List findByMiddlevehicle(Object middlevehicle) {
		return findByProperty("middlevehicle", middlevehicle);
	}

	public List findBySmallvehicle(Object smallvehicle) {
		return findByProperty("smallvehicle", smallvehicle);
	}

	public List findAll() {
		log.debug("finding all Detectiondata instances");
		try {
			String queryString = "from Detectiondata";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public Detectiondata merge(Detectiondata detachedInstance) {
		log.debug("merging Detectiondata instance");
		try {
			Detectiondata result = (Detectiondata) getHibernateTemplate().merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(Detectiondata instance) {
		log.debug("attaching dirty Detectiondata instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(Detectiondata instance) {
		log.debug("attaching clean Detectiondata instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public static DetectiondataDAO getFromApplicationContext(ApplicationContext ctx) {
		return (DetectiondataDAO) ctx.getBean("DetectiondataDAO");
	}

	@SuppressWarnings("unchecked")
	public List GetDetail(String sigids, String fromdate, String todate) {
		final String fsigids = sigids;
		final String ffromdate = fromdate;
		final String ftodate = todate;

		return (List) getHibernateTemplate().execute(new HibernateCallback() {
			@SuppressWarnings("deprecation")
			public Object doInHibernate(Session session) throws HibernateException, SQLException {
				Connection conn = null;
				CallableStatement call = null;
				ResultSet rs = null;
				List data = new ArrayList();
				try {
					conn = session.connection();
					String procedure = "{call pag_DetectionDataStatistics.p_GetDetails(?,?,?,?)}";
					call = conn.prepareCall(procedure);
					call.setString(1, fsigids);
					call.setString(2, ffromdate);
					call.setString(3, ftodate);
					call.registerOutParameter(4, -10);
					call.execute();
					rs = (ResultSet) call.getObject(4);
					data = Common.ResultSetToListStr(rs);
					if (rs != null)
						rs.close();
					if (call != null)
						call.close();
					if (conn != null)
						conn.close();
				} catch (SQLException localSQLException) {
				}
				return data;
			}
		});
	}

//   public List<Object[]> GetDetailQuery(String sigids, String fromdate, String todate, int page, int rows) throws Exception {
//     String sql = "select c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid where a.sigid in (" + 
//       sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd hh24:mi:ss') and to_date('" + todate + "','yyyy-mm-dd hh24:mi:ss')) and  a.isqueuelength = 0 order by c.name asc,time desc ";
//     return new CommonService().execSQLQuery(sql, page, rows);
//   }

	public List<Object[]> GetDetailQuery(String sigids, String fromdate, String todate, int page, int rows)
			throws Exception {
		// String sql = "select
		// c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from
		// detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on
		// b.crossid=c.crossid where a.sigid in (" +
		// sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd
		// hh24:mi:ss') and to_date('" + todate + "','yyyy-mm-dd hh24:mi:ss')) and
		// a.isqueuelength = 0 order by c.name asc,time desc ";

		String sql = "select to_char(a.time, 'yyyy-MM-dd hh24') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, count(*) as total "
				+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
				+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
				+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
				+ "group by to_char(time,'yyyy-MM-dd hh24'), c.name, a.direction, a.vlane order by time desc";

		return new CommonService().execSQLQuery(sql, page, rows);
	}

	// mode: default mode=0, original; minute mode=1, minute data; hour mode=2, hour
	// data
	public List<Object[]> GetDetailQueryByMode(String sigids, String fromdate, String todate, int page, int rows,
			int mode) throws Exception {
		String sql = "select to_char(a.time, 'yyyy-MM-dd hh24:mi:ss') as time,c.name,a.direction,a.speed,a.occupancy,a.density,a.flow, a.vlane, a.detectno from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid where a.sigid in ("
				+ sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd hh24:mi:ss') and to_date('"
				+ todate + "','yyyy-mm-dd hh24:mi:ss')) and  a.isqueuelength = 0 order by c.name asc,time desc ";
		// String sql = "select a.time as
		// time,c.name,a.direction,a.speed,a.occupancy,a.density,a.flow, a.vlane,
		// a.detectno from detectiondata a join signal b on a.sigid=b.sigid join
		// bas_cross c on b.crossid=c.crossid where a.sigid in (" +
		// sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd
		// hh24:mi:ss') and to_date('" + todate + "','yyyy-mm-dd hh24:mi:ss')) and
		// a.isqueuelength = 0 order by c.name asc,time desc ";
		if (mode == 1) {
			sql = "select to_char(a.time, 'yyyy-MM-dd hh24:mi') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, a.detectno,  count(*) as total  "
					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), c.name, a.direction, a.vlane, a.detectno order by time desc";
		} else if (mode == 2) {
			sql = "select to_char(a.time, 'yyyy-MM-dd hh24') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, a.detectno, count(*) as total  "
					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24'), c.name, a.direction, a.vlane, a.detectno order by time desc";
		}
		return new CommonService().execSQLQuery(sql, page, rows);
	}

	public List<Object[]> GetDetailQueryWithMinute(String sigids, String fromdate, String todate, int page, int rows)
			throws Exception {
		// String sql = "select
		// c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from
		// detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on
		// b.crossid=c.crossid where a.sigid in (" +
		// sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd
		// hh24:mi:ss') and to_date('" + todate + "','yyyy-mm-dd hh24:mi:ss')) and
		// a.isqueuelength = 0 order by c.name asc,time desc ";

		String sql = "select to_char(a.time, 'yyyy-MM-dd hh24:mi') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, count(*) as total "
				+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
				+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
				+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
				+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), c.name, a.direction, a.vlane order by time desc";

		return new CommonService().execSQLQuery(sql, page, rows);
	}

	public List<Object[]> GetDetailAsType(String sigids, String fromdate, String todate, int type) throws Exception {
		String sql = "";
		if (type == 1)// hour data
		{
			sql = "select to_char(a.time, 'yyyy-MM-dd hh24') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, count(*) as total, a.detectno "
					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24'), c.name, a.direction, a.vlane, a.detectno order by time desc";
		}
		if (type == 2)// minute data
		{
			sql = "select to_char(a.time, 'yyyy-MM-dd hh24:mi') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, count(*) as total, a.detectno "
					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), c.name, a.direction, a.vlane, a.detectno order by time desc";
		}

		return new CommonService().execSQLQuery(sql, null);
	}

	public List<Object[]> GetDetailAsType1(String sigids, String fromdate, String todate) throws Exception {
		String sql = "";
		// if(type==2)// minute data
		{
			sql = "select to_char(a.time, 'yyyy-MM-dd hh24:mi') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, count(*) as total, a.detectno "
					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), c.name, a.direction, a.vlane, a.detectno order by time desc";
		}

		return new CommonService().execSQLQuery(sql, null);
	}
//   public int GetDetailQueryTotal(String sigids, String fromdate, String todate)
//     throws Exception
//   {
//     String sql = "select c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid where a.sigid in (" + 
//       sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd hh24:mi:ss') and to_date('" + todate + "','yyyy-mm-dd hh24:mi:ss'))  order by c.name asc,time desc ";
//     int size = new CommonService().execSQLQuery(sql, null).size();
//     return size;
//   }

	public int GetDetailQueryTotal(String sigids, String fromdate, String todate) throws Exception {
		// String sql = "select
		// c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from
		// detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on
		// b.crossid=c.crossid where a.sigid in (" +
		// sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd
		// hh24:mi:ss') and to_date('" + todate + "','yyyy-mm-dd hh24:mi:ss')) order by
		// c.name asc,time desc ";

		String sql = "select to_char(time, 'yyyy-MM-dd hh24') as time, direction, vlane, count(*) as total "
				+ "from DETECTIONDATA a " + "where a.sigid in (" + sigids + ") and " + "(time between to_date('"
				+ fromdate + "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) " +
				// "group by to_char(time,'yyyy-MM-dd hh24:mi'), direction, vlane order by time
				// desc";
				"group by to_char(time,'yyyy-MM-dd hh24'), direction, vlane order by time desc";
		// System.out.println(sql);
		int size = new CommonService().execSQLQuery(sql, null).size();
		return size;
	}

	// mode: default mode=0, original; minute mode=1, minute data; hour mode=2, hour
	// data
	public List<Object[]> GetDetailQueryMaxCountsByMode2(String sigids, String fromdate, String todate, int mode, int reqnums)
			throws Exception {
		String sql = "select * from (SELECT to_char(a.time, 'yyyy-MM-dd hh24:mi:ss') as time,c.name,a.direction,a.speed,a.occupancy,a.density,a.flow, a.vlane, a.detectno,ROW_NUMBER() OVER(PARTITION BY a.detectno ORDER BY a.detectno, a.flow desc) AS num"+
				" from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid where a.sigid in ("
								+ sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd hh24:mi:ss') and to_date('"
								+ todate + "','yyyy-mm-dd hh24:mi:ss')) and  a.isqueuelength = 0 ) where num<="+reqnums;
//		if (mode == 1) {
//			sql = "select * from (select to_char(a.time, 'yyyy-MM-dd hh24:mi') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, a.detectno,  count(*) as total  "
//					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
//					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
//					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
//					+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), c.name, a.direction, a.vlane, a.detectno order by a.flow desc) where rownum<=" + reqnums;
//		} else if (mode == 2) {
//			sql = "select * from (select to_char(a.time, 'yyyy-MM-dd hh24') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, a.detectno, count(*) as total  "
//					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
//					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
//					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
//					+ "group by to_char(time,'yyyy-MM-dd hh24'), c.name, a.direction, a.vlane, a.detectno order by a.flow desc) where rownum<=" + reqnums;
//		}
		return new CommonService().execSQLQuery(sql, null);
	}
	public List<Object[]> GetDetailQueryMaxCountsByMode(String sigids, String fromdate, String todate, int mode, int reqnums)
			throws Exception {
		String sql = "select * from (select to_char(a.time, 'yyyy-MM-dd hh24:mi:ss') as time,c.name,a.direction,a.speed,a.occupancy,a.density,a.flow, a.vlane, a.detectno from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid where a.sigid in ("
				+ sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd hh24:mi:ss') and to_date('"
				+ todate + "','yyyy-mm-dd hh24:mi:ss')) and  a.isqueuelength = 0 order by a.flow desc) where rownum<=" + reqnums;
		if (mode == 1) {
			sql = "select * from (select to_char(a.time, 'yyyy-MM-dd hh24:mi') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, a.detectno,  count(*) as total  "
					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), c.name, a.direction, a.vlane, a.detectno order by a.flow desc) where rownum<=" + reqnums;
		} else if (mode == 2) {
			sql = "select * from (select to_char(a.time, 'yyyy-MM-dd hh24') as time, c.name, a.direction, round(avg(a.speed),2) as speed, round(avg(a.occupancy),2) as occupancy, round(avg(a.density),2) as density, sum(a.flow) as flow, a.vlane, a.detectno, count(*) as total  "
					+ "from DETECTIONDATA a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid "
					+ "where a.sigid in (" + sigids + ") and " + "(time between to_date('" + fromdate
					+ "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24'), c.name, a.direction, a.vlane, a.detectno order by a.flow desc) where rownum<=" + reqnums;
		}
		return new CommonService().execSQLQuery(sql, null);
		
//		String sql = "select * from (select c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid where a.sigid in ("
//				+ sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd hh24:mi:ss') and to_date('"
//				+ todate + "','yyyy-mm-dd hh24:mi:ss'))  order by a.flow desc) where rownum<=" + reqnums;
//		if (mode == 1) {// minute
//			sql = "select * from (select to_char(time, 'yyyy-MM-dd hh24:mi') as time, direction, vlane, count(*) as total "
//					+ "from DETECTIONDATA a " + "where a.sigid in (" + sigids + ") and " + "(time between to_date('"
//					+ fromdate + "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
//					+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), direction, vlane order by a.flow desc) where rownum<=" + reqnums;
//		} else if (mode == 2) {// hour
//			sql = "select * from (select to_char(time, 'yyyy-MM-dd hh24') as time, direction, vlane, count(*) as total "
//					+ "from DETECTIONDATA a " + "where a.sigid in (" + sigids + ") and " + "(time between to_date('"
//					+ fromdate + "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
//					+ "group by to_char(time,'yyyy-MM-dd hh24'), direction, vlane order by a.flow desc) where rownum<=" + reqnums;
//		}
//		int size = new CommonService().execSQLQuery(sql, null).size();
//		return size;
	}

	// mode: default mode=0, original; minute mode=1, minute data; hour mode=2, hour
	// data
	public int GetDetailQueryTotalByMode(String sigids, String fromdate, String todate, int mode) throws Exception {
		String sql = "select c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on b.crossid=c.crossid where a.sigid in ("
				+ sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd hh24:mi:ss') and to_date('"
				+ todate + "','yyyy-mm-dd hh24:mi:ss'))  order by c.name asc,time desc ";
		if (mode == 1) {// minute
			sql = "select to_char(time, 'yyyy-MM-dd hh24:mi') as time, direction, vlane, count(*) as total "
					+ "from DETECTIONDATA a " + "where a.sigid in (" + sigids + ") and " + "(time between to_date('"
					+ fromdate + "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24:mi'), direction, vlane order by time desc";
		} else if (mode == 2) {// hour
			sql = "select to_char(time, 'yyyy-MM-dd hh24') as time, direction, vlane, count(*) as total "
					+ "from DETECTIONDATA a " + "where a.sigid in (" + sigids + ") and " + "(time between to_date('"
					+ fromdate + "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) "
					+ "group by to_char(time,'yyyy-MM-dd hh24'), direction, vlane order by time desc";
		}
		int size = new CommonService().execSQLQuery(sql, null).size();
		return size;
	}

	public int GetDetailQueryTotalWithMinute(String sigids, String fromdate, String todate) throws Exception {
		// String sql = "select
		// c.name,a.time,a.direction,a.speed,a.occupancy,a.density,a.flow from
		// detectiondata a join signal b on a.sigid=b.sigid join bas_cross c on
		// b.crossid=c.crossid where a.sigid in (" +
		// sigids + ") and (time between to_date('" + fromdate + "','yyyy-mm-dd
		// hh24:mi:ss') and to_date('" + todate + "','yyyy-mm-dd hh24:mi:ss')) order by
		// c.name asc,time desc ";

		String sql = "select to_char(time, 'yyyy-MM-dd hh24:mi') as time, direction, vlane, count(*) as total "
				+ "from DETECTIONDATA a " + "where a.sigid in (" + sigids + ") and " + "(time between to_date('"
				+ fromdate + "', 'yyyy-MM-dd hh24:mi:ss') and to_date('" + todate + "', 'yyyy-MM-dd hh24:mi:ss')) " +
				// "group by to_char(time,'yyyy-MM-dd hh24:mi'), direction, vlane order by time
				// desc";
				"group by to_char(time,'yyyy-MM-dd hh24:mi'), direction, vlane order by time desc";
		// System.out.println(sql);
		int size = new CommonService().execSQLQuery(sql, null).size();
		return size;
	}

	public List Query(String sigids, Date fromdate, Date todate) {
		final Date ffromdate = fromdate;
		final Date ftodate = todate;

		return (List) getHibernateTemplate().execute(new HibernateCallback() {
			public Object doInHibernate(Session session) throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("select * from DetectionData where (time between ? and ?) ");
				sqlQuery.setParameter(1, ffromdate);
				sqlQuery.setParameter(2, ftodate);

				sqlQuery.executeUpdate();
				return sqlQuery.addEntity(Detectiondata.class).list();
			}
		});
	}

	@SuppressWarnings("unchecked")
	public List GetPeriod(String sigids, String fromdate, String todate) {
		final String fsigids = sigids;
		final String ffromdate = fromdate;
		final String ftodate = todate;

		return (List) getHibernateTemplate().execute(new HibernateCallback() {
			@SuppressWarnings("deprecation")
			public Object doInHibernate(Session session) throws HibernateException, SQLException {
				Connection conn = null;
				CallableStatement call = null;
				ResultSet rs = null;
				List data = new ArrayList();
				try {
					conn = session.connection();
					System.out.println("sigid=" + fsigids + " fromdate:" + ffromdate + " todate:" + ftodate);
					String procedure = "{call pag_DetectionDataStatistics.p_Direction(?,?,?,?)}";
					call = conn.prepareCall(procedure);
					call.setString(1, fsigids);
					call.setString(2, ffromdate);
					call.setString(3, ftodate);
					call.registerOutParameter(4, -10);
					call.execute();
					rs = (ResultSet) call.getObject(4);

					data = Common.ResultSetToList(rs);
					if (rs != null)
						rs.close();
					if (call != null)
						call.close();
					if (conn != null)
						conn.close();
				} catch (SQLException localSQLException) {
				}
				return data;
			}
		});
	}
}
