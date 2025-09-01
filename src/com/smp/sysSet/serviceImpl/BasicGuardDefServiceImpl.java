package com.smp.sysSet.serviceImpl;

import java.util.List;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.BasicGuardDefDAO;
import com.smp.sysSet.domain.BasicGuardDef;
import com.smp.sysSet.service.IBasicGuardDefService;

public class BasicGuardDefServiceImpl implements IBasicGuardDefService {
	@Override
	public String save(BasicGuardDef param) throws Exception {
		try {
			BasicGuardDefDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).save(param);
			return ErrorInfo.GetErrorMessage(1);
		} catch (Exception e) {
			System.out.println("BasicGuardDefService save exception: " + e.toString());
		}
		return ErrorInfo.GetErrorMessage(2);
	}

	@Override
	public String delete(Integer paramInteger) throws Exception {
		try {
			BasicGuardDef transientInstance = BasicGuardDefDAO
					.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
					.findById(paramInteger.intValue());

			if (transientInstance != null) {
				BasicGuardDefDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
						.delete(transientInstance);
				return ErrorInfo.GetErrorMessage(1);
			} else {
				return "记录不存在";
			}
		} catch (Exception e) {
			System.out.println("BasicGuardDefService delete exception: " + e.toString());
			e.printStackTrace();
			throw e;
		}
	}

	@Override
	public String Update(BasicGuardDef param) throws Exception {
		try {
			BasicGuardDefDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).update(param);
			return ErrorInfo.GetErrorMessage(1);
		} catch (Exception e) {
			System.out.println("BasicGuardDefService update exception: " + e.toString());
			e.printStackTrace();
			throw e;
		}
	}

	@Override
	public List<BasicGuardDef> findAll() throws Exception {
		try {
			return BasicGuardDefDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findAll();
		} catch (Exception ex) {
			ex.printStackTrace();
			// throw ex;
		} // return null;
			// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BasicGuardDef> findBetween(int fromindex, int toindex) throws Exception {
		try {
			// return
			// BasicGuardDefDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance()).findBetween(fromindex,
			// toindex);
		} catch (Exception ex) {
			System.out.println("BasicGuardDefService findBetween exception: " + ex.toString());
			ex.printStackTrace();
			// throw ex;
		} // return null;
			// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<BasicGuardDef> findByCrossid(int crossid) throws Exception {
		try {
			return BasicGuardDefDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
					.findBySigid(crossid);
		} catch (Exception ex) {
			System.out.println("BasicGuardDefService findBetween exception: " + ex.toString());
			ex.printStackTrace();
			// throw ex;
		} // return null;
			// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BasicGuardDef findOneBySignalAndGuard(Integer sigId, Integer guardId) throws Exception {
		// TODO Auto-generated method stub
		try {
			return BasicGuardDefDAO.getFromApplicationContext(ApplicationContextFactory.CreateInstance())
					.findOneBySignalAndGuard(sigId, guardId);
		} catch (Exception ex) {
			System.out.println("BasicGuardDefService findBetween exception: " + ex.toString());
			ex.printStackTrace();
			// throw ex;
		} // return null;
			// TODO Auto-generated method stub
		return null;
	}
}
