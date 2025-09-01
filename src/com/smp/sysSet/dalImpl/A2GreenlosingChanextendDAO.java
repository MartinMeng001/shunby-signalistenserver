package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.A2GreenlosingChanextend;

public class A2GreenlosingChanextendDAO extends HibernateDaoSupport {
	public static A2GreenlosingChanextendDAO getFromApplicationContext(ApplicationContext ctx) {
		try {
			return (A2GreenlosingChanextendDAO) ctx.getBean("A2GreenlosingChanextendDAO");
		}catch(Exception e) {
			
		}
		return null;
	}
	
	protected void initDao() {
	}

	public void Add(A2GreenlosingChanextend model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public Long save(A2GreenlosingChanextend transientInstance) throws Exception {
		try {
			return (Long)getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A2GreenlosingChanextendDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(A2GreenlosingChanextend transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("A2GreenlosingChanextendDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(A2GreenlosingChanextend transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public A2GreenlosingChanextend findById(long id) {
		try {
			return (A2GreenlosingChanextend) getHibernateTemplate().get("com.smp.sysSet.domain.A2GreenlosingChanextend",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<A2GreenlosingChanextend> findAll() {
		try {
			String queryString = "from A2GreenlosingChanextend order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<A2GreenlosingChanextend> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<A2GreenlosingChanextend> rtnlist = getHibernateTemplate().find("from A2GreenlosingChanextend as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("A2GreenlosingChanextend findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


