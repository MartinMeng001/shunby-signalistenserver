package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AdGreenlosingPhasetable;

public class AdGreenlosingPhasetableDAO extends HibernateDaoSupport {
	public static AdGreenlosingPhasetableDAO getFromApplicationContext(ApplicationContext ctx) {
		return (AdGreenlosingPhasetableDAO) ctx.getBean("AdGreenlosingPhasetableDAO");
	}
	
	protected void initDao() {
	}

	public void Add(AdGreenlosingPhasetable model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(AdGreenlosingPhasetable transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AdGreenlosingPhasetableDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(AdGreenlosingPhasetable transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AdGreenlosingPhasetableDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(AdGreenlosingPhasetable transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public AdGreenlosingPhasetable findById(long id) {
		try {
			return (AdGreenlosingPhasetable) getHibernateTemplate().get("com.smp.sysSet.domain.AdGreenlosingPhasetable",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<AdGreenlosingPhasetable> findAll() {
		try {
			String queryString = "from AdGreenlosingPhasetable order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<AdGreenlosingPhasetable> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<AdGreenlosingPhasetable> rtnlist = getHibernateTemplate().find("from AdGreenlosingPhasetable as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("AdGreenlosingPhasetable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


