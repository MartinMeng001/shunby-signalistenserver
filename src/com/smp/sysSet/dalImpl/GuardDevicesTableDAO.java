package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.Guarddevicestable;

public class GuardDevicesTableDAO extends HibernateDaoSupport {
	public static GuardDevicesTableDAO getFromApplicationContext(ApplicationContext ctx) {
		return (GuardDevicesTableDAO) ctx.getBean("GuardDevicesTableDAO");
	}
	
	protected void initDao() {
	}

	public void Add(Guarddevicestable model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public void save(Guarddevicestable transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("GuardDevicesTableDAO save Exception: " + re.toString());
			throw re;
		}
	}

	public void update(Guarddevicestable transientInstance) throws Exception {

		try {
			getHibernateTemplate().update(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("GuardDevicesTableDAO update Exception: " + re.toString());
			throw re;
		}
	}

	public void delete(Guarddevicestable transientInstance) throws Exception {
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public Guarddevicestable findById(long id) {
		try {
			return (Guarddevicestable) getHibernateTemplate().get("com.smp.sysSet.domain.Guarddevicestable",
					Long.valueOf(id));
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public List<Guarddevicestable> findAll() {
		try {
			String queryString = "from Guarddevicestable order by id asc";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			// throw re;
		}
		return null;
	}

	public List<Guarddevicestable> findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List<Guarddevicestable> rtnlist = getHibernateTemplate().find("from Guarddevicestable as model where model.guardLineTime >= ? and model.guardLineTime <= ? order by guardLineTime desc", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("Guarddevicestable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}

    public List<Guarddevicestable> findByCrossid(int crossid){
		try {
			Object[] args = { crossid };
			List<Guarddevicestable> rtnlist = getHibernateTemplate().find("from Guarddevicestable as model where model.crossid = ? ", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(RuntimeException re) {
			System.out.println("Guarddevicestable findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
    public Guarddevicestable findByDeviceId(String deviceid) {
    	try {
    		Object[] args = { deviceid };
    		List<Guarddevicestable> rtnlist = getHibernateTemplate().find("from Guarddevicestable as model where model.deviceid = ? ", args);
    		if(rtnlist.size()>0) return rtnlist.get(0);
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return null;
    }
}


