package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.A1NtciptableTemp;

public class A1NtciptableTempDAO extends HibernateDaoSupport {
	public static A1NtciptableTempDAO getFromApplicationContext(ApplicationContext ctx) {
		return (A1NtciptableTempDAO) ctx.getBean("A1NtciptableTempDAO");
	}
	
	protected void initDao() {
	}

	public void Add(A1NtciptableTemp model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(A1NtciptableTemp transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A1NtciptableTempDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(A1NtciptableTemp transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A1NtciptableTempDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(A1NtciptableTemp transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public A1NtciptableTemp findById(long id) {
		try {
			return (A1NtciptableTemp) getHibernateTemplate().get("com.smp.sysSet.domain.A1NtciptableTemp",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<A1NtciptableTemp> findAll() {
		try {
			String queryString = "from A1NtciptableTemp order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}
	
	public List<A1NtciptableTemp> findAll(String guid) {
		try {
			Object[] args = { guid };
			List<A1NtciptableTemp> rtnlist = getHibernateTemplate().find("from A1NtciptableTemp as model where model.optseq = ?", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("A1NtciptableTemp findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}

	public List<A1NtciptableTemp> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<A1NtciptableTemp> rtnlist = getHibernateTemplate().find("from A1NtciptableTemp as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("A1NtciptableTemp findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


