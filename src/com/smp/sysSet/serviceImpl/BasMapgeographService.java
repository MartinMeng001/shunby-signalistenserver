package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasMapgeographDAO;
import com.smp.sysSet.domain.BasMapgeograph;
import com.smp.sysSet.service.IBasMapgeographService;
import java.util.List;

public class BasMapgeographService
  implements IBasMapgeographService
{
  public String save(BasMapgeograph transientInstance)
    throws Exception
  {
    try
    {
      BasMapgeographDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).save(transientInstance);
      return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
    }
    return ErrorInfo.GetErrorMessage(2);
  }

  public List<BasMapgeograph> findAll()
  {
    try
    {
      return BasMapgeographDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
    }
    catch (Exception ex) {
      ex.printStackTrace();
    }return null;
  }

  public String Update(BasMapgeograph persistentInstance) throws Exception
  {
    try
    {
      BasMapgeographDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).update(
        persistentInstance);
      return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
    }
    return ErrorInfo.GetErrorMessage(2);
  }

  public String delete(Integer id) throws Exception
  {
    try
    {
      BasMapgeograph transientInstance = BasMapgeographDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).findById(id);
      transientInstance.setIsactive("0");
      transientInstance.setScreenshotfile("");
      BasMapgeographDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).update(
        transientInstance);
      return ErrorInfo.GetErrorMessage(1); } catch (Exception e) {
    }
    return ErrorInfo.GetErrorMessage(2);
  }

  public BasMapgeograph findById(Integer id) throws Exception
  {
    try
    {
      return BasMapgeographDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findById(id);
    } catch (Exception ex) {
      ex.printStackTrace();
    }return null;
  }

  public BasMapgeograph findBydefault(Integer id) throws Exception
  {
    BasMapgeograph rtn = new BasMapgeograph();
    try {
      List rtnlist = BasMapgeographDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findByScreenshotfile("1");
      return rtnlist.size() > 0 ? (BasMapgeograph)rtnlist.get(0) : null;
    }
    catch (Exception ex) {
      ex.printStackTrace();
    }return null;
  }
}
