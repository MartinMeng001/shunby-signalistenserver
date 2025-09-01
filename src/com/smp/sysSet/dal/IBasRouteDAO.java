package com.smp.sysSet.dal;

import com.smp.sysSet.domain.BasRoute;

public abstract interface IBasRouteDAO
{
  public abstract void save(BasRoute paramBasRoute);

  public abstract void delete(BasRoute paramBasRoute);

  public abstract void update(BasRoute paramBasRoute);

  public abstract BasRoute findById(int paramInt);
}
