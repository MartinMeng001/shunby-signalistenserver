package com.smp.userGroup.daoImpl;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.base.HibernateSessionFactory;
import com.smp.common.ErrorInfo;
import com.smp.userGroup.domain.PubActor;
import com.smp.userGroup.domain.PubUser;
import com.smp.userGroup.domain.PubUserandactor;
import com.smp.userGroup.domain.PubUserandactorId;

/**
 * A data access object (DAO) providing persistence and search support for
 * PubUser entities. Transaction control of the save(), update() and delete()
 * operations can directly support Spring container-managed transactions or they
 * can be augmented to handle user-managed Spring transactions. Each of these
 * methods provides additional information for how to configure it for the
 * desired type of transaction control.
 * 
 * @see package com.smp.sysSet.dalImpl.PubUser
 * @author MyEclipse Persistence Tools
 */

public class PubUserDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory.getLogger(PubUserDAO.class);
	// property constants
	public static final String LOGINNAME = "loginname";
	public static final String PWD = "pwd";
	public static final String ORGNAME = "orgname";
	public static final String EMPNAME = "empname";
	public static final String CONTACTDETAIL = "contactdetail";
	public static final String REMARK = "remark";

	protected void initDao() {
		// do nothing
	}

	public void save(PubUser transientInstance) {
		log.debug("saving PubUser instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(PubUser transientInstance) {
		log.debug("update Trouble instance");
		try {			
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(PubUser persistentInstance) {
		log.debug("deleting PubUser instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public PubUser findById(int id) {
		log.debug("getting PubUser instance with id: " + id);
		try {
			PubUser instance = (PubUser) getHibernateTemplate().get(
					"com.smp.userGroup.domain.PubUser", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(PubUser instance) {
		log.debug("finding PubUser instance by example");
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
		log.debug("finding PubUser instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from PubUser as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findByLoginname(Object loginname) {
		return findByProperty(LOGINNAME, loginname);
	}

	public List findByPwd(Object pwd) {
		return findByProperty(PWD, pwd);
	}

	public List findByOrgname(Object orgname) {
		return findByProperty(ORGNAME, orgname);
	}

	public List findByEmpname(Object empname) {
		return findByProperty(EMPNAME, empname);
	}

	public List findByContactdetail(Object contactdetail) {
		return findByProperty(CONTACTDETAIL, contactdetail);
	}

	public List findByRemark(Object remark) {
		return findByProperty(REMARK, remark);
	}
	
	public int findUser(String username,String password) {
		log.debug("finding one PubUser instances");
		try {
			String queryString = "from PubUser where isactive=1 and loginname='"+username+"' and pwd='"+password+"'";
			return  getHibernateTemplate().find(queryString).size();
		} catch (RuntimeException re) {
			log.error("find user failed", re);
			throw re;
		}
	}

	public List findAll() {
		log.debug("finding all PubUser instances");
		try {
			String queryString = "from PubUser where isactive=1";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public PubUser merge(PubUser detachedInstance) {
		log.debug("merging PubUser instance");
		try {
			PubUser result = (PubUser) getHibernateTemplate().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(PubUser instance) {
		log.debug("attaching dirty PubUser instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(PubUser instance) {
		log.debug("attaching clean PubUser instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public String AddUserWithAuthority(PubUser model, String idList) {
		log.debug("AddUserWithAuthority instance");
		try {
			getHibernateTemplate().save(model);
			if (!idList.equals("")) {
				String[] IDArr = idList.split(",");
				for (int i = 0; i < IDArr.length; i++) {
					PubActor actormdl = (PubActor) getHibernateTemplate().get(PubActor.class,
							Integer.parseInt(IDArr[i]));
					PubUserandactorId uaa = new PubUserandactorId(model,
							actormdl);
					PubUserandactor mdl = new PubUserandactor(uaa);
					getHibernateTemplate().save(mdl);
				}
			}
			return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);

		} catch (RuntimeException re) {
			log.error("AddUserWithAuthority failed", re);
			throw re;

		} 
	}

	public String UpdateUserWithAuthority(PubUser model, String idList) {
		log.debug("UpdateUserWithAuthority instance");
		try {
			getHibernateTemplate().update(model);
			if (!idList.equals("")) {
				String[] IDArr = idList.split(",");
				
				for (int i = 0; i < IDArr.length; i++) {
					PubActor actormdl = (PubActor) getHibernateTemplate().get(PubActor.class,
							Integer.parseInt(IDArr[i]));
					PubUserandactorId uaa = new PubUserandactorId(model,
							actormdl);
					PubUserandactor mdl = new PubUserandactor(uaa);
					getHibernateTemplate().save(mdl);
				}
			}			
			return ErrorInfo.GetErrorMessage(ErrorInfo.ER_NOERROR);

		} catch (RuntimeException re) {
			log.error("UpdateUserWithAuthority failed", re);
			throw re;
		}
	}

	public static PubUserDAO getFromApplicationContext(ApplicationContext ctx) {
		return (PubUserDAO) ctx.getBean("PubUserDAO");
	}
}