package com.smp.log.dalImpl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
import com.smp.log.domain.PubLog;
import com.smp.userGroup.domain.PubActor;

/**
 * A data access object (DAO) providing persistence and search support for
 * PubLog entities. Transaction control of the save(), update() and delete()
 * operations can directly support Spring container-managed transactions or they
 * can be augmented to handle user-managed Spring transactions. Each of these
 * methods provides additional information for how to configure it for the
 * desired type of transaction control.
 * 
 * @author MyEclipse Persistence Tools
 */

public class PubLogDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory.getLogger(PubLogDAO.class);
	// property constants
	public static final String EVENTTYPE = "eventtype";
	public static final String USERIP = "userip";
	public static final String EVENTDETAIL = "eventdetail";
	public static final String EVENTSOURCE = "eventsource";

	protected void initDao() {
		// do nothing
	}

	public void save(PubLog transientInstance) {
		log.debug("saving PubLog instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(PubLog transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(PubLog persistentInstance) {
		log.debug("deleting PubLog instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public PubLog findById(java.lang.Integer id) {
		log.debug("getting PubLog instance with id: " + id);
		try {
			PubLog instance = (PubLog) getHibernateTemplate().get(
					"com.smp.log.domain.PubLog", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	

	public List findByExample(PubLog instance) {
		log.debug("finding PubLog instance by example");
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
		log.debug("finding PubLog instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from PubLog as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findByEventtype(Object eventtype) {
		return findByProperty(EVENTTYPE, eventtype);
	}

	public List findByUserip(Object userip) {
		return findByProperty(USERIP, userip);
	}

	public List findByEventdetail(Object eventdetail) {
		return findByProperty(EVENTDETAIL, eventdetail);
	}

	public List findByEventsource(Object eventsource) {
		return findByProperty(EVENTSOURCE, eventsource);
	}

	public List findAll() {
		log.debug("finding all PubLog instances");
		try {
			String queryString = "from PubLog";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public int pagetotalAll() {
		log.debug("finding all PubLog instances total");
		try {			
			 String hql = "select count(*) from PubLog";  
			 long count = (Long)getHibernateTemplate().find(hql).listIterator().next();  
			 return (int)count;  
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public int pagetotalByProperity(String propertyName, Object value)  {
		log.debug("finding PubLog instance with property: " + propertyName
				+ ", value: " + value+" total");
		try {
			String queryString = "select count(*) from PubLog as model where model."
					+ propertyName + "= ?";
			long count = (Long)getHibernateTemplate().find(queryString, value).listIterator().next();
			return (int)count;  
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public ArrayList<PubLog> PageFindAll(int page,int rows)
	{
		log.debug("Get find all log by page");
		final int intpage = page;
		final int introws = rows;
		try {
			final String hql ="from PubLog order by eventtime desc";
				ArrayList<PubLog> list = new ArrayList();
				 list = (ArrayList<PubLog>) getHibernateTemplate().executeFind(
					      new HibernateCallback() {
					           public Object doInHibernate(Session session) throws HibernateException, SQLException {
					             Query query = session.createQuery(hql);
					             if(intpage!=0 && introws!=0)
					             {
						             query.setFirstResult((intpage-1)*introws);
						             query.setMaxResults(introws);
					             }
					             List list = query.list();
					             return list;
					           }
					         }
					        );
				 return  list;  
			} catch (RuntimeException re) {
				log.error("failed", re);
				throw re;
			}
	}
	
	
	@SuppressWarnings("unchecked")
	public ArrayList<PubLog> PageFindByProperty(int page,int rows,String propertyName, Object value)
	{
		log.debug("finding PubLog instance with property: " + propertyName
				+ ", value: " + value+" by page");
		final int intpage = page;
		final int introws = rows;
		try {
			final String queryString = "from PubLog as model where model."
				+ propertyName + "= '"+String.valueOf(value)+"' order by eventtime desc";
		
			ArrayList<PubLog> list = new ArrayList();
			 list = (ArrayList<PubLog>) getHibernateTemplate().executeFind(
				      new HibernateCallback() {
				           public Object doInHibernate(Session session) throws HibernateException, SQLException {
				             Query query = session.createQuery(queryString);
				             if(intpage!=0 && introws!=0)
				             {
					             query.setFirstResult((intpage-1)*introws);
					             query.setMaxResults(introws);
				             }
				             List list = query.list();
				             return list;
				           }
				         }
				        );
			 return  list;  
		} catch (RuntimeException re) {
			log.error("failed", re);
			throw re;
		}
	}
	
	
	public PubLog merge(PubLog detachedInstance) {
		log.debug("merging PubLog instance");
		try {
			PubLog result = (PubLog) getHibernateTemplate().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(PubLog instance) {
		log.debug("attaching dirty PubLog instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(PubLog instance) {
		log.debug("attaching clean PubLog instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public static PubLogDAO getFromApplicationContext(ApplicationContext ctx) {
		return (PubLogDAO) ctx.getBean("PubLogDAO");
	}
}