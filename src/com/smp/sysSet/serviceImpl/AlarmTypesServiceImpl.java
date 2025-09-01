package com.smp.sysSet.serviceImpl;

import java.sql.Timestamp;
import java.util.List;

import org.hibernate.HibernateException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smp.common.ApplicationContextFactory;
import com.smp.common.ErrorInfo;
import com.smp.sysSet.dalImpl.AlarmTypesDao;
import com.smp.sysSet.domain.AlarmTypes;
import com.smp.sysSet.service.IAlarmTypesService;

/**
 * 报警类型管理服务实现类 (适配现有模式)
 */
@Service("alarmTypesService")
@Transactional
public class AlarmTypesServiceImpl implements IAlarmTypesService {

    @Override
    public String save(AlarmTypes param) throws Exception {
        try {
            // 设置创建和更新时间
            Timestamp currentTime = new Timestamp(System.currentTimeMillis());
            param.setCreatedAt(currentTime);
            param.setUpdatedAt(currentTime);
            
            // 保存对象
            AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).save(param);
            return ErrorInfo.GetErrorMessage(1);
        } catch (Exception e) {
            System.out.println("保存报警类型失败: " + e.toString());
        }
        return ErrorInfo.GetErrorMessage(2);
    }

    @Override
    public String delete(Long id) throws Exception {
        try {
            AlarmTypes alarmType = AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findById(id);
            if (alarmType != null) {
                AlarmTypesDao.getFromApplicationContext(
                    ApplicationContextFactory.CreateInstance()).delete(alarmType);
                return ErrorInfo.GetErrorMessage(1);
            } else {
                return "notFound";
            }
        } catch (Exception e) {
            System.out.println("删除报警类型失败: " + e.toString());
        }
        return ErrorInfo.GetErrorMessage(2);
    }

    @Override
    public String update(AlarmTypes param) throws Exception {
        try {
            // 更新时间
            param.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
            
            // 更新对象
            AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).update(param);
            return ErrorInfo.GetErrorMessage(1);
        } catch (Exception e) {
            System.out.println("更新报警类型失败: " + e.toString());
        }
        return ErrorInfo.GetErrorMessage(2);
    }

    @Override
    public List<AlarmTypes> findAll() throws Exception {
        try {
            return AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findAll();
        } catch (Exception ex) {
            System.out.println("查询所有报警类型失败: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public List<AlarmTypes> findBetween(int fromIndex, int toIndex) throws Exception {
        try {
            //return AlarmTypesDao.getFromApplicationContext(
            //    ApplicationContextFactory.CreateInstance()).findPage(fromIndex, toIndex - fromIndex);
        } catch (Exception ex) {
            System.out.println("分页查询报警类型失败: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public AlarmTypes findByAlarmCode(String alarmCode) throws Exception {
        try {
            return AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findByAlarmCode(alarmCode);
        } catch (Exception ex) {
            System.out.println("根据报警代码查询报警类型失败: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public List<AlarmTypes> findByCategory(String category) throws Exception {
        try {
            return AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findByCategory(category);
        } catch (Exception ex) {
            System.out.println("根据类别查询报警类型失败: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public List<AlarmTypes> findByAlarmLevel(Integer alarmLevel) throws Exception {
        try {
            return AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findByAlarmLevel(alarmLevel);
        } catch (Exception ex) {
            System.out.println("根据报警等级查询报警类型失败: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }

    @Override
    public List<AlarmTypes> findActiveAlarmTypes() throws Exception {
        try {
            return AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findActiveAlarmTypes();
        } catch (Exception ex) {
            System.out.println("查询启用状态的报警类型失败: " + ex.toString());
            ex.printStackTrace();
        }
        return null;
    }
    
    @Override
    public boolean isAlarmTypeEnabled(String alarmCode) throws Exception {
        try {
            AlarmTypes alarmType = AlarmTypesDao.getFromApplicationContext(
                ApplicationContextFactory.CreateInstance()).findByAlarmCode(alarmCode);
            if (alarmType == null) {
                return false; // 报警类型不存在，视为未启用
            }
            return alarmType.getIsActive() != null && alarmType.getIsActive() == 1;
        } catch (Exception ex) {
            System.out.println("检查报警类型是否启用失败: " + ex.toString());
            ex.printStackTrace();
            throw new Exception("检查报警类型是否启用失败: " + ex.getMessage(), ex);
        }
    }
}