package com.smp.sysSet.service;

import com.smp.sysSet.domain.Signalevent;
import java.util.Date;
import java.util.List;

public abstract interface ISignaleventService
{
  public abstract String Insert(Signalevent paramSignalevent)
    throws Exception;

  public abstract List<Signalevent> FindAll()
    throws Exception;

  public abstract List<Signalevent> FindBySingalId(Integer paramInteger)
    throws Exception;

  public abstract List<Signalevent> FindByDate(Date paramDate)
    throws Exception;

  public abstract List<Signalevent> FindByCondition(Date paramDate1, Date paramDate2)
    throws Exception;

  public abstract List<Signalevent> FindByType(int paramInt1, int paramInt2)
    throws Exception;

  public abstract int IsCanInsert(int paramInt1, int paramInt2, int paramInt3, String paramString, Date paramDate)
    throws Exception;
}

