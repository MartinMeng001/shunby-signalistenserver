package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasTrafficjamsDAO;
import com.smp.sysSet.domain.BasTrafficjams;
import com.smp.sysSet.service.IBasTrafficJamsService;
import java.util.List;

public class BasTrafficJamsService
  implements IBasTrafficJamsService
{
  public String Insert(BasTrafficjams transientInstance)
    throws Exception
  {
    BasTrafficjamsDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).save(transientInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String Update(BasTrafficjams persistentInstance) throws Exception
  {
    BasTrafficjamsDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).update(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String Delete(Integer id) throws Exception
  {
    BasTrafficjamsDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).delete(FindById(id));
    return ErrorInfo.GetErrorMessage(1);
  }

  public BasTrafficjams FindById(Integer id) throws Exception
  {
    return BasTrafficjamsDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findById(id);
  }

  public List<BasTrafficjams> FindAll() throws Exception
  {
    return BasTrafficjamsDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findAll();
  }
}
