package com.smp.userGroup.dao;

import java.util.List;

import com.smp.userGroup.domain.PubActorandarea;
import com.smp.userGroup.domain.PubActorandmodule;

public interface IAuthorityDal {

	public String AddBusinessAuthority(List<PubActorandmodule> actorandModel);
	public String AddAreaAuthority(List<PubActorandarea> modelArea);
}
