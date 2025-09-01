package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasCross;
import java.util.List;

public abstract interface IBasCrossService
{
  public abstract String save(BasCross paramBasCross)
    throws Exception;

  public abstract String delete(Integer paramInteger)
    throws Exception;

  public abstract String Update(BasCross paramBasCross)
    throws Exception;

  public abstract BasCross findById(Integer paramInteger)
    throws Exception;

  public abstract List<BasCross> findAll()
    throws Exception;

  public abstract List<BasCross> findAllWithSignal()
    throws Exception;

  public abstract List<BasCross> findAllWithsbAndownSignal()
    throws Exception;

  public abstract List<BasCross> findByIDS(String paramString)
    throws Exception;

  public abstract List findByRegionID(int paramInt)
    throws Exception;

  public abstract String deleteChannel(Integer paramInteger)
    throws Exception;
}

