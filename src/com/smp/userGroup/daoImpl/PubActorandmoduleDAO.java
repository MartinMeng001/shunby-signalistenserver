package com.smp.userGroup.daoImpl;

import java.sql.SQLException;
import java.util.ArrayList;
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
import com.smp.userGroup.domain.PubActorandmodule;
import com.smp.userGroup.domain.PubActorandmoduleId;

/**
 * A data access object (DAO) providing persistence and search support for
 * PubActorandmodule entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see package com.smp.sysSet.dalImpl.PubActorandmodule
 * @author MyEclipse Persistence Tools
 */

public class PubActorandmoduleDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(PubActorandmoduleDAO.class);

	// property constants

	protected void initDao() {
		// do nothing
	}

	public void save(PubActorandmodule transientInstance) {
		log.debug("saving PubActorandmodule instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(PubActorandmodule transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(PubActorandmodule persistentInstance) {
		log.debug("deleting PubActorandmodule instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public PubActorandmodule findById(PubActorandmoduleId id) {
		log.debug("getting PubActorandmodule instance with id: " + id);
		try {
			PubActorandmodule instance = (PubActorandmodule) getHibernateTemplate()
					.get("com.smp.userGroup.domain.PubActorandmodule", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(PubActorandmodule instance) {
		log.debug("finding PubActorandmodule instance by example");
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
		log.debug("finding PubActorandmodule instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from PubActorandmodule as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findAll() {
		log.debug("finding all PubActorandmodule instances");
		try {
			String queryString = "from PubActorandmodule";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public PubActorandmodule merge(PubActorandmodule detachedInstance) {
		log.debug("merging PubActorandmodule instance");
		try {
			PubActorandmodule result = (PubActorandmodule) getHibernateTemplate()
					.merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(PubActorandmodule instance) {
		log.debug("attaching dirty PubActorandmodule instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(PubActorandmodule instance) {
		log.debug("attaching clean PubActorandmodule instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public String AddBusinessAuthority(List<PubActorandmodule> actorandModel)
	{
		try {
			if(actorandModel.size()>0){		
			final String sql = "delete pub_actorandmodule where actor_id="+actorandModel.get(0).getId().getPubActor().getActorId();
			final List<PubActorandmodule>  actorandModel1 = actorandModel;
			this.getHibernateTemplate().execute(new HibernateCallback()
				{  
		            public Object doInHibernate(Session session) throws HibernateException,SQLException
		            {		    		     
		    		    for(int i=0; i<actorandModel1.size();i++){
		 				   session.save(actorandModel1.get(i));
		 				}
		    		    return session.createSQLQuery(sql).executeUpdate();	
		 			}		           
				});	
			}
			return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);
		} catch (RuntimeException re) {
			log.error("AddBusinessAuthority failed", re);
			throw re;
		} 
	}

	public static PubActorandmoduleDAO getFromApplicationContext(
			ApplicationContext ctx) {
		return (PubActorandmoduleDAO) ctx.getBean("PubActorandmoduleDAO");
	}
}