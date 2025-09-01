package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasCross;
import com.smp.sysSet.domain.BasRegion;
import java.util.List;

public abstract interface IBasRegionService
{
  public abstract String Insert(BasRegion paramBasRegion)
    throws Exception;

  public abstract String Update(BasRegion paramBasRegion)
    throws Exception;

  public abstract String Delete(int paramInt)
    throws Exception;

  public abstract BasRegion FindById(int paramInt)
    throws Exception;

  public abstract List<BasRegion> FindAll()
    throws Exception;

  public abstract List<BasCross> FindByRegionId(int paramInt)
    throws Exception;
}

