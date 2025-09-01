package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AdGreenlosingChanneltable;

public class AdGreenlosingChanneltableDAO extends HibernateDaoSupport {
	public static AdGreenlosingChanneltableDAO getFromApplicationContext(ApplicationContext ctx) {
		return (AdGreenlosingChanneltableDAO) ctx.getBean("AdGreenlosingChanneltableDAO");
	}
	
	protected void initDao() {
	}

	public void Add(AdGreenlosingChanneltable model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(AdGreenlosingChanneltable transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AdGreenlosingChanneltableDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(AdGreenlosingChanneltable transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AdGreenlosingChanneltableDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(AdGreenlosingChanneltable transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public AdGreenlosingChanneltable findById(long id) {
		try {
			return (AdGreenlosingChanneltable) getHibernateTemplate().get("com.smp.sysSet.domain.AdGreenlosingChanneltable",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<AdGreenlosingChanneltable> findAll() {
		try {
			String queryString = "from AdGreenlosingChanneltable order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<AdGreenlosingChanneltable> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<AdGreenlosingChanneltable> rtnlist = getHibernateTemplate().find("from AdGreenlosingChanneltable as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("AdGreenlosingChanneltable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


