package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.BasicGuardDef;

public class BasicGuardDefDAO extends HibernateDaoSupport {
	public static BasicGuardDefDAO getFromApplicationContext(ApplicationContext ctx) {
		try {
			return (BasicGuardDefDAO) ctx.getBean("BasicGuardDefDAO");
		}catch(Exception e) {
			
		}
		return null;
	}
	
	protected void initDao() {
	}

	public void Add(BasicGuardDef model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public Long save(BasicGuardDef transientInstance) throws Exception {
		try {
			return (Long)getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BasicGuardDefDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(BasicGuardDef transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("BasicGuardDefDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(BasicGuardDef transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public BasicGuardDef findById(long id) {
		try {
			return (BasicGuardDef) getHibernateTemplate().get("com.smp.sysSet.domain.BasicGuardDef",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<BasicGuardDef> findAll() {
		try {
			String queryString = "from BasicGuardDef order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<BasicGuardDef> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<BasicGuardDef> rtnlist = getHibernateTemplate().find("from BasicGuardDef as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BasicGuardDef findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
	public List<BasicGuardDef> findBySigid(Integer sigId){
		try {
			Object[] args = { sigId };
			List<BasicGuardDef> rtnlist = getHibernateTemplate().find(
	            "from BasicGuardDef as model where model.sigId = ? order by id asc", 
	            args
	        );
	        
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("BasicGuardDef findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
	public BasicGuardDef findOneBySignalAndGuard(Integer sigId, Integer guardId) {
	    try {
	        Object[] args = { sigId, guardId };
	        List<BasicGuardDef> rtnlist = getHibernateTemplate().find(
	            "from BasicGuardDef as model where model.sigId = ? and model.guardId = ?", 
	            args
	        );
	        
	        if (rtnlist != null && !rtnlist.isEmpty()) {
	            return rtnlist.get(0);
	        }
	    } catch (RuntimeException re) {
	    	System.out.println("BasicGuardDef findOneBySignalAndGuard Exception: "+re.toString());
	    }
	    return null;
	}
}
