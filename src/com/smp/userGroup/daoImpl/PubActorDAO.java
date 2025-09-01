package com.smp.userGroup.daoImpl;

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
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRegion;
import com.smp.userGroup.domain.PubActor;

/**
 * A data access object (DAO) providing persistence and search support for
 * PubActor entities. Transaction control of the save(), update() and delete()
 * operations can directly support Spring container-managed transactions or they
 * can be augmented to handle user-managed Spring transactions. Each of these
 * methods provides additional information for how to configure it for the
 * desired type of transaction control.
 * 
 * @see package com.smp.sysSet.dalImpl.PubActor
 * @author MyEclipse Persistence Tools
 */

public class PubActorDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(PubActorDAO.class);
	// property constants
	public static final String ACTORNAME = "actorname";
	public static final String REMARK = "remark";

	protected void initDao() {
		// do nothing
	}

	public void save(PubActor transientInstance) {
		log.debug("saving PubActor instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(PubActor transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(PubActor persistentInstance) {
		log.debug("deleting PubActor instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public PubActor findById(int id) {
		log.debug("getting PubActor instance with id: " + id);
		try {
			PubActor instance = (PubActor) getHibernateTemplate().get(
					"com.smp.userGroup.domain.PubActor", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(PubActor instance) {
		log.debug("finding PubActor instance by example");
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
		log.debug("finding PubActor instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from PubActor as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findByActorname(Object actorname) {
		return findByProperty(ACTORNAME, actorname);
	}

	public List findByRemark(Object remark) {
		return findByProperty(REMARK, remark);
	}

	public List findAll() {
		log.debug("finding all PubActor instances");
		try {
			String queryString = "from PubActor where isactive=1";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public PubActor merge(PubActor detachedInstance) {
		log.debug("merging PubActor instance");
		try {
			PubActor result = (PubActor) getHibernateTemplate().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(PubActor instance) {
		log.debug("attaching dirty PubActor instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(PubActor instance) {
		log.debug("attaching clean PubActor instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<PubActor> GetHaveUser(int userID)
	{
		log.debug("GetHaveUser clean PubActor instance");
		ArrayList<PubActor> list;
		try {
			final String Sql ="select  distinct(t.actor_id)  from pub_userandactor t where t.id=" +userID;
			
			return(ArrayList<PubActor>) this.getHibernateTemplate().execute(new HibernateCallback()
				{  
		            @SuppressWarnings("unchecked")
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
		    			 hql ="from PubActor item where item.isactive=1 and item.actorId in ("+ids.substring(0, ids.length()-1)+")";
		    		    }else
		    		    {
		    		    	return null;
		    		    }
		    		    return (ArrayList<PubActor>)session.createQuery(hql).list();	 
		            }
				});			
		} catch (RuntimeException re) {
			log.error("failed", re);
			throw re;
		}
	}

	public static PubActorDAO getFromApplicationContext(ApplicationContext ctx) {
		return (PubActorDAO) ctx.getBean("PubActorDAO");
	}

	
}