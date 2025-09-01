package com.smp.sysSet.dal;

import java.util.List;

import com.smp.sysSet.domain.BasicGuardDef;

public interface IBasicGuardDefDao {
	void save(BasicGuardDef guardDef);
    void update(BasicGuardDef guardDef);
    void delete(BasicGuardDef guardDef);
    BasicGuardDef findById(Long id);
    List<BasicGuardDef> findAll();
    List<BasicGuardDef> findBySigId(Integer sigId);
    List<BasicGuardDef> findByGuardId(Integer guardId);
}
