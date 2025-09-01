package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.BasicCrosslane;

public class BasicCrossLaneDAO extends HibernateDaoSupport {
    public static BasicCrossLaneDAO getFromApplicationContext(ApplicationContext ctx) {
		return (BasicCrossLaneDAO) ctx.getBean("BasicCrossLaneDAO");
	}
	
	protected void initDao() {
	}

	public void Add(BasicCrosslane model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(BasicCrosslane transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BasicCrossLaneDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(BasicCrosslane transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BasicCrossLaneDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(BasicCrosslane transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public BasicCrosslane findById(long id) {
		try {
			return (BasicCrosslane) getHibernateTemplate().get("com.smp.sysSet.domain.BasicCrosslane",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<BasicCrosslane> findAll() {
		try {
			String queryString = "from BasicCrosslane order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<BasicCrosslane> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<BasicCrosslane> rtnlist = getHibernateTemplate().find("from BasicCrosslane as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BasicCrosslane findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}

    public List<BasicCrosslane> findByCrossid(int crossid){
		try {
			Object[] args = { crossid };
			List<BasicCrosslane> rtnlist = getHibernateTemplate().find("from BasicCrosslane as model where model.crossid = ? ", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BasicCrosslane findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}
