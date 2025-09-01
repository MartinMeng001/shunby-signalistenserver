package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.A2GreenlosingChanbasic;

public class A2GreenlosingChanbasicDAO extends HibernateDaoSupport {
	public static A2GreenlosingChanbasicDAO getFromApplicationContext(ApplicationContext ctx) {
		return (A2GreenlosingChanbasicDAO) ctx.getBean("A2GreenlosingChanbasicDAO");
	}
	
	protected void initDao() {
	}

	public void Add(A2GreenlosingChanbasic model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(A2GreenlosingChanbasic transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A2GreenlosingChanbasicDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(A2GreenlosingChanbasic transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A2GreenlosingChanbasicDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(A2GreenlosingChanbasic transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public A2GreenlosingChanbasic findById(long id) {
		try {
			return (A2GreenlosingChanbasic) getHibernateTemplate().get("com.smp.sysSet.domain.A2GreenlosingChanbasic",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<A2GreenlosingChanbasic> findAll() {
		try {
			String queryString = "from A2GreenlosingChanbasic order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<A2GreenlosingChanbasic> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate, 316510 };
			//List<A2GreenlosingChanbasic> rtnlist = getHibernateTemplate().find("from A2GreenlosingChanbasic as model where model.recordtime >= ? and model.recordtime <= ? order by recordtime desc", args);
			List<A2GreenlosingChanbasic> rtnlist = getHibernateTemplate().find("from A2GreenlosingChanbasic as model where model.recordtime >= ? and model.recordtime <= ? and model.crossid = ? order by model.recordtime desc", args);
			if (rtnlist.size() >= 1) {
				System.out.println("findBetween size="+rtnlist.size());
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("A2GreenlosingChanbasic findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


