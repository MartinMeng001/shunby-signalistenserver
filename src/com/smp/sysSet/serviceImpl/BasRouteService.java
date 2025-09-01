package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasRouteDAO;
import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRoute;
import com.smp.sysSet.service.IBasRouteService;
import java.util.List;

public class BasRouteService
  implements IBasRouteService
{
  public String save(BasRoute transientInstance)
    throws Exception
  {
    BasRouteDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).save(
      transientInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String delete(Integer id) throws Exception {
    BasRoute transientInstance = BasRouteDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findById(id.intValue());
    transientInstance.setIsactive("0");
    BasRouteDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).update(
      transientInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String update(BasRoute transientInstance) throws Exception {
    BasRouteDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).update(
      transientInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public BasRoute findById(Integer id) throws Exception {
    BasRoute transientInstance = BasRouteDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findById(id.intValue());
    return transientInstance;
  }

  public List<BasRoute> findAll() throws Exception
  {
    List mdlList = BasRouteDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    return mdlList;
  }

  public List<BasRoute> findByoutCross(BasCross cross) throws Exception {
    List mdlList = BasRouteDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByProperty("basCrossByOutcrossid", cross);
    return mdlList;
  }
}
