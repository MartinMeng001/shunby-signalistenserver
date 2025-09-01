package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.BaiduyunmapCrosstable;

public class BaiduYunMapCrossTableDAO extends HibernateDaoSupport {
	public static BaiduYunMapCrossTableDAO getFromApplicationContext(ApplicationContext ctx) {
		return (BaiduYunMapCrossTableDAO) ctx.getBean("BaiduYunMapCrossTableDAO");
	}
	
	protected void initDao() {
	}

	public void Add(BaiduyunmapCrosstable model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(BaiduyunmapCrosstable transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BaiduYunMapCrossTableDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(BaiduyunmapCrosstable transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BaiduYunMapCrossTableDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(BaiduyunmapCrosstable transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public BaiduyunmapCrosstable findById(long id) {
		try {
			return (BaiduyunmapCrosstable) getHibernateTemplate().get("com.smp.sysSet.domain.BaiduyunmapCrosstable",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<BaiduyunmapCrosstable> findAll() {
		try {
			String queryString = "from BaiduyunmapCrosstable order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<BaiduyunmapCrosstable> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<BaiduyunmapCrosstable> rtnlist = getHibernateTemplate().find("from BaiduyunmapCrosstable as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BaiduyunmapCrosstable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}

    public List<BaiduyunmapCrosstable> findByCrossid(int crossid){
		try {
			Object[] args = { crossid };
			List<BaiduyunmapCrosstable> rtnlist = getHibernateTemplate().find("from BaiduyunmapCrosstable as model where model.crossid = ? ", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BaiduyunmapCrosstable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}


