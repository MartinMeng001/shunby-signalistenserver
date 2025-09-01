package com.smp.userGroup.daoImpl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.base.HibernateSessionFactory;
import com.smp.userGroup.domain.SysModule;
import com.smp.userGroup.domain.SysModuleevent;

/**
 * A data access object (DAO) providing persistence and search support for
 * SysModuleevent entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see package com.smp.sysSet.dalImpl.SysModuleevent
 * @author MyEclipse Persistence Tools
 */

public class SysModuleeventDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(SysModuleeventDAO.class);
	// property constants
	public static final String EVENT = "event";

	protected void initDao() {
		// do nothing
	}

	public void save(SysModuleevent transientInstance) {
		log.debug("saving SysModuleevent instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(SysModuleevent transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(SysModuleevent persistentInstance) {
		log.debug("deleting SysModuleevent instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public SysModuleevent findById(int id) {
		log.debug("getting SysModuleevent instance with id: " + id);
		try {
			SysModuleevent instance = (SysModuleevent) getHibernateTemplate()
					.get("com.smp.userGroup.domain.SysModuleevent", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(SysModuleevent instance) {
		log.debug("finding SysModuleevent instance by example");
		try {
			List results = getHibernateTemplate().findByExample(instance);
			log.debug("find by example successful, result size: "
					+ results.size());
			return results;
		} catch (RuntimeException re) {
			log.error("find by example failed", re);
			throw re;
		}
	}

	public List findByProperty(String propertyName, Object value) {
		log.debug("finding SysModuleevent instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from SysModuleevent as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findByEvent(Object event) {
		return findByProperty(EVENT, event);
	}

	public List findAll() {
		log.debug("finding all SysModuleevent instances");
		try {
			String queryString = "from SysModuleevent";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public SysModuleevent merge(SysModuleevent detachedInstance) {
		log.debug("merging SysModuleevent instance");
		try {
			SysModuleevent result = (SysModuleevent) getHibernateTemplate()
					.merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(SysModuleevent instance) {
		log.debug("attaching dirty SysModuleevent instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(SysModuleevent instance) {
		log.debug("attaching clean SysModuleevent instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<SysModuleevent>  GetListByActorID(int actorid)
	{		
		log.debug("finding  GetListByActorID from instance");        
		try {
			final String Sql ="select  distinct(t.event_id)  from pub_actorandmodule t where t.actor_id=" +actorid;
			return(ArrayList<SysModuleevent>) this.getHibernateTemplate().execute(new HibernateCallback()
			{  
	            public Object doInHibernate(Session session) throws HibernateException,SQLException
	            {
	            	ArrayList al =  (ArrayList) session.createSQLQuery(Sql).list();	 
	            	String ids="";
	    		    final String hql;
	    		    for(int i=0;i<al.size();i++)
	    		    {
	    		    	ids+= al.get(i)+",";	    	
	    		    }  
	    		    if(ids.length()>1){
	    		    	String id=ids.substring(0, ids.length()-1);
	    		    	hql ="from SysModuleevent item where  item.eventId in ("+id+")";
	    		    	return getHibernateTemplate().find(hql);	
	    		    }else
	    		    {
	    		    	return null;
	    		    }
	    		      
	            	
	            }
			});
		} catch (RuntimeException re) {
			log.error("find GetListByActorID failed", re);
			throw re;
		}
		
	}

	public static SysModuleeventDAO getFromApplicationContext(
			ApplicationContext ctx) {
		return (SysModuleeventDAO) ctx.getBean("SysModuleeventDAO");
	}
}