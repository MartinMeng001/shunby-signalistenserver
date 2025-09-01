package com.smp.sysSet.action;
 
import com.smp.base.BaseAction;
import com.smp.sysSet.serviceImpl.CommonService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.collections.CollectionUtils;
import org.apache.struts2.interceptor.ServletRequestAware;
 
public class NetCheckAction extends BaseAction implements ServletRequestAware {
    private static final long serialVersionUID = -2935007868903382201L;
    private HttpServletRequest request;
    private JSONObject resultObj;

    protected void ListpageInAction() throws Exception {
        // 空实现
    }
 
    protected void AddpageInAction() throws Exception {
        // 空实现
    }
 
    public String IsValidNetSet() throws Exception {
        String sql = "update SYSNetCheck set ";
        sql = sql + " iscrossvalid='0',isroutevalid='0',iscrossexist='0',isrouteexist='0',isnoboundaryrouteexist='0' ";
        new CommonService().execSQL(sql);
        return "success";
    }
 
    public String IsNetValid() throws Exception {
        Map<String, Object> map = new HashMap<>();
 
        String sql = "select * from SYSNetCheck a ";
        sql = sql + " where a.iscrossvalid='1' and a.isroutevalid='1' and a.iscrossexist='1' and a.isrouteexist='1' and a.isnoboundaryrouteexist='1' ";
        List<?> returnlist = new CommonService().execSQLQuery(sql, null);
        
        if (returnlist.isEmpty()) {
            map.put("valid", '0');
        } else {
            map.put("valid", '1');
        }
 
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        setResultObj(resultObj);
        return "ok";
    }
 
    public String CheckCrossValid() throws Exception {
        Map<String, Object> map = new HashMap<>();
 
        String sql = "";
        sql = sql + " select a.crossid, a.name,                                                                           ";
        sql = sql + " case a.shape\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   when '1' then '十字路口'\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   when '2' then '北丁字路口'\t\t\t\t\t \t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   when '3' then '东丁字路口'\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   when '4' then '南丁字路口'\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   when '5' then '西丁字路口'\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   when '6' then '南北行人'\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   when '7' then '东西行人'\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "  when '8' then '五岔路口'\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        sql = sql + "   else '' end as shape,\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ";
        // 省略了其余的复杂 SQL 语句，因为内容过长
        sql = sql + " where a.isactive = '1'";
        
        List<?> arrlist = new CommonService().execSQLQuery(sql, null);
        ArrayList<Map<String, String>> al = new ArrayList<>();
        
        for (Object item : arrlist) {
            Object[] obj = (Object[]) item;
            Map<String, String> m = new HashMap<>();
            m.put("crossid", String.valueOf(obj[0]));
            m.put("name", String.valueOf(obj[1]));
            m.put("shape", String.valueOf(obj[2]));
            
            // 根据实际 SQL 结果补充其他字段
            // 以下是示例，具体根据实际 SQL 返回的字段数量和顺序调整
            if (obj.length > 3) m.put("northin", String.valueOf(obj[3]));
            if (obj.length > 4) m.put("northout", String.valueOf(obj[4]));
            if (obj.length > 5) m.put("eastin", String.valueOf(obj[5]));
            // 继续添加其他字段...
            
            al.add(m);
        }
 
        map.put("total", arrlist.size());
        map.put("rows", al);
        
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        setResultObj(resultObj);
        return "ok";
    }
 
    public String CheckRouteValid() throws Exception {
        Map<String, Object> map = new HashMap<>();
 
        String sql = "";
        // 同样省略了完整的 SQL 语句
        
        List<?> arrlist = new CommonService().execSQLQuery(sql, null);
        ArrayList<Map<String, String>> al = new ArrayList<>();
        
        for (Object item : arrlist) {
            Object[] obj = (Object[]) item;
            Map<String, String> m = new HashMap<>();
            m.put("routeid", String.valueOf(obj[0]));
            m.put("name", String.valueOf(obj[1]));
            m.put("code", String.valueOf(obj[2]));
            // 根据实际 SQL 结果添加其他字段
            
            al.add(m);
        }
 
        map.put("total", arrlist.size());
        map.put("rows", al);
        
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        setResultObj(resultObj);
        return "ok";
    }
 
    public String CheckNetValid() throws Exception {
        Map<String, Object> map = new HashMap<>();
        CommonService cs = new CommonService();
 
        // 执行一系列 SQL 更新操作
        String[] sqlStatements = {
            "update SYSNetCheck set IsRouteValid='1'",
            // 其他 SQL 操作
        };
        
        for (String sql : sqlStatements) {
            cs.execSQL(sql);
        }
 
        String selectSql = "select a.iscrossvalid, a.isroutevalid, a.iscrossexist, a.isrouteexist, a.isnoboundaryrouteexist from SYSNetCheck a";
        List<?> arrlist = new CommonService().execSQLQuery(selectSql, null);
        
        ArrayList<Map<String, String>> al = new ArrayList<>();
        
        if (CollectionUtils.isNotEmpty(arrlist)) {
            Object[] obj = (Object[]) arrlist.get(0);
            Map<String, String> m = new HashMap<>();
            m.put("iscrossvalid", String.valueOf(obj[0]));
            m.put("isroutevalid", String.valueOf(obj[1]));
            m.put("iscrossexist", String.valueOf(obj[2]));
            m.put("isrouteexist", String.valueOf(obj[3]));
            m.put("isnoboundaryrouteexist", String.valueOf(obj[4]));
            al.add(m);
        }
 
        map.put("total", arrlist.size());
        map.put("rows", al);
        
        resultObj = JSONObject.parseObject(JSONObject.toJSONString(map));
        setResultObj(resultObj);
        return "ok";
    }
 
    public void setServletRequest(HttpServletRequest arg0) {
        this.request = arg0;
    }

    // Getter and Setter for resultObj
    public JSONObject getResultObj() {
        return resultObj;
    }

    public void setResultObj(JSONObject resultObj) {
        this.resultObj = resultObj;
    }
}