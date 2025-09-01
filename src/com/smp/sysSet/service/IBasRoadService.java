package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasRoad;
import java.util.List;

public abstract interface IBasRoadService
{
  public abstract String Insert(BasRoad paramBasRoad)
    throws Exception;

  public abstract String Update(BasRoad paramBasRoad)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract BasRoad FindById(Integer paramInteger)
    throws Exception;

  public abstract List<BasRoad> FindAll()
    throws Exception;
}
