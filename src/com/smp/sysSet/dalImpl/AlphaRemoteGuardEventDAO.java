package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AlphaRemoteGuardEvent;


public class AlphaRemoteGuardEventDAO extends HibernateDaoSupport {
	public static AlphaRemoteGuardEventDAO getFromApplicationContext(ApplicationContext ctx) { return (AlphaRemoteGuardEventDAO)ctx.getBean("AlphaRemoteGuardEventDAO"); }
	protected void initDao() {
		
	}
	
	public void AddAlphaRemoteGuardEvent(AlphaRemoteGuardEvent model) throws Exception {
		try {
			getHibernateTemplate().save(model);
		}catch(RuntimeException re) {
			throw re;
		}
	}
	
	public void save(AlphaRemoteGuardEvent transientInstance) throws Exception {
		try {
			getHibernateTemplate().save(transientInstance);
		}catch(RuntimeException re) {
			System.out.println("AlphaRemoteGuardEventDAO save Exception: "+re.toString());
			throw re;
		}
	}
	
	public void delete(AlphaRemoteGuardEvent transientInstance) throws Exception
	{
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	public AlphaRemoteGuardEvent findById(long id) {
		try {
			return (AlphaRemoteGuardEvent)getHibernateTemplate().get("com.smp.sysSet.domain.AlphaRemoteGuardEvent", id);
		}catch (RuntimeException re) {
			throw re;
		}
	}
	
	public List findAll() {
		try {
			String queryString = "from AlphaRemoteGuardEvent where rownum<1000 order by guardTime desc";
			return getHibernateTemplate().find(queryString);
		}catch(RuntimeException re) {
			//throw re;
		}
		return null;
	}
	
	public List findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List rtnlist = getHibernateTemplate().find("from AlphaRemoteGuardEvent as model where model.guardTime >= ? and model.guardTime <= ?", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
			//String queryString = "from AlphaAnalysisResult where (starttime between to_date('"+fromdate+"', 'yyyy-MM-dd hh24:mi:ss') and to_date('"+todate+"', 'yyyy-MM-dd hh24:mi:ss')) order by starttime desc";
			//return getHibernateTemplate().find(queryString);
		}catch(RuntimeException re) {
			System.out.println("AlphaRemoteGuardEvent findbetween Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}
