package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.A1Ntciptable;

public class A1NtciptableDAO extends HibernateDaoSupport {
	public static A1NtciptableDAO getFromApplicationContext(ApplicationContext ctx) {
		return (A1NtciptableDAO) ctx.getBean("A1NtciptableDAO");
	}
	
	protected void initDao() {
	}

	public void Add(A1Ntciptable model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(A1Ntciptable transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A1NtciptableDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(A1Ntciptable transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A1NtciptableDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(A1Ntciptable transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public A1Ntciptable findById(long id) {
		try {
			return (A1Ntciptable) getHibernateTemplate().get("com.smp.sysSet.domain.A1Ntciptable",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<A1Ntciptable> findAll() {
		try {
			String queryString = "from A1Ntciptable order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<A1Ntciptable> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<A1Ntciptable> rtnlist = getHibernateTemplate().find("from A1Ntciptable as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("A1Ntciptable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
	
	public A1Ntciptable findItem(int sigid, String oid) {
		try {
			Object[] args = { (long)sigid, oid };
			List<A1Ntciptable> rtnlist = getHibernateTemplate().find("from A1Ntciptable as model where model.sigid = ? and model.oid = ?", args);
			//System.out.println("get Items[A1Ntciptable]:"+rtnlist.size());
			if (rtnlist.size() >= 1) {		
				return rtnlist.get(0);
			}
		}catch(RuntimeException re) {
			System.out.println("A1Ntciptable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


