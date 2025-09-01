package com.smp.register.dalImpl;

import java.util.List;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.register.domain.PubRegister;

/**
 * A data access object (DAO) providing persistence and search support for
 * PubRegister entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see package com.smp.sysSet.dalImpl.PubRegister
 * @author MyEclipse Persistence Tools
 */

public class PubRegisterDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(PubRegisterDAO.class);
	// property constants
	public static final String PRODUCTNAME = "productname";
	public static final String COMPANYNAME = "companyname";
	public static final String REGISTERCODE = "registercode";
	public static final String ISACTIVE = "isactive";

	protected void initDao() {
		// do nothing
	}

	public void save(PubRegister register) {
		log.debug("saving PubRegister instance");
		try {
			getHibernateTemplate().save(register);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(PubRegister transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(PubRegister persistentInstance) {
		log.debug("deleting PubRegister instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public PubRegister findById(int id) {
		log.debug("getting PubRegister instance with id: " + id);
		try {
			PubRegister instance = (PubRegister) getHibernateTemplate().get(
					"com.smp.register.domain.PubRegister", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(PubRegister instance) {
		log.debug("finding PubRegister instance by example");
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
		log.debug("finding PubRegister instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from PubRegister as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findByProductname(Object productname) {
		return findByProperty(PRODUCTNAME, productname);
	}

	public List findByCompanyname(Object companyname) {
		return findByProperty(COMPANYNAME, companyname);
	}

	public List findByRegistercode(Object registercode) {
		return findByProperty(REGISTERCODE, registercode);
	}

	public List findByIsactive(Object isactive) {
		return findByProperty(ISACTIVE, isactive);
	}

	public List findAll() {
		log.debug("finding all PubRegister instances");
		try {
			String queryString = "from PubRegister";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public PubRegister merge(PubRegister detachedInstance) {
		log.debug("merging PubRegister instance");
		try {
			PubRegister result = (PubRegister) getHibernateTemplate().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(PubRegister instance) {
		log.debug("attaching dirty PubRegister instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(PubRegister instance) {
		log.debug("attaching clean PubRegister instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public static PubRegisterDAO getFromApplicationContext(
			ApplicationContext ctx) {
		return (PubRegisterDAO) ctx.getBean("PubRegisterDAO");
	}
}