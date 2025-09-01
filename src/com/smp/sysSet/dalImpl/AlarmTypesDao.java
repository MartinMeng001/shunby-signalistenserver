package com.smp.sysSet.dalImpl;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

import com.smp.sysSet.domain.AlarmTypes;

/**
 * 报警类型数据访问对象
 */
public class AlarmTypesDao extends HibernateDaoSupport {
    
    public static AlarmTypesDao getFromApplicationContext(ApplicationContext ctx) {
        return (AlarmTypesDao) ctx.getBean("AlarmTypesDao"); // 注意这里改成大写开头
    }
    
    protected void initDao() {
    }
    
    public void save(AlarmTypes transientInstance) throws Exception {
        try {
            getHibernateTemplate().save(transientInstance);
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao save Exception: " + re.toString());
            throw re;
        }
    }
    
    public void update(AlarmTypes transientInstance) throws Exception {
        try {
            getHibernateTemplate().update(transientInstance);
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao update Exception: " + re.toString());
            throw re;
        }
    }
    
    public void delete(AlarmTypes transientInstance) throws Exception {
        try {
            getHibernateTemplate().delete(transientInstance);
        } catch (RuntimeException re) {
            throw re;
        }
    }
    
    public AlarmTypes findById(Long id) {
        try {
            return (AlarmTypes) getHibernateTemplate().get("com.smp.sysSet.domain.AlarmTypes", id);
        } catch (RuntimeException re) {
            throw re;
        }
    }
    
    public AlarmTypes findByAlarmCode(String alarmCode) {
        try {
            List<AlarmTypes> list = getHibernateTemplate().find(
                "from AlarmTypes as model where model.alarmCode = ?", alarmCode);
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            return null;
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao findByAlarmCode Exception: " + re.toString());
            re.printStackTrace();
            return null;
        }
    }
    
    public List<AlarmTypes> findAll() {
        try {
            String queryString = "from AlarmTypes order by id asc";
            return getHibernateTemplate().find(queryString);
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao findAll Exception: " + re.toString());
        }
        return null;
    }
    
    public List<AlarmTypes> findBetween(int fromIndex, int toIndex) {
        try {
            List<AlarmTypes> allList = findAll();
            if (allList != null && allList.size() > fromIndex) {
                int endIndex = Math.min(toIndex, allList.size());
                return allList.subList(fromIndex, endIndex);
            }
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao findBetween Exception: " + re.toString());
        }
        return null;
    }
    
    public List<AlarmTypes> findByCategory(String category) {
        try {
            return getHibernateTemplate().find(
                "from AlarmTypes as model where model.category = ? order by alarmCode", category);
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao findByCategory Exception: " + re.toString());
        }
        return null;
    }
    
    public List<AlarmTypes> findByAlarmLevel(Integer alarmLevel) {
        try {
            return getHibernateTemplate().find(
                "from AlarmTypes as model where model.alarmLevel = ? order by alarmCode", alarmLevel);
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao findByAlarmLevel Exception: " + re.toString());
        }
        return null;
    }
    
    public List<AlarmTypes> findActiveAlarmTypes() {
        try {
            return getHibernateTemplate().find(
                "from AlarmTypes as model where model.isActive = 1 order by category, alarmCode");
        } catch (RuntimeException re) {
            System.out.println("AlarmTypesDao findActiveAlarmTypes Exception: " + re.toString());
        }
        return null;
    }
}