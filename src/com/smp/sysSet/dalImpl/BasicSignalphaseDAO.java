package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.BasicSignalphase;
public class BasicSignalphaseDAO extends HibernateDaoSupport {
    public static BasicSignalphaseDAO getFromApplicationContext(ApplicationContext ctx) {
		return (BasicSignalphaseDAO) ctx.getBean("BasicSignalphaseDAO");
	}
	
	protected void initDao() {
	}

	public void Add(BasicSignalphase model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(BasicSignalphase transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BasicSignalphaseDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(BasicSignalphase transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BasicSignalphaseDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(BasicSignalphase transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public BasicSignalphase findById(long id) {
		try {
			return (BasicSignalphase) getHibernateTemplate().get("com.smp.sysSet.domain.BasicSignalphase",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<BasicSignalphase> findAll() {
		try {
			String queryString = "from BasicSignalphase order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<BasicSignalphase> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<BasicSignalphase> rtnlist = getHibernateTemplate().find("from BasicSignalphase as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BasicSignalphase findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}

    public List<BasicSignalphase> findByCrossid(int crossid){
		try {
			Object[] args = { crossid };
			List<BasicSignalphase> rtnlist = getHibernateTemplate().find("from BasicSignalphase as model where model.crossid = ? ", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BasicSignalphase findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
    public List<BasicSignalphase> findBySignalid(int sigid){
		try {
			Object[] args = { sigid };
			List<BasicSignalphase> rtnlist = getHibernateTemplate().find("from BasicSignalphase as model where model.sigid = ? ", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BasicSignalphase findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}
