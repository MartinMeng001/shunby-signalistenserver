package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AlphaGuardLines;

public class AlphaGuardLinesDAO extends HibernateDaoSupport {
	public static AlphaGuardLinesDAO getFromApplicationContext(ApplicationContext ctx) {
		return (AlphaGuardLinesDAO) ctx.getBean("AlphaGuardLinesDAO");
	}
	
	protected void initDao() {
	}

	public void AddAlphaGuardLine(AlphaGuardLines model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(AlphaGuardLines transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AlphaGuardLinesDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(AlphaGuardLines transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AlphaGuardLinesDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(AlphaGuardLines transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public AlphaGuardLines findById(long id) {
		try {
			return (AlphaGuardLines) getHibernateTemplate().get("com.smp.sysSet.domain.AlphaGuardLines",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<AlphaGuardLines> findAll() {
		try {
			String queryString = "from AlphaGuardLines order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<AlphaGuardLines> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<AlphaGuardLines> rtnlist = getHibernateTemplate().find("from AlphaGuardLines as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("AlphaGuardLines findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}
