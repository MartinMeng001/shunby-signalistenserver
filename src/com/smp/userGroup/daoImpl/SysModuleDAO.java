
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
import com.smp.common.ErrorInfo;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRegion;
import com.smp.userGroup.domain.PubActor;
import com.smp.userGroup.domain.PubUserandactor;
import com.smp.userGroup.domain.PubUserandactorId;
import com.smp.userGroup.domain.SysModule;

/**
 * A data access object (DAO) providing persistence and search support for
 * SysModule entities. Transaction control of the save(), update() and delete()
 * operations can directly support Spring container-managed transactions or they
 * can be augmented to handle user-managed Spring transactions. Each of these
 * methods provides additional information for how to configure it for the
 * desired type of transaction control.
 * 
 * @author MyEclipse Persistence Tools
 */

public class SysModuleDAO extends HibernateDaoSupport {
	private static final Logger log = LoggerFactory
			.getLogger(SysModuleDAO.class);
	// property constants
	public static final String MODULENAME = "modulename";
	public static final String MODULENO = "moduleno";
	public static final String NEEDRIGHT = "needright";

	protected void initDao() {
		// do nothing
	}

	public void save(SysModule transientInstance) {
		log.debug("saving SysModule instance");
		try {
			getHibernateTemplate().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
    public void update(SysModule transientInstance) {
		log.debug("update Trouble instance");
		try {
			getHibernateTemplate().update(transientInstance);
			log.debug("update successful");
		} catch (RuntimeException re) {
			log.error("update  failed", re);
			throw re;
		}
	}

	public void delete(SysModule persistentInstance) {
		log.debug("deleting SysModule instance");
		try {
			getHibernateTemplate().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}

	public SysModule findById(int id) {
		log.debug("getting SysModule instance with id: " + id);
		try {
			SysModule instance = (SysModule) getHibernateTemplate().get(
					"com.smp.userGroup.domain.SysModule", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}

	public List findByExample(SysModule instance) {
		log.debug("finding SysModule instance by example");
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
		log.debug("finding SysModule instance with property: " + propertyName
				+ ", value: " + value);
		try {
			String queryString = "from SysModule as model where model."
					+ propertyName + "= ?";
			return getHibernateTemplate().find(queryString, value);
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List findByModulename(Object modulename) {
		return findByProperty(MODULENAME, modulename);
	}

	public List findByModuleno(Object moduleno) {
		return findByProperty(MODULENO, moduleno);
	}

	public List findByNeedright(Object needright) {
		return findByProperty(NEEDRIGHT, needright);
	}

	public List findAll() {
		log.debug("finding all SysModule instances");
		try {
			String queryString = "from SysModule";
			return getHibernateTemplate().find(queryString);
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	public SysModule merge(SysModule detachedInstance) {
		log.debug("merging SysModule instance");
		try {
			SysModule result = (SysModule) getHibernateTemplate().merge(
					detachedInstance);
			log.debug("merge successful");
			return result;
		} catch (RuntimeException re) {
			log.error("merge failed", re);
			throw re;
		}
	}

	public void attachDirty(SysModule instance) {
		log.debug("attaching dirty SysModule instance");
		try {
			getHibernateTemplate().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	public void attachClean(SysModule instance) {
		log.debug("attaching clean SysModule instance");
		try {
			getHibernateTemplate().lock(instance, LockMode.NONE);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	@SuppressWarnings("unchecked")
	public ArrayList<SysModule>  GetListByActorID(int actorid)
	{		
		log.debug("finding  GetListByActorID from region");        
		try {
			final String Sql ="select distinct(t.module_id) from pub_actorandmodule t where t.actor_id=" +actorid;
			return(ArrayList<SysModule>) this.getHibernateTemplate().execute(new HibernateCallback()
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
	    		    	hql ="from SysModule item where  item.moduleId in ("+id+")";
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

	public static SysModuleDAO getFromApplicationContext(ApplicationContext ctx) {
		return (SysModuleDAO) ctx.getBean("SysModuleDAO");
	}
}