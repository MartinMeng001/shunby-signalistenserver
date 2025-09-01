package com.smp.authority.daoImpl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.authority.dao.PermissionDao;
import com.smp.base.HibernateSessionFactory;
import com.smp.sysSet.dalImpl.BasCrossDAO;
import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

public class PermissionDaoImpl  extends HibernateDaoSupport{
	
	private static final Logger log = LoggerFactory
	.getLogger(BasCrossDAO.class);

	@SuppressWarnings("unchecked")
	public List GetEventList(int userID,int ModuleID) {		
		try {
			final String sql ="select distinct(EVENT_ID) as EVENT_ID from PUB_ACTORANDMODULE where MODULE_ID="+ModuleID+" and " +
			"ACTOR_ID in (select ACTOR_ID from PUB_USERANDACTOR where ID="+userID+")";
			return(ArrayList<SysModuleevent>) this.getHibernateTemplate().execute(new HibernateCallback()
			{  
	            public Object doInHibernate(Session session) throws HibernateException,SQLException
	            {
	            	return  session.createSQLQuery(sql).list();	 
	            }
			});

		} catch (RuntimeException re) {
			log.error("find table failed", re);
			throw re;
		}
		
	}

	public SysModuleevent GetEventTextList(int eventID) {		
		try {
			String hql ="from SysModuleevent where eventId="+eventID;
			ArrayList<SysModuleevent> list;
			list = (ArrayList)getHibernateTemplate().find(hql);
			return list.get(0);
		} catch (RuntimeException re) {
			log.error("find table failed", re);
			throw re;
		}
	}
	
	public SysModule GetModuleID(String Module) {
			try {
			String hql ="from SysModule where modulename='"+Module+"'";
			ArrayList<SysModule> list;
			list = (ArrayList)getHibernateTemplate().find(hql);
			return list.get(0);
		} catch (RuntimeException re) {
			log.error("find table failed", re);
			throw re;
		}
		
	}

	public PubUser GetUserID(String username) {		
		log.debug("finding table");
		try {
			String hql ="from PubUser where loginname='"+username+"'";
			ArrayList<PubUser> list;
			list = (ArrayList)getHibernateTemplate().find(hql);
			return list.get(0);
		} catch (RuntimeException re) {
			log.error("find table failed", re);
			throw re;
		}
		
		
	}
	
	public PubUser GetUserName(int userid) {
		log.debug("finding table");
		try {
			String hql ="from PubUser where id="+userid;
			ArrayList<PubUser> list;
			list = (ArrayList)getHibernateTemplate().find(hql);
			return list.get(0);
		} catch (RuntimeException re) {
			log.error("find table failed", re);
			throw re;
		}
	}
	
	public SysModuleevent GetEventID(String Event) {		
		log.debug("finding table");
		try {
			String hql ="from SysModuleevent where event='"+Event+"'";
			ArrayList<SysModuleevent> list;
			list = (ArrayList)getHibernateTemplate().find(hql);
			return list.get(0);
		} catch (RuntimeException re) {
			log.error("find table failed", re);
			throw re;
		}
		
	}
	
	public int UniqueField(String tableName,String fieldName,String fieldValue) {
		log.debug("finding table");
		int size;
		try {
			String sql = "from "+tableName+" where "+fieldName+"='"+fieldValue+"'";
			return getHibernateTemplate().find(sql).size();
		} catch (RuntimeException re) {
			log.error("find table failed", re);
			throw re;
		}
	}
	
	public static PermissionDaoImpl getFromApplicationContext(ApplicationContext ctx) {
		return (PermissionDaoImpl) ctx.getBean("PermissionDao");
	}
}
