package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasTrafficjams;
import java.util.List;

public abstract interface IBasTrafficJamsService
{
  public abstract String Insert(BasTrafficjams paramBasTrafficjams)
    throws Exception;

  public abstract String Update(BasTrafficjams paramBasTrafficjams)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract BasTrafficjams FindById(Integer paramInteger)
    throws Exception;

  public abstract List<BasTrafficjams> FindAll()
    throws Exception;
}

