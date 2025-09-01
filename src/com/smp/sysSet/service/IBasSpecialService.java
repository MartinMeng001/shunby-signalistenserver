package com.smp.sysSet.service;

import com.smp.sysSet.domain.BasSpecial;
import com.smp.sysSet.domain.BasSpecialcross;
import com.smp.sysSet.domain.BasSpecialitem;
import com.smp.sysSet.domain.BasSpecialitemcontrol;
import com.smp.sysSet.domain.Signal;
import java.util.List;

public abstract interface IBasSpecialService
{
  public abstract String Insert(BasSpecial paramBasSpecial)
    throws Exception;

  public abstract String Update(BasSpecial paramBasSpecial)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract BasSpecial FindById(Integer paramInteger)
    throws Exception;

  public abstract List<BasSpecial> FindAll()
    throws Exception;

  public abstract List<Signal> FindBySpecialId(Integer paramInteger)
    throws Exception;

  public abstract String SaveItem(Integer paramInteger, List<Signal> paramList)
    throws Exception;

  public abstract List<BasSpecialcross> FindItemById(Integer paramInteger)
    throws Exception;

  public abstract String InsertPeriod(Integer paramInteger, List<BasSpecialitem> paramList)
    throws Exception;

  public abstract String UpdatePeriod(Integer paramInteger, List<BasSpecialitem> paramList)
    throws Exception;

  public abstract List<BasSpecialitem> FindAllPeriod(Integer paramInteger)
    throws Exception;

  public abstract String InsertPeriodControl(Integer paramInteger, List<BasSpecialitemcontrol> paramList)
    throws Exception;

  public abstract String UpdatePeriodControl(Integer paramInteger, List<BasSpecialitemcontrol> paramList)
    throws Exception;

  public abstract List<BasSpecialitemcontrol> FindAllPeriodControl(Integer paramInteger)
    throws Exception;

  public abstract String WriteControl(Integer paramInteger)
    throws Exception;
}

