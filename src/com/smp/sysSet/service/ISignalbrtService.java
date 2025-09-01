package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalbrt;
import java.util.List;

public abstract interface ISignalbrtService
{
  public abstract String save(Signalbrt paramSignalbrt)
    throws Exception;

  public abstract String delete(Integer paramInteger)
    throws Exception;

  public abstract String Update(Signalbrt paramSignalbrt)
    throws Exception;

  public abstract Signalbrt findById(Integer paramInteger)
    throws Exception;

  public abstract List<Signalbrt> findAll()
    throws Exception;

  public abstract List<Signalbrt> findAllWithSignal(Integer paramInteger)
    throws Exception;

  public abstract boolean isRouteIdExist(Integer paramInteger1, Integer paramInteger2, Integer paramInteger3);
}
