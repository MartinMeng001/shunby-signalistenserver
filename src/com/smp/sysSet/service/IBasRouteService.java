package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRoute;
import java.util.List;

public abstract interface IBasRouteService
{
  public abstract String save(BasRoute paramBasRoute)
    throws Exception;

  public abstract String delete(Integer paramInteger)
    throws Exception;

  public abstract String update(BasRoute paramBasRoute)
    throws Exception;

  public abstract BasRoute findById(Integer paramInteger)
    throws Exception;

  public abstract List<BasRoute> findAll()
    throws Exception;

  public abstract List<BasRoute> findByoutCross(BasCross paramBasCross)
    throws Exception;
}
