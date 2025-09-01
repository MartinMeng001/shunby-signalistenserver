
package com.smp.userGroup.daoImpl;

import java.util.List;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.userGroup.domain.PubUserandactor;
import com.smp.userGroup.domain.PubUserandactorId;

/**
 * A data access object (DAO) providing persistence and search support for
 * PubUserandactor entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see package com.smp.sysSet.dalImpl.PubUserandactor
 * @author MyEclipse Persistence Tools
 */

public class PubUserandactorDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(PubUserandactorDAO.class);

	// property constants

	protected void initDao() {
		// do nothing
	}

	public void save(PubUserandactor transientInstance) {
		log.debug("saving PubUserandactor instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(PubUserandactor transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(PubUserandactor persistentInstance) {
		log.debug("deleting PubUserandactor instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public PubUserandactor findById(PubUserandactorId id) {
		log.debug("getting PubUserandactor instance with id: " + id);
		try {
			PubUserandactor instance = (PubUserandactor) getHibernateTemplate()
					.get("com.smp.userGroup.domain.PubUserandactor", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(PubUserandactor instance) {
		log.debug("finding PubUserandactor instance by example");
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
		log.debug("finding PubUserandactor instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from PubUserandactor as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findAll() {
		log.debug("finding all PubUserandactor instances");
		try {
			String queryString = "from PubUserandactor";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public PubUserandactor merge(PubUserandactor detachedInstance) {
		log.debug("merging PubUserandactor instance");
		try {
			PubUserandactor result = (PubUserandactor) getHibernateTemplate()
					.merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(PubUserandactor instance) {
		log.debug("attaching dirty PubUserandactor instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(PubUserandactor instance) {
		log.debug("attaching clean PubUserandactor instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public static PubUserandactorDAO getFromApplicationContext(
			ApplicationContext ctx) {
		return (PubUserandactorDAO) ctx.getBean("PubUserandactorDAO");
	}
}