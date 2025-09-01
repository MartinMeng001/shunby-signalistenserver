package com.smp.sysSet.dalImpl;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import oracle.jdbc.internal.OracleTypes;

import org.hibernate.Hibernate;
import org.hibernate.HibernateException;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.common.Common;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasHoliday;
import com.smp.sysSet.domain.BasSpecialperiod;
import com.smp.sysSet.domain.Coordinationcorss;
import com.smp.sysSet.domain.Coordinationperiod;
import com.smp.sysSet.domain.Coordinationperiodcontrol;
import com.smp.sysSet.domain.Coorregionperiod;
import com.smp.sysSet.domain.Coorregionperiodcontrol;
import com.smp.sysSet.domain.Signal;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.domain.Stagetable;

@SuppressWarnings("unchecked")
public class CommonDAO extends HibernateDaoSupport {

	protected void initDao() {
		// do nothing
	}
	
	public void Execute(String sql) {
		final String fsql = sql;
		this.getHibernateTemplate().execute(new HibernateCallback() {
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				session.createSQLQuery(fsql).executeUpdate();
				return null;
			}
		});
	}

	public void ExecuteSQLParams(String lsql, List<Object> lparams) {  
		final String sql = lsql;
		final List<Object> params = lparams;
		this.getHibernateTemplate().execute(new HibernateCallback() { 
                        @Override
			public Object doInHibernate(final Session session)
					throws HibernateException, SQLException { 
				final SQLQuery query = session.createSQLQuery(sql);  

				if (params != null) {
					for (int i = 0; i < params.size(); i++) {
						query.setParameter(i, params.get(i));
					}
				}
				query.executeUpdate();
				return null;
			}
		});
	}
	
	public Object FindObject(String sql, int Type) {
		final String fsql = sql;
		final int fType = Type;
		return (Object) this.getHibernateTemplate().execute(
				new HibernateCallback() {
                                        @Override
					public Object doInHibernate(Session session)
							throws HibernateException, SQLException {
						switch (fType) {
			            	case 1:  return session.createSQLQuery(fsql).addEntity(Signal.class).list().get(0);	
			            	case 2:  return session.createSQLQuery(fsql).addEntity(Signal.class).list().get(0);	
			            	case 3:  return session.createSQLQuery(fsql).addEntity(Signal.class).list().get(0);	
			            	case 5:  return session.createSQLQuery(fsql).addEntity(BasCross.class).list().get(0);	            	
			            	default: return session.createSQLQuery(fsql).list().get(0);
		            	}	

					}
				});
	}
	
	public List Find(String sql,int Type) {
		final String fsql = sql;
		final int fType=Type;
		return (List) this.getHibernateTemplate().execute(
				new HibernateCallback() {
					@SuppressWarnings("deprecation")
					public Object doInHibernate(Session session)
							throws HibernateException, SQLException {
						switch (fType) {
			            	case 1:  return session.createSQLQuery(fsql).addEntity(Signal.class).list();	
			            	case 2:  return session.createSQLQuery(fsql).addEntity(Signal.class).list();	
			            	case 3:  return session.createSQLQuery(fsql).addEntity(Signal.class).list();	
			            	case 9:  return session.createSQLQuery(fsql).addScalar("speed",Hibernate.DOUBLE).list();
			            	case 5:  return session.createSQLQuery(fsql).addEntity("a",BasCross.class).addEntity("b",Signal.class).list();	 
			            	case 11:  return session.createSQLQuery(fsql).addEntity(Signaldayschedule.class).list();
			            	
			            	case 12:  return session.createSQLQuery(fsql).addEntity(Coordinationcorss.class).list();
			            	case 13:  return session.createSQLQuery(fsql).addEntity(Coordinationperiod.class).list();
			            	case 14:  return session.createSQLQuery(fsql).addEntity(Coordinationperiodcontrol.class).list();
			            	case 15:  return session.createSQLQuery(fsql).addEntity(Stagetable.class).list();
			            	case 16:  return session.createSQLQuery(fsql).addEntity("e",Coordinationperiodcontrol.class).addEntity("s",Signal.class).list();
			            	case 17:  return session.createSQLQuery(fsql).addEntity("a",Coorregionperiod.class).list();
			            	case 18:  return session.createSQLQuery(fsql).addEntity("e",Coorregionperiodcontrol.class).addEntity("s",Signal.class).list();
			            	case 19:  return session.createSQLQuery(fsql).addEntity("a",BasCross.class).list();	
			            	case 20: return session.createSQLQuery(fsql).addEntity(BasHoliday.class).list();
			            	case 21: return session.createSQLQuery(fsql).addEntity(BasSpecialperiod.class).list();
			                default: return session.createSQLQuery(fsql).list();
						}
					}
				});
	}

	public List AnalysisPeriod(String sigids, String grouptype,
			String fromdate, String todate) {

		final String fsigids= sigids; 
		final String fgrouptype=grouptype;
		final String ffromdate=fromdate;
		final String ftodate=todate;

		return (List) this.getHibernateTemplate().execute(
				new HibernateCallback() {
					@SuppressWarnings("deprecation")
                                        @Override
					public Object doInHibernate(Session session)
							throws HibernateException, SQLException {

						Connection conn = null;
						java.sql.CallableStatement call = null;
						ResultSet rs = null;
						List data = new java.util.ArrayList();

						try {
							conn = session.connection();

							String procedure = "{call pag_DetectionDataStatistics.p_Statistics(?,?,?,?,?)}";
							call = conn.prepareCall(procedure);
	            			call.setString(1, fsigids);
	            			call.setString(2, ffromdate);
	            			call.setString(3, ftodate);
	            			call.setString(4, fgrouptype);
	            			call.registerOutParameter(5,oracle.jdbc.OracleTypes.CURSOR); 
	            			call.execute();
	            			rs = (ResultSet) call.getObject(5);
							data = Common.ResultSetToList(rs);
							if (rs != null)
								rs.close();
							if (call != null)
								call.close();
							if (conn != null)
								conn.close();
						} catch (SQLException e) {

						}
	            	return data;            	
					}
				});
	}

	public List Analysis(
			String sigids, 
			String grouptype,
			String fromdate,
			String todate,
			String disfromdate,
			String distodate) {
		
		final String fsigids= sigids; 
		final String fgrouptype=grouptype;
		final String ffromdate=fromdate;
		final String ftodate=todate;
		final String fdisfromdate=disfromdate;
		final String fdistodate=distodate;
		
		return (List) this.getHibernateTemplate().execute(
				new HibernateCallback() {
					@SuppressWarnings("deprecation")
                                        @Override
					public Object doInHibernate(Session session)
							throws HibernateException, SQLException {
						Connection conn = null;
						java.sql.CallableStatement call = null;
						ResultSet rs = null;
						List data = new java.util.ArrayList();

						try {
							conn = session.connection();

							String procedure = "{call pag_DetectionDataStatistics.p_ExcludeStatistics(?,?,?,?,?,?,?)}";
							call = conn.prepareCall(procedure);
							call.setString(1, fsigids);
							call.setString(2, ffromdate);
							call.setString(3, ftodate);
							call.setString(4, fgrouptype);
							call.setString(5, fdisfromdate);
							call.setString(6, fdistodate);
							call.registerOutParameter(7,oracle.jdbc.OracleTypes.CURSOR); 
							call.execute();
							rs = (ResultSet) call.getObject(7);
							data = Common.ResultSetToList(rs);
							if (rs != null)
								rs.close();
							if (call != null)
								call.close();
							if (conn != null)
								conn.close();
						} catch (SQLException e) {

						}
						return data;
					}
				});
	}

	public List execSQLQuery(String lsql, List<Object> lparams) {
		final String sql = lsql;
		final List<Object> params = lparams;
		return (List) this.getHibernateTemplate().execute(
				new HibernateCallback() {
                                        @Override
					public Object doInHibernate(final Session session)
							throws HibernateException, SQLException {
						final SQLQuery query = session.createSQLQuery(sql);

						if (params != null) {
							for (int i = 0; i < params.size(); i++) {
								query.setParameter(i, params.get(i));
							}
						}
						return query.list();
					}
				});
	}

	public List execSQLQuery(String lsql, int page, int rows) {
		final String sql = lsql;
		final int intpage = page;
		final int introws = rows;
		return (List) this.getHibernateTemplate().execute(
				new HibernateCallback() {
                                        @Override
					public Object doInHibernate(final Session session)
							throws HibernateException, SQLException {
						final SQLQuery query = session.createSQLQuery(sql);
						if (intpage != 0 && introws != 0) {
							query.setFirstResult((intpage - 1) * introws);
							query.setMaxResults(introws);
						}

						return query.list();
					}
				});
	}

	public String SingleDataToAnotherSingle(String sourceid, String goalids) {
		final int fsourceid= Integer.parseInt(sourceid); 
		final String fgoalids=goalids;
		  getHibernateTemplate().execute(new HibernateCallback() {
	            public Object doInHibernate(Session session)
	                    throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call copysignaldata(?,?)}");
	            	sqlQuery.setInteger(0, fsourceid);
	            	sqlQuery.setString(1, fgoalids);
	            	sqlQuery.executeUpdate();
	                return "success";
	            }
	        });
		return "success";
	} 
	public String GreenWaveAlgorithm(int lineid,double pgreenspeed,String commonPeriod, String phaseDifference,String reverseSpeed ) {
		  final int flineid=lineid;
		  final double speed = pgreenspeed;
		final String fcommonPeriod = commonPeriod;
		final String fphaseDifference = phaseDifference;
		final String freverseSpeed = reverseSpeed;
		getHibernateTemplate().execute(new HibernateCallback() {
                        @Override
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call UpdateSignalShemeAndCorss(?,?,?,?,?)}");//todo:change procedure;
				sqlQuery.setInteger(0, flineid);
				sqlQuery.setDouble(1, speed);
				sqlQuery.setString(2, fcommonPeriod);
				sqlQuery.setString(3, fphaseDifference);
				sqlQuery.setString(4, freverseSpeed);
				sqlQuery.executeUpdate();
				return "success";
			}
		});
		return "success";
	}

	public String UpdateCoordinationCorss(int lineid) {
		final int flineid = lineid;
		getHibernateTemplate().execute(new HibernateCallback() {
                        @Override
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call UpdateCoordinationCorss(?)}");//todo:change procedure;
				sqlQuery.setInteger(0, flineid);
				sqlQuery.executeUpdate();
				return "success";
			}
		});
		return "success";
	}

	public String updateCoordinatorIssued(int lineid) {
		final int flineid = lineid;
		getHibernateTemplate().execute(new HibernateCallback() {
                        @Override
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call routeissued(?)}");
				sqlQuery.setInteger(0, flineid);
				sqlQuery.executeUpdate();
				return "success";
			}
		});
		return "success";
	}

	public String updateCoordinatorRegionIssued(int lineid) {
		final int flineid = lineid;
		getHibernateTemplate().execute(new HibernateCallback() {
                        @Override
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call regionissued(?)}");
				sqlQuery.setInteger(0, flineid);
				sqlQuery.executeUpdate();
				return "success";
			}
		});
		return "success";
	}

	public String UpdateSignalEvent(int sigleID,String eventcode,String eventno,int eventtime,
			String eventvalue,int solveTime,String evetChildNo,String eventContent ) {	
 			final  int  fsigleID = sigleID;
			final String feventcode=eventcode;
			final String feventno =eventno;
			final int feventtime = eventtime;
			final String feventvalue =eventvalue;
			final String feventContent =eventContent;

		getHibernateTemplate().execute(new HibernateCallback() {
                        @Override
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call UpdateSignalEvent(?,?,?,?,?,?,?,?)}");
				sqlQuery.setInteger(0, fsigleID);
				sqlQuery.setString(1, feventcode);
				sqlQuery.setString(2, feventno);
				sqlQuery.setInteger(3, feventtime);
				sqlQuery.setString(4, feventvalue);
				sqlQuery.setString(5, null);
				sqlQuery.setString(6, null);

				sqlQuery.setString(7, feventContent);

				sqlQuery.executeUpdate();

				return "success";
			}
		});
		return "success";
	}

	protected String time_t2String(long time) {
		Date timeconv = new Date();
		timeconv.setTime(time*1000);
		SimpleDateFormat dateFmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		return dateFmt.format(timeconv);
	}
	
	public String UpdateDetectionData(
			String v_sigip, 
			Object v_time,
			Object v_speed,
			Object v_flow,
			Object v_occupancy,
			Object v_density,
			Object v_vehiclelength,
			Object v_vehicletimespan,
			Object v_bigvehicle,
			Object v_middlevehicle, 
			Object v_smallvehicle,
			Object v_detectno,
			Object v_queuelength,
			int isqueenlength) {

		final String fv_sigid = v_sigip;
		final Float fv_time = Float.valueOf(v_time.toString());
		final String fv_strtime = time_t2String(Long.valueOf(v_time.toString()));
		final Float fv_speed = v_speed==null?0:Float.valueOf(v_speed.toString());
		final Float fv_flow = v_flow==null?0:Float.valueOf(v_flow.toString());
		final Float fv_occupancy =v_occupancy==null?0:Float.valueOf(v_occupancy.toString());
		final Float fv_density =v_density==null?0:Float.valueOf(v_density.toString());
		final Float fv_vehiclelength =v_vehiclelength==null?0:Float.valueOf(v_vehiclelength.toString());
		final Float fv_vehicletimespan =v_vehicletimespan==null?0:Float.valueOf(v_vehicletimespan.toString());
		final Float fv_bigvehicle =v_bigvehicle==null?0:Float.valueOf(v_bigvehicle.toString());
		final Float fv_middlevehicle =v_middlevehicle==null?0:Float.valueOf(v_middlevehicle.toString());
		final Float fv_smallvehicle =v_smallvehicle==null?0:Float.valueOf(v_smallvehicle.toString());
		final Float fv_detectno = v_detectno==null?0:Float.valueOf(v_detectno.toString());
		final Float fv_queuelength =v_queuelength!=null? Float.valueOf(v_queuelength.toString()):0;
		final int fv_isqueenlength = isqueenlength;
		//System.out.println("UpdateDetectionData time="+fv_strtime);
		//getHibernateTemplate().execute(new HibernateCallback<Object>() {
                                          getHibernateTemplate().execute(new HibernateCallback() {
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call UpdateDetectionData2(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

				sqlQuery.setString(0, fv_sigid);
				//sqlQuery.setFloat(1, fv_time);
				sqlQuery.setString(1, fv_strtime);
				sqlQuery.setFloat(2, fv_speed);
				sqlQuery.setFloat(3, fv_flow);
				sqlQuery.setFloat(4, fv_occupancy);
				sqlQuery.setFloat(5, fv_density);
				sqlQuery.setFloat(6, fv_vehiclelength);
				sqlQuery.setFloat(7, fv_vehicletimespan);
				sqlQuery.setFloat(8, fv_bigvehicle);
				sqlQuery.setFloat(9, fv_middlevehicle);
				sqlQuery.setFloat(10, fv_smallvehicle);
				sqlQuery.setFloat(11, fv_detectno);
				sqlQuery.setFloat(12, fv_queuelength);
				sqlQuery.setInteger(13, fv_isqueenlength);

				sqlQuery.executeUpdate();
                                //System.out.println("======flow data update ok=============");
				return "success";
			}
		});
		return "success";
	}
	public String UpdateDetectionData2(
			String v_sigip, 
			Object v_time,
			Object v_speed,
			Object v_flow,
			Object v_occupancy,
			Object v_density,
			Object v_vehiclelength,
			Object v_vehicletimespan,
			Object v_bigvehicle,
			Object v_middlevehicle, 
			Object v_smallvehicle,
			Object v_detectno,
			Object v_queuelength,
			int isqueenlength) {

		final String fv_sigid = v_sigip;
		final Float fv_time = Float.valueOf(v_time.toString());
		final String fv_strtime = time_t2String(Long.valueOf(fv_time.toString()));
		final Float fv_speed = v_speed==null?0:Float.valueOf(v_speed.toString());
		final Float fv_flow = v_flow==null?0:Float.valueOf(v_flow.toString());
		final Float fv_occupancy =v_occupancy==null?0:Float.valueOf(v_occupancy.toString());
		final Float fv_density =v_density==null?0:Float.valueOf(v_density.toString());
		final Float fv_vehiclelength =v_vehiclelength==null?0:Float.valueOf(v_vehiclelength.toString());
		final Float fv_vehicletimespan =v_vehicletimespan==null?0:Float.valueOf(v_vehicletimespan.toString());
		final Float fv_bigvehicle =v_bigvehicle==null?0:Float.valueOf(v_bigvehicle.toString());
		final Float fv_middlevehicle =v_middlevehicle==null?0:Float.valueOf(v_middlevehicle.toString());
		final Float fv_smallvehicle =v_smallvehicle==null?0:Float.valueOf(v_smallvehicle.toString());
		final Float fv_detectno = v_detectno==null?0:Float.valueOf(v_detectno.toString());
		final Float fv_queuelength =v_queuelength!=null? Float.valueOf(v_queuelength.toString()):0;
		final int fv_isqueenlength = isqueenlength;

		//getHibernateTemplate().execute(new HibernateCallback<Object>() {
                                          getHibernateTemplate().execute(new HibernateCallback() {
			public Object doInHibernate(Session session)
					throws HibernateException, SQLException {
				SQLQuery sqlQuery = session.createSQLQuery("{call UpdateDetectionData2(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");

				sqlQuery.setString(0, fv_sigid);
				//sqlQuery.setFloat(1, fv_time);
				sqlQuery.setString(1, fv_strtime);
				sqlQuery.setFloat(2, fv_speed);
				sqlQuery.setFloat(3, fv_flow);
				sqlQuery.setFloat(4, fv_occupancy);
				sqlQuery.setFloat(5, fv_density);
				sqlQuery.setFloat(6, fv_vehiclelength);
				sqlQuery.setFloat(7, fv_vehicletimespan);
				sqlQuery.setFloat(8, fv_bigvehicle);
				sqlQuery.setFloat(9, fv_middlevehicle);
				sqlQuery.setFloat(10, fv_smallvehicle);
				sqlQuery.setFloat(11, fv_detectno);
				sqlQuery.setFloat(12, fv_queuelength);
				sqlQuery.setInteger(13, fv_isqueenlength);

				sqlQuery.executeUpdate();
                                //System.out.println("======flow data update ok=============");
				return "success";
			}
		});
		return "success";
	}
	public List GetlaneNumber(String sigids) {
		final String fsigids = sigids;

		return (List) this.getHibernateTemplate().execute(
				new HibernateCallback() {
					@SuppressWarnings("deprecation")
                                        @Override
					public Object doInHibernate(Session session)
							throws HibernateException, SQLException {
	            	
            		Connection conn = null;
						CallableStatement call = null;
						ResultSet rs = null;
						List data = new java.util.ArrayList();

						try {
							conn = session.connection();

							String procedure = "{call PAG_GetLightLaneNum.p_GetLightLaneNum(?,?)}";

							call = conn.prepareCall(procedure);

							call.setString(1, fsigids);
							call.registerOutParameter(2, OracleTypes.CURSOR);

							call.execute();

							rs = (ResultSet) call.getObject(2);
							data = Common.ResultSetToList(rs);
							if (rs != null)
								rs.close();
							if (call != null)
								call.close();
							if (conn != null)
								conn.close();
						} catch (SQLException e) {
							e.printStackTrace();
						}

						return data;

					}
				});
	}

	public static CommonDAO getFromApplicationContext(ApplicationContext ctx) {
		return (CommonDAO) ctx.getBean("CommonDAO");
	}
}