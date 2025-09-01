
package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.HkradarvideoDevicetable;

public class HkradarvideoDevicetableDAO extends HibernateDaoSupport {
	public static HkradarvideoDevicetableDAO getFromApplicationContext(ApplicationContext ctx) {
		return (HkradarvideoDevicetableDAO) ctx.getBean("HkradarvideoDevicetableDAO");
	}
	protected void initDao() {
	}

	public void Add(HkradarvideoDevicetable model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(HkradarvideoDevicetable transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("HkradarvideoDevicetableDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(HkradarvideoDevicetable transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("HkradarvideoDevicetableDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(HkradarvideoDevicetable transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public HkradarvideoDevicetable findById(long id) {
		try {
			return (HkradarvideoDevicetable) getHibernateTemplate().get("com.smp.sysSet.domain.HkradarvideoDevicetable",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<HkradarvideoDevicetable> findAll() {
		try {
			String queryString = "from HkradarvideoDevicetable order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<HkradarvideoDevicetable> findBetween(Date fromdate, Date todate){
		try {
//			Object[] args = { fromdate, todate };
//			List<HkradarvideoDevicetable> rtnlist = getHibernateTemplate().find("from HkradarvideoDevicetable as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
//			if (rtnlist.size() >= 1) {
//				return rtnlist;
//			}
		}catch(RuntimeException re) {
			System.out.println("HkradarvideoDevicetable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


