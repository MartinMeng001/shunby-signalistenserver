
package com.smp.userGroup.daoImpl;

import java.sql.SQLException;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.HibernateCallback;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.common.ErrorInfo;
import com.smp.userGroup.domain.PubActorandarea;
import com.smp.userGroup.domain.PubActorandareaId;

/**
 * A data access object (DAO) providing persistence and search support for
 * PubActorandarea entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see package com.smp.sysSet.dalImpl.PubActorandarea
 * @author MyEclipse Persistence Tools
 */

public class PubActorandareaDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(PubActorandareaDAO.class);

	// property constants

	protected void initDao() {
		// do nothing
	}

	public void save(PubActorandarea transientInstance) {
		log.debug("saving PubActorandarea instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(PubActorandarea transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(PubActorandarea persistentInstance) {
		log.debug("deleting PubActorandarea instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public PubActorandarea findById(PubActorandareaId id) {
		log.debug("getting PubActorandarea instance with id: " + id);
		try {
			PubActorandarea instance = (PubActorandarea) getHibernateTemplate()
					.get("com.smp.userGroup.domain.PubActorandarea", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(PubActorandarea instance) {
		log.debug("finding PubActorandarea instance by example");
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
		log.debug("finding PubActorandarea instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from PubActorandarea as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findAll() {
		log.debug("finding all PubActorandarea instances");
		try {
			String queryString = "from PubActorandarea";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public PubActorandarea merge(PubActorandarea detachedInstance) {
		log.debug("merging PubActorandarea instance");
		try {
			PubActorandarea result = (PubActorandarea) getHibernateTemplate()
					.merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(PubActorandarea instance) {
		log.debug("attaching dirty PubActorandarea instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(PubActorandarea instance) {
		log.debug("attaching clean PubActorandarea instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public String AddAreaAuthority(List<PubActorandarea> modelArea)
	{
		log.debug("AddAreaAuthority clean instance");
		try {
			if(modelArea.size()>0){			
			final String sql = "delete pub_actorandarea where actor_id="+modelArea.get(0).getId().getPubActor().getActorId();		
			final List<PubActorandarea> modelArea1 = modelArea;
			this.getHibernateTemplate().execute(new HibernateCallback()
			{  
	            public Object doInHibernate(Session session) throws HibernateException,SQLException
	            {		    		     
	            	for(int i=0; i<modelArea1.size();i++){
	     			   session.save(modelArea1.get(i));
	     			}
	    		    return session.createSQLQuery(sql).executeUpdate();	
	 			}		           
			});	
		}
		return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);
		}catch (RuntimeException re) {
			log.error("AddAreaAuthority failed", re);
			throw re;
		} 
	}

	public static PubActorandareaDAO getFromApplicationContext(
			ApplicationContext ctx) {
		return (PubActorandareaDAO) ctx.getBean("PubActorandareaDAO");
	}
}