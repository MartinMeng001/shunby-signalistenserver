package com.smp.sysSet.dalImpl;

import java.util.List;

import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.Signalcontrolseq;


@SuppressWarnings("unchecked")
public class SignalcontrolseqDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(SignalcontrolseqDAO.class);
	// property constants
	public static final String CONTROLTYPE = "controltype";
	public static final String ISENABLE = "isenable";
	public static final String CODENO = "codeno";
	public static final String PHASENO = "phaseno";
	public static final String HASWRITE = "haswrite";
	public static final String SIGID = "sigid";
	public static final String ITEMID = "itemid";

	protected void initDao() {
		// do nothing
	}

	public void save(Signalcontrolseq transientInstance) {
		log.debug("saving Signalcontrolseq instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(Signalcontrolseq transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(Signalcontrolseq persistentInstance) {
		log.debug("deleting Signalcontrolseq instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public Signalcontrolseq findById(Long id) {
		log.debug("getting Signalcontrolseq instance with id: " + id);
		try {
			Signalcontrolseq instance = (Signalcontrolseq) getHibernateTemplate()
					.get("com.smp.sysSet.domain.Signalcontrolseq", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(Signalcontrolseq instance) {
		log.debug("finding Signalcontrolseq instance by example");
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
		log.debug("finding Signalcontrolseq instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from Signalcontrolseq as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public List findByPropertyByType(String propertyName, Object value,Integer type) {
		log.debug("finding Signalcontrolseq instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString;
			if(type==1)
			queryString= "from Signalcontrolseq as model where rownum<=14 and  model.controltype=4 and model."
					+ propertyName + "= ? order by codeNo";
			else 
				queryString= "from Signalcontrolseq as model where rownum<=3 and model.controltype in(1,2,3) and model."
					+ propertyName + "= ? order by codeNo";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}


	public List findByControltype(Object controltype) {
		return findByProperty(CONTROLTYPE, controltype);
	}

	public List findByIsenable(Object isenable) {
		return findByProperty(ISENABLE, isenable);
	}

	public List findByCodeno(Object codeno) {
		return findByProperty(CODENO, codeno);
	}

	public List findByPhaseno(Object phaseno) {
		return findByProperty(PHASENO, phaseno);
	}

	public List findByHaswrite(Object haswrite) {
		return findByProperty(HASWRITE, haswrite);
	}

	public List findAll() {
		log.debug("finding all Signalcontrolseq instances");
		try {
			String queryString = "from Signalcontrolseq";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public Signalcontrolseq merge(Signalcontrolseq detachedInstance) {
		log.debug("merging Signalcontrolseq instance");
		try {
			Signalcontrolseq result = (Signalcontrolseq) getHibernateTemplate()
					.merge(detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(Signalcontrolseq instance) {
		log.debug("attaching dirty Signalcontrolseq instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(Signalcontrolseq instance) {
		log.debug("attaching clean Signalcontrolseq instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public static SignalcontrolseqDAO getFromApplicationContext(
			ApplicationContext ctx) {
		return (SignalcontrolseqDAO) ctx.getBean("SignalcontrolseqDAO");
	}
}