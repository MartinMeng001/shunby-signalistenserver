package com.smp.sysSet.dalImpl;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AlphaGuardLineCrosses;

public class AlphaGuardLineCrossesDAO extends HibernateDaoSupport {
	public static AlphaGuardLineCrossesDAO getFromApplicationContext(ApplicationContext ctx) {
		return (AlphaGuardLineCrossesDAO) ctx.getBean("AlphaGuardLineCrossesDAO");
	}
	protected void initDao() {
	}
	public void AddAlphaGuardLineCrosses(AlphaGuardLineCrosses model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	public void save(AlphaGuardLineCrosses transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AlphaGuardLineCrossesDAO save Exception: " + re.toString());
			throw re;
		}
	}
	
	public void update(AlphaGuardLineCrosses transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AlphaGuardLineCrossesDAO update Exception: " + re.toString());
			throw re;
		}
	}
	
	public void delete(AlphaGuardLineCrosses transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	public AlphaGuardLineCrosses findById(long id) {
		try {
			return (AlphaGuardLineCrosses) getHibernateTemplate().get("com.smp.sysSet.domain.AlphaGuardLineCrosses",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	public List<AlphaGuardLineCrosses> findByGuardLineSeqId(long id) {
		try {
			Object[] args = { id };
			List<AlphaGuardLineCrosses> rtnlist = getHibernateTemplate().find("from AlphaGuardLineCrosses as model where model.guardLineSeqId = ? order by seq asc", args);
			if(rtnlist.size()>=1) {
				return rtnlist;
			}
		} catch (RuntimeException re) {
			throw re;
		}
		return null;
	}
}
