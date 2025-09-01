package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.C1Oiddatatable;

public class C1OiddatatableDAO extends HibernateDaoSupport {
	public static C1OiddatatableDAO getFromApplicationContext(ApplicationContext ctx) {
		return (C1OiddatatableDAO) ctx.getBean("C1OiddatatableDAO");
	}
	
	protected void initDao() {
	}

	public void Add(C1Oiddatatable model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(C1Oiddatatable transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("C1OiddatatableDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(C1Oiddatatable transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("C1OiddatatableDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(C1Oiddatatable transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public C1Oiddatatable findById(long id) {
		try {
			return (C1Oiddatatable) getHibernateTemplate().get("com.smp.sysSet.domain.C1Oiddatatable",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<C1Oiddatatable> findAll() {
		try {
			String queryString = "from C1Oiddatatable order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<C1Oiddatatable> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<C1Oiddatatable> rtnlist = getHibernateTemplate().find("from C1Oiddatatable as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("C1Oiddatatable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


