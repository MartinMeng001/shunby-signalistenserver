package com.smp.sysSet.dalImpl;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AlphaAlarmPhoneNumber;

public class AlphaAlarmPhoneNumberDAO extends HibernateDaoSupport {
	public static AlphaAlarmPhoneNumberDAO getFromApplicationContext(ApplicationContext ctx) { return (AlphaAlarmPhoneNumberDAO)ctx.getBean("AlphaAlarmPhoneNumberDAO"); }
	
	protected void initDao()
	{
	}
	   
	public void AddAlphaAnalysisResult(AlphaAlarmPhoneNumber model) throws Exception{
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	public void save(AlphaAlarmPhoneNumber transientInstance) throws Exception
	{
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AlphaAlarmPhoneNumberDAO save Exception: "+re.toString());
			throw re;
		}
	}
	public void delete(AlphaAlarmPhoneNumber transientInstance) throws Exception
	{
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	public AlphaAlarmPhoneNumber findById(int id) {
		try {
			return (AlphaAlarmPhoneNumber)getHibernateTemplate().get("com.smp.sysSet.domain.AlphaAlarmPhoneNumber", Integer.valueOf(id));
		}catch (RuntimeException re) {
			throw re;
		}
	}
	
	public List<AlphaAlarmPhoneNumber> findAll() {
		try {
			String queryString = "from AlphaAlarmPhoneNumber order by numberid asc";
			return getHibernateTemplate().find(queryString);
		}catch(RuntimeException re) {
			//throw re;
		}
		return null;
	}
	
	public List<AlphaAlarmPhoneNumber> findBetween(int fromindex, int toindex){
		try {
			Object[] args = { fromindex, toindex };
			List<AlphaAlarmPhoneNumber> rtnlist = getHibernateTemplate().find("from AlphaAlarmPhoneNumber as model where model.numberId >= ? and model.numberId <= ? order by numberId asc", args);
			
			//System.out.println("List<AlphaAlarmPhoneNumber> size = "+rtnlist.size());
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
			return rtnlist;
			//String queryString = "from AlphaAnalysisResult where (starttime between to_date('"+fromdate+"', 'yyyy-MM-dd hh24:mi:ss') and to_date('"+todate+"', 'yyyy-MM-dd hh24:mi:ss')) order by starttime desc";
			//return getHibernateTemplate().find(queryString);
		}catch(RuntimeException re) {
			System.out.println("AlphaAlarmPhoneNumberDAO save Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}
