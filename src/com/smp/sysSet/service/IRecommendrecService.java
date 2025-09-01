package com.smp.sysSet.service;

import com.smp.sysSet.domain.Recommendhistory;
import com.smp.sysSet.domain.Recommendrec;
import com.smp.sysSet.domain.Signal;
import java.util.List;

public abstract interface IRecommendrecService
{
  public abstract String Insert(Recommendrec paramRecommendrec)
    throws Exception;

  public abstract List<Signal> FindRecommendsig(Integer paramInteger)
    throws Exception;

  public abstract String SaveRecommendsig(Integer paramInteger, List<Signal> paramList)
    throws Exception;

  public abstract String InsertRecommendhistory(Integer paramInteger, Recommendhistory paramRecommendhistory)
    throws Exception;

  public abstract Boolean HasHistory(Integer paramInteger)
    throws Exception;

  public abstract String ClearHistory(Integer paramInteger)
    throws Exception;
}

