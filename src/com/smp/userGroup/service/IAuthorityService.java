package com.smp.userGroup.service;

import java.util.List;

import com.smp.userGroup.domain.PubActorandarea;
import com.smp.userGroup.domain.PubActorandmodule;

public interface IAuthorityService {
	public String AddBusinessAuthority(List<PubActorandmodule> actorandModel);
	public String AddAreaAuthority(List<PubActorandarea> modelArea);
}
