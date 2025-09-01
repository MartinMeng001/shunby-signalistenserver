package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AlphaGuardLinesLog;

public class AlphaGuardLinesLogDAO extends HibernateDaoSupport {
	public static AlphaGuardLinesLogDAO getFromApplicationContext(ApplicationContext ctx) {
		return (AlphaGuardLinesLogDAO)ctx.getBean("AlphaGuardLinesLogDAO");
	}
	protected void initDao() {
		
	}
	public void AddAlphaGuardLineLog(AlphaGuardLinesLog model) throws Exception{
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	public void save(AlphaGuardLinesLog model) throws Exception{
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			System.out.println("AlphaGuardLinesLogDAO save Exception: " + re.toString());
			throw re;
		}
	}
	public void delete(AlphaGuardLinesLog model) throws Exception{
		try {
			getHibernateTemplate().delete(model);
		} catch (RuntimeException re) {
			System.out.println("AlphaGuardLinesDAO delete Exception: " + re.toString());
			throw re;
		}
	}
	public AlphaGuardLinesLog findById(long id) {
		try {
			return (AlphaGuardLinesLog)getHibernateTemplate().get("com.smp.sysSet.domain.AlphaGuardLinesLog",Long.valueOf(id));
		}catch(Exception ex) {
			throw ex;
		}
	}
	public List<AlphaGuardLinesLog> findAll() {
		try {
			System.out.println("AlphaGuardLinesDAO findAll enter ");
			String queryString = "from com.smp.sysSet.domain.AlphaGuardLinesLog order by id desc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// 
			System.out.println("AlphaGuardLinesDAO findAll RuntimeException: " + re.toString());
			throw re;
		} catch (Exception e) {
			System.out.println("AlphaGuardLinesDAO findAll Exception: " + e.toString());
			throw e;
		}
		//return null;
	}
	public List<AlphaGuardLinesLog> findByGuardLineId(long guardlineid){
		try {
			Object[] args = {guardlineid};
			String queryString = "from AlphaGuardLinesLog as model where model.guardLineId = ? order by id asc";
			return getHibernateTemplate().find(queryString, args);
		} catch (RuntimeException re) {
			
		}
		return null;
	}
	public List<AlphaGuardLinesLog> findByGuardLineName(String guardlinename){
		try {
			Object[] args = {guardlinename};
			String queryString = "from AlphaGuardLinesLog as model where model.guardLineName = ? order by id asc";
			return getHibernateTemplate().find(queryString, args);
		} catch (RuntimeException re) {
			
		}
		return null;
	}
	public List<AlphaGuardLinesLog> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			String queryString = "from AlphaGuardLinesLog as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by id asc";
			return getHibernateTemplate().find(queryString, args);
		} catch (RuntimeException re) {
			
		}
		return null;
	}
}
