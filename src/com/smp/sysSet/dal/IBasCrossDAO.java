package com.smp.sysSet.dal;

import com.smp.sysSet.domain.BasCross;
import java.util.List;

public abstract interface IBasCrossDAO
{
  public abstract void save(BasCross paramBasCross);

  public abstract void delete(BasCross paramBasCross);

  public abstract void update(BasCross paramBasCross);

  public abstract BasCross findById(int paramInt);

  public abstract List<BasCross> findAll();
}
