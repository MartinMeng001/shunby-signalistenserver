package com.smp.common;

import com.smp.sysSet.dal.IBasCrossDAO;
import com.smp.sysSet.dal.IBasMapgeographDAO;
import com.smp.sysSet.dal.IBasRouteDAO;
import com.smp.sysSet.dalImpl.BasCrossDAO;
import com.smp.sysSet.dalImpl.BasMapgeographDAO;
import com.smp.sysSet.dalImpl.BasRouteDAO;
import com.smp.userGroup.dao.IAuthorityDal;
import com.smp.userGroup.dao.IModuleDao;
import com.smp.userGroup.dao.IModuleeventDao;
import com.smp.userGroup.dao.ISigAreaDao;
import com.smp.userGroup.dao.IUserDao;
import com.smp.userGroup.dao.IUserGroupDao;

public  class DALCreateFactory {
	/*public static IUserGroupDao CreateUserGroupDaoImp()
	{
	    return new UserGroupDaoImpl();
	}
	public static IUserDao CreateUserDalImpl()
	{
	    return new UserDalImpl();
	}
	
	public static IModuleDao CreateModuleDaoImpl()
	{
	    return new ModuleDaoImpl();
	}
	public static IModuleeventDao CreateModuleeventDaoImpl()
	{
	    return new ModuleeventDaoImpl();
	}
	public static ISigAreaDao CreateSigAreaDaoImpl()
	{
	    return new SigAreaDaoImpl();
	}
	public static IAuthorityDal CreateAuthorityDalImpl()
	{
	    return new AuthorityDalImpl();
	}*/
	public static IBasCrossDAO CreateBasCrossDAOImpl()
	{
	    return new BasCrossDAO();
	}
	public static IBasRouteDAO CreateBasRouteDAOImpl()
	{
	    return new BasRouteDAO();
	}
	/*public static IBasMapgeographDAO CreateBasMapgeographDAOImpl()
	{
	    return new BasMapgeographDAO();
	}*/
}
