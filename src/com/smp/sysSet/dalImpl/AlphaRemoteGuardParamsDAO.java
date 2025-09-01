package com.smp.sysSet.dalImpl;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
import org.springframework.stereotype.Component;

import com.smp.sysSet.domain.AlphaRemoteGuardParams;

public class AlphaRemoteGuardParamsDAO extends HibernateDaoSupport {
	public static AlphaRemoteGuardParamsDAO getFromApplicationContext(ApplicationContext ctx) { 
		if(ctx==null) {
			System.out.println("AlphaRemoteGuardParamsDAO No correct application context entered");
			return null;
		}
		System.out.println("(AlphaRemoteGuardParamsDAO)ctx.getBean(AlphaRemoteGuardParamsDAO)");
		return (AlphaRemoteGuardParamsDAO)ctx.getBean("AlphaRemoteGuardParamsDAO"); 
	}
	
	protected void initDao() {
		
	}
	
	public void AddAlphaRemoteGuardParam(AlphaRemoteGuardParams model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		}catch(RuntimeException re) {
			throw re;
		}
	}
	
	public void save(AlphaRemoteGuardParams transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		}catch(RuntimeException re) {
			System.out.println("AlphaRemoteGuardParamsDAO save Exception: "+re.toString());
			throw re;
		}
	}
	
	public void delete(AlphaRemoteGuardParams transientInstance) throws Exception
	{
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	public AlphaRemoteGuardParams findById(int id) {
		try {
			return (AlphaRemoteGuardParams)getHibernateTemplate().get("com.smp.sysSet.domain.AlphaRemoteGuardParams", Integer.valueOf(id));
		}catch (RuntimeException re) {
			throw re;
		}
	}
	
	public AlphaRemoteGuardParams findItemByDeviceId(String deviceId) {
		try {
			Object[] args = { deviceId };
			List rtnlist = getHibernateTemplate().find("from AlphaRemoteGuardParams as model where model.deviceId = ?", args);
			if (rtnlist.size() >= 1) {
				return (AlphaRemoteGuardParams)rtnlist.get(0);
			}
		}catch(Exception e) {
			System.out.println("findItemByDeviceId Exception");
		}
		return null;
	}
	
	public AlphaRemoteGuardParams likeItemByDeviceId(String deviceId) {
		try {
			String params = deviceId+"%";
			Object[] args = { params };
			List rtnlist = getHibernateTemplate().find("from AlphaRemoteGuardParams as model where model.deviceId like ?", args);
			if (rtnlist.size() >= 1) {
				return (AlphaRemoteGuardParams)rtnlist.get(0);
			}
		}catch(Exception e) {
			System.out.println("likeItemByDeviceId Exception "+e.toString());
		}
		return null;
	}
	
	public List findItemsByPerson(String personName) {
		try {
			Object[] args = { personName };
			List rtnlist = getHibernateTemplate().find("from AlphaRemoteGuardParams as model where model.belongPerson = ?", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(Exception e) {
			
		}
		return null;
	}
	
	public List findItemsByUnit(String unitName) {
		try {
			Object[] args = { unitName };
			List rtnlist = getHibernateTemplate().find("from AlphaRemoteGuardParams as model where model.belongUnit = ?", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
		}catch(Exception e) {
			
		}
		return null;
	}
	
	public List findAll() {
		try {
			String queryString = "from AlphaRemoteGuardParams";
			return getHibernateTemplate().find(queryString);
		}catch(RuntimeException re) {
			//throw re;
		}
		return null;
	}
}
