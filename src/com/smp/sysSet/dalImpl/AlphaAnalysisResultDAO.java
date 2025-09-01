package com.smp.sysSet.dalImpl;

import java.util.Date;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;
import com.smp.sysSet.domain.AlphaAnalysisResult;
import com.smp.sysSet.domain.Signalevent;

public class AlphaAnalysisResultDAO extends HibernateDaoSupport {
	
	public static AlphaAnalysisResultDAO getFromApplicationContext(ApplicationContext ctx) { return (AlphaAnalysisResultDAO)ctx.getBean("AlphaAnalysisResultDAO"); }
	
//	private static final String resultId;
//	private Date	startTime;
//	private Date	endTime;
//	private Integer guardLineId;
//	private Integer stopNums;
//	private String  resultInfo;
	protected void initDao()
	{
	}
	   
	public void AddAlphaAnalysisResult(AlphaAnalysisResult model) throws Exception{
		try {
			getHibernateTemplate().save(model);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	public void save(AlphaAnalysisResult transientInstance) throws Exception
	{
		try {
			getHibernateTemplate().save(transientInstance);
		} catch (RuntimeException re) {
			System.out.println("AlphaAnalysisResultDAO save Exception: "+re.toString());
			throw re;
		}
	}
	public void delete(AlphaAnalysisResult transientInstance) throws Exception
	{
		try {
			getHibernateTemplate().delete(transientInstance);
		} catch (RuntimeException re) {
			throw re;
		}
	}
	
	public AlphaAnalysisResult findById(int id) {
		try {
			return (AlphaAnalysisResult)getHibernateTemplate().get("com.smp.sysSet.domain.AlphaAnalysisResult", Integer.valueOf(id));
		}catch (RuntimeException re) {
			throw re;
		}
	}
	
	public List findAll() {
		try {
			String queryString = "from AlphaAnalysisResult order by starttime desc";
			return getHibernateTemplate().find(queryString);
		}catch(RuntimeException re) {
			//throw re;
		}
		return null;
	}
	
	public List findBetween(Date fromdate, Date todate){
		try {
			Object[] args = { fromdate, todate };
			List rtnlist = getHibernateTemplate().find("from AlphaAnalysisResult as model where model.startTime >= ? and model.startTime <= ?", args);
			if (rtnlist.size() >= 1) {
				return rtnlist;
			}
			//String queryString = "from AlphaAnalysisResult where (starttime between to_date('"+fromdate+"', 'yyyy-MM-dd hh24:mi:ss') and to_date('"+todate+"', 'yyyy-MM-dd hh24:mi:ss')) order by starttime desc";
			//return getHibernateTemplate().find(queryString);
		}catch(RuntimeException re) {
			System.out.println("AlphaAnalysisResultDAO save Exception: "+re.toString());
			//throw re;
		}
		return null;
	}
}
