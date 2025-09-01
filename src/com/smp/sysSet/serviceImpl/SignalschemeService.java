package com.smp.sysSet.serviceImpl;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.SignalschemeDAO;
import com.smp.sysSet.dalImpl.SignalschemeTrainDAO;
import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.domain.SignalschemeTrain;
import com.smp.sysSet.service.ISignalschemeService;
import java.util.Iterator;
import java.util.List;
import org.springframework.context.ApplicationContext;

public class SignalschemeService
  implements ISignalschemeService
{
  public String Insert(Signalscheme persistentInstance)
    throws Exception
  {
    String isAvailable = "1";
    persistentInstance.setavailable(isAvailable);
    SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }
  public String InsertTrain(SignalschemeTrain persistentInstance) throws Exception {
    String isAvailable = "1";
    persistentInstance.setAvailable(isAvailable);
    SignalschemeTrainDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }
  public String DeleteTrain(SignalschemeTrain persistentInstance) throws Exception {
    String isAvailable = "0";
    persistentInstance.setAvailable(isAvailable);
    SignalschemeTrainDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String Update(Signalscheme persistentInstance) throws Exception {
    if ((persistentInstance.getControlmode().intValue() != 8) && (persistentInstance.getControlmode().intValue() != 9))
    {//(persistentInstance.getControlmode().intValue() != 7) && 
      SignalschemeDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).DeleteSignalStageTable(persistentInstance.getSchemeid());
      SignalschemeDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).update(persistentInstance);
    }
    return ErrorInfo.GetErrorMessage(1);
  }
  public String UpdateTrain(SignalschemeTrain persistentInstance) throws Exception {
    SignalschemeTrainDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).DeleteSignalStageTable(persistentInstance.getSchemeid());
    SignalschemeTrainDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).save(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String UpdateForJob(Signalscheme persistentInstance, ApplicationContext context) {
    SignalschemeDAO.getFromApplicationContext(context).DeleteSignalStageTable(persistentInstance.getSchemeid());
    SignalschemeDAO.getFromApplicationContext(context).update(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String updateSchemeNo(Integer Sigid) throws Exception {
    SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).updateSchemeNo(Sigid);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String Delete(Integer id)
    throws Exception
  {
    Signalscheme persistentInstance = FindById(id);
    String NotisAvailable = "0";
    persistentInstance.setavailable(NotisAvailable);
    SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).update(persistentInstance);
    return ErrorInfo.GetErrorMessage(1);
  }

  public String Write(Integer id) throws Exception
  {
    String haswrite = "1";
    Iterator iter = FindBySingalId(id).iterator();
    while (iter.hasNext())
    {
      Signalscheme persistentInstances = (Signalscheme)iter.next();
      persistentInstances.setHaswrite(haswrite);
      SignalschemeDAO.getFromApplicationContext(
        ApplicationContextFactory.CreateInstance()).attachDirty(persistentInstances);
    }
    return ErrorInfo.GetErrorMessage(1);
  }

  public Signalscheme FindById(Integer id) throws Exception
  {
    return SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findById(id);
  }
  public SignalschemeTrain FindTrainById(Integer id) throws Exception {
    return SignalschemeTrainDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findById(id);
  }

  public List<Signalscheme> FindBySingalId(Integer id) throws Exception
  {
    return SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
  }
  public List<SignalschemeTrain> FindTrainBySingalId(Integer id) throws Exception {
    return SignalschemeTrainDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByProperty("signal", new SignalService().FindById(id));
  }

  public List<Signalscheme> FindBySingalIdEx(Integer id) throws Exception {
    return SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByPropertyEx("signal", new SignalService().FindById(id));
  }
  public List<SignalschemeTrain> FindBySingalIdTrainEx(Integer id) throws Exception {
    return SignalschemeTrainDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByPropertyEx("signal", new SignalService().FindById(id));
  }

  public List<Signalscheme> FindByNoSingalId(Integer id) throws Exception {
    return SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByNoSignal("signal", new SignalService().FindById(id));
  }

  public Signalscheme FindByIdForJob(Integer id, ApplicationContext context) throws Exception {
    return SignalschemeDAO.getFromApplicationContext(context).findById(id);
  }

  public Signalscheme findBySchemeno(int sigid, short controlmode, int schemeno) {
    return SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findBySchemeno(sigid, controlmode, schemeno);
  }
  public List<Signalscheme> findByControlEX(int sigid, short controlmode) {
    return SignalschemeDAO.getFromApplicationContext(
      ApplicationContextFactory.CreateInstance()).findByControlEx(sigid, controlmode);
  }
@Override
public List<Signalscheme> findModeHeaderIndex(int sigid) throws Exception {
	// TODO Auto-generated method stub
	return SignalschemeDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findModeHeaderIndex(sigid);
	//return null;
}
  
}
