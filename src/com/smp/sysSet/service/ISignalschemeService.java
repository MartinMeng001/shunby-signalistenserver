package com.smp.sysSet.service;

import com.smp.common.ApplicationContextFactory;
import com.smp.sysSet.dalImpl.SignalschemeDAO;
import com.smp.sysSet.domain.Signalscheme;
import java.util.List;

public abstract interface ISignalschemeService
{
  public abstract String Insert(Signalscheme paramSignalscheme)
    throws Exception;

  public abstract String Update(Signalscheme paramSignalscheme)
    throws Exception;

  public abstract String updateSchemeNo(Integer paramInteger)
    throws Exception;

  public abstract String Delete(Integer paramInteger)
    throws Exception;

  public abstract String Write(Integer paramInteger)
    throws Exception;

  public abstract Signalscheme FindById(Integer paramInteger)
    throws Exception;

  public abstract List<Signalscheme> FindBySingalId(Integer paramInteger)
    throws Exception;

  public abstract List<Signalscheme> FindBySingalIdEx(Integer paramInteger)
    throws Exception;

  public List<Signalscheme> findModeHeaderIndex(int sigid) 
  	throws Exception;
  
  public abstract List<Signalscheme> FindByNoSingalId(Integer paramInteger)
    throws Exception;
 
}

