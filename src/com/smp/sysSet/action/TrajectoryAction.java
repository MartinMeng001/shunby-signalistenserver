package com.smp.sysSet.action;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.opensymphony.xwork2.ModelDriven;
import com.smp.sysSet.domain.TrajectoryMain;
import com.smp.sysSet.domain.TrajectoryPoint;
import com.smp.sysSet.serviceImpl.TrajectoryMainService;
import com.smp.sysSet.serviceImpl.TrajectoryPointService;

public class TrajectoryAction implements ModelDriven<TrajectoryMain> {
    private static final long serialVersionUID = 1L;
    private TrajectoryMainService trajectoryMainService = new TrajectoryMainService();
    private TrajectoryPointService trajectoryPointService = new TrajectoryPointService();
    private TrajectoryMain trajectoryMain = new TrajectoryMain();

    public TrajectoryAction() {
        super();
    }

    // 测试用的轨迹点数据结构
    public static class TrajectoryPointData {
        public BigDecimal latitude;
        public BigDecimal longitude;
        public int sortNum;
    }

    /**
     * 测试添加轨迹数据
     * @param startCrossId 起始路口ID
     * @param endCrossId 终点路口ID
     * @param points 轨迹点数组
     * @return 操作结果
     * @throws Exception
     */
    public String testAddTrajectory(String startCrossId, String endCrossId, 
            List<TrajectoryPointData> points) throws Exception {
        try {
            // 1. 创建轨迹主记录
            TrajectoryMain main = new TrajectoryMain();
            main.setStartCrossId(startCrossId);
            main.setEndCrossId(endCrossId);
            main.setUpdateTime(new Date());
            main.setVersion(1);
            main.setStatus(1);  // 1表示有效

            // 2. 保存轨迹主记录
            String saveResult = trajectoryMainService.save(main);
            if (!saveResult.equals("success")) {
                throw new Exception("Save trajectory main record failed");
            }

            // 3. 保存轨迹点
            for (int i = 0; i < points.size(); i++) {
                TrajectoryPoint point = new TrajectoryPoint();
                point.setTrajectoryId(main.getTrajectoryId());
                point.setSequenceNum(points.get(i).sortNum);
                point.setLatitude(points.get(i).latitude);
                point.setLongitude(points.get(i).longitude);
                point.setVersion(1);

                String pointSaveResult = trajectoryPointService.save(point);
                if (!pointSaveResult.equals("success")) {
                    throw new Exception("Save trajectory point failed at index: " + i);
                }
            }

            Map<String, Object> map = new HashMap<>();
            map.put("result", "ok");
            map.put("trajectoryId", main.getTrajectoryId());
            return JSON.toJSONString(map);

        } catch (Exception e) {
            System.out.println("testAddTrajectory exception: " + e.toString());
            Map<String, Object> map = new HashMap<>();
            map.put("result", "error");
            map.put("message", e.getMessage());
            return JSON.toJSONString(map);
        }
    }

    /**
     * 更新轨迹数据
     * @param trajectoryId 轨迹ID
     * @param points 新的轨迹点数组
     * @return 操作结果
     * @throws Exception
     */
    public String updateTrajectory(Long trajectoryId, 
            List<TrajectoryPointData> points) throws Exception {
        try {
            // 1. 获取并更新轨迹主记录
            TrajectoryMain main = trajectoryMainService.findById(trajectoryId);
            if (main == null) {	// 找不到可以继续更新，而不需要抛出异常
                //throw new Exception("Trajectory not found: " + trajectoryId);
            	return null;
            }

            main.setVersion(main.getVersion() + 1);
            main.setUpdateTime(new Date());
            String updateResult = trajectoryMainService.update(main);
            if (!updateResult.equals("success")) {
                throw new Exception("Update trajectory main record failed");
            }

            // 2. 删除原有轨迹点
            trajectoryPointService.deleteByTrajectoryId(trajectoryId);

            // 3. 保存新的轨迹点
            for (int i = 0; i < points.size(); i++) {
                TrajectoryPoint point = new TrajectoryPoint();
                point.setTrajectoryId(trajectoryId);
                //point.setSequenceNum(i + 1);
                point.setSequenceNum(points.get(i).sortNum);
                point.setLatitude(points.get(i).latitude);
                point.setLongitude(points.get(i).longitude);
                point.setVersion(main.getVersion());

                String pointSaveResult = trajectoryPointService.save(point);
                if (!pointSaveResult.equals("success")) {
                    throw new Exception("Save new trajectory point failed at index: " + i);
                }
            }

            Map<String, Object> map = new HashMap<>();
            map.put("result", "ok");
            return JSON.toJSONString(map);

        } catch (Exception e) {
            System.out.println("updateTrajectory exception: " + e.toString());
            Map<String, Object> map = new HashMap<>();
            map.put("result", "error");
            map.put("message", e.getMessage());
            return JSON.toJSONString(map);
        }
    }
    
    /**
     * 根据起止路口ID更新或新增轨迹
     * @param startCrossId 起始路口ID
     * @param endCrossId 终点路口ID
     * @param points 轨迹点数组
     * @return 操作结果
     * @throws Exception
     */
    public String addOrUpdateTrajectory(String startCrossId, String endCrossId, 
            List<TrajectoryPointData> points) throws Exception {
        try {
            // 1. 先查找是否存在该起止路口的轨迹
            List<TrajectoryMain> existingTrajectories = trajectoryMainService.findByStartEndCross(
                startCrossId, endCrossId);

            // 2. 根据查询结果决定是更新还是新增
            if (existingTrajectories != null && !existingTrajectories.isEmpty()) {
                // 存在记录，取第一条进行更新
                TrajectoryMain existingTrajectory = existingTrajectories.get(0);
                String ret = updateTrajectory(existingTrajectory.getTrajectoryId(), points);
                if(ret == null) {
                	// 不存在记录，新增
                    return testAddTrajectory(startCrossId, endCrossId, points);
                }
                return ret;
            } else {
                // 不存在记录，新增
                return testAddTrajectory(startCrossId, endCrossId, points);
            }

        } catch (Exception e) {
            System.out.println("addOrUpdateTrajectory exception: " + e.toString());
            Map<String, Object> map = new HashMap<>();
            map.put("result", "error");
            map.put("message", e.getMessage());
            return JSON.toJSONString(map);
        }
    }

    // 使用示例方法
    public void example() throws Exception {
        List<TrajectoryPointData> points = new ArrayList<>();
        TrajectoryPointData point = new TrajectoryPointData();
        //point.latitude = 39.915119;
        //point.longitude = 116.403963;
        points.add(point);

        // 调用新方法，会自动判断是新增还是更新
        String result = addOrUpdateTrajectory("cross001", "cross002", points);
    }
    
 // 用于解析传入的数据结构
    public static class VertexData {
        public Long id;
        public BigDecimal latitude;
        public BigDecimal longitude;
        public String crossId1;
        public String crossId2;
        public int sortNum;
    }
    /**
     * 处理传入的路口轨迹点数据
     * @param jsonData JSON格式的数据字符串
     * @return 操作结果
     * @throws Exception
     */
    public String processVertexData(String jsonData) throws Exception {
        try {
        	System.out.println(jsonData);
            // 1. 解析JSON数据
            JSONObject jsonObj = JSON.parseObject(jsonData);
            JSONArray vertexArray = jsonObj.getJSONArray("VertexArray");
            List<VertexData> vertices = JSON.parseArray(vertexArray.toJSONString(), VertexData.class);
            
            // 2. 按crossId1和crossId2分组
            Map<String, List<VertexData>> groupedPoints = new HashMap<>();
            for (VertexData vertex : vertices) {
                String key = vertex.crossId1 + "_" + vertex.crossId2;
                if (!groupedPoints.containsKey(key)) {
                    groupedPoints.put(key, new ArrayList<>());
                }
                groupedPoints.get(key).add(vertex);
            }
            
            // 3. 对每组点调用存储方法
            for (Map.Entry<String, List<VertexData>> entry : groupedPoints.entrySet()) {
                List<VertexData> vertexList = entry.getValue();
                if (!vertexList.isEmpty()) {
                    // 将VertexData转换为TrajectoryPointData
                    List<TrajectoryPointData> points = new ArrayList<>();
                    for (VertexData vertex : vertexList) {
                        TrajectoryPointData point = new TrajectoryPointData();
                        point.latitude = vertex.latitude;
                        point.longitude = vertex.longitude;
                        point.sortNum = vertex.sortNum;
                        points.add(point);
                    }
                    
                    // 调用存储方法
                    VertexData firstVertex = vertexList.get(0);
                    addOrUpdateTrajectory(
                        firstVertex.crossId1, 
                        firstVertex.crossId2, 
                        points
                    );
                }
            }
            
            Map<String, Object> map = new HashMap<>();
            map.put("result", "ok");
            String ret = JSON.toJSONString(map);
            System.out.println(ret);
            return ret;
            
        } catch (Exception e) {
            System.out.println("processVertexData exception: " + e.toString());
            Map<String, Object> map = new HashMap<>();
            map.put("result", "error");
            map.put("message", e.getMessage());
            return JSON.toJSONString(map);
        }
    }
    /**
     * 根据路口对更新轨迹点
     * @param jsonData JSON格式的数据字符串
     * @return 操作结果
     * @throws Exception
     */
    public String updateTrajectoryByCrossIds(String jsonData) throws Exception {
        try {
        	System.out.println("updateTrajectoryByCrossIds - "+jsonData);
            // 1. 解析JSON数据
            JSONObject jsonObj = JSON.parseObject(jsonData);

            JSONArray crossIds = jsonObj.getJSONArray("CrossIds");
            if (crossIds == null || crossIds.size() != 2) {
                throw new Exception("Invalid CrossIds array");
            }

            String crossIdA = crossIds.getString(0);
            String crossIdB = crossIds.getString(1);
            JSONArray vertexArray = jsonObj.getJSONArray("VertexArray");

            // 2. 根据CrossIds查找现有轨迹
            List<TrajectoryMain> trajectories = trajectoryMainService
                        .findByStartEndCross(crossIdA, crossIdB);
            
            if (trajectories == null || trajectories.isEmpty()) {
                if (vertexArray == null || vertexArray.isEmpty()) {
                    // 没有现有轨迹且不需要添加新点，直接返回成功
                    Map<String, Object> resultMap = new HashMap<>();
                    resultMap.put("result", "ok");
                    return JSON.toJSONString(resultMap);
                }
                // 没有现有轨迹但需要添加新点，创建新轨迹
                List<TrajectoryPointData> points = new ArrayList<>();
                for (int i = 0; i < vertexArray.size(); i++) {
                    JSONObject vertex = vertexArray.getJSONObject(i);
                    TrajectoryPointData point = new TrajectoryPointData();
                    point.latitude = vertex.getBigDecimal("latitude");
                    point.longitude = vertex.getBigDecimal("longitude");
                    point.sortNum = vertex.getIntValue("sortNum");
                    points.add(point);
                    System.out.println("x="+point.longitude+" y="+point.latitude);
                }
                return testAddTrajectory(crossIdA, crossIdB, points);
            }

            // 3. 有现有轨迹
            TrajectoryMain trajectory = trajectories.get(0);
            if (vertexArray == null || vertexArray.isEmpty()) {
                // 删除现有轨迹点
            	String saveResult = trajectoryPointService.deleteByTrajectoryId(trajectory.getTrajectoryId());
            	String saveResult2 = trajectoryMainService.delete(trajectory.getTrajectoryId());
                if (!saveResult.equals("success") || !saveResult2.equals("success") ) {
                    throw new Exception("Save trajectory main record failed");
                }
                Map<String, Object> resultMap = new HashMap<>();
                resultMap.put("result", "ok");
                return JSON.toJSONString(resultMap);
            } else {
                // 更新轨迹点
                List<TrajectoryPointData> points = new ArrayList<>();
                for (int i = 0; i < vertexArray.size(); i++) {
                    JSONObject vertex = vertexArray.getJSONObject(i);
                    TrajectoryPointData point = new TrajectoryPointData();
                    point.latitude = vertex.getBigDecimal("latitude");
                    point.longitude = vertex.getBigDecimal("longitude");
                    point.sortNum = vertex.getIntValue("sortNum");
                    points.add(point);
                }
                return updateTrajectory(trajectory.getTrajectoryId(), points);
            }

        } catch (Exception e) {
            System.out.println("updateTrajectoryByCrossIds exception: " + e.toString());
            Map<String, Object> map = new HashMap<>();
            map.put("result", "error");
            map.put("message", e.getMessage());
            return JSON.toJSONString(map);
        }
    }
    
 // 查询结果的数据结构
    public static class QueryResultData {
        public Long id;
        public double latitude;
        public double longitude;
        public String crossId1;
        public String crossId2;
        public int sortNum;

        public QueryResultData(TrajectoryPoint point, String crossId1, String crossId2, int sortNum) {
            this.id = point.getPointId();
            this.latitude = point.getLatitude().doubleValue();
            this.longitude = point.getLongitude().doubleValue();
            this.crossId1 = crossId1;
            this.crossId2 = crossId2;
            this.sortNum = sortNum;
        }
    }
    
    /**
     * 根据路口ID数组查询轨迹
     * @param jsonData JSON格式的数据字符串
     * @return 操作结果
     * @throws Exception
     */
    public String queryTrajectoryByCrossIds(String jsonData) throws Exception {
        try {
        	System.out.println(jsonData);
            // 1. 解析JSON数据
            JSONObject jsonObj = JSON.parseObject(jsonData);
            JSONArray crossidArray = jsonObj.getJSONArray("crossidArray");
            
            List<QueryResultData> allResults = new ArrayList<>();
            
            // 2. 遍历相邻的路口对
            for (int i = 0; i < crossidArray.size() - 1; i++) {
                String crossId1 = crossidArray.getString(i);
                String crossId2 = crossidArray.getString(i + 1);
                
                // 查询轨迹（包括正向和反向）
                List<TrajectoryMain> trajectories = trajectoryMainService
                    .findByStartEndCrossBidirectional(crossId1, crossId2);
                
                if (trajectories != null && !trajectories.isEmpty()) {
                    TrajectoryMain trajectory = trajectories.get(0);
                    List<TrajectoryPoint> points = trajectoryPointService
                        .findByTrajectoryId(trajectory.getTrajectoryId());
                    
                    if (points != null) {
                        String actualCrossId1 = trajectory.getStartCrossId();
                        String actualCrossId2 = trajectory.getEndCrossId();
                        
                        // 添加轨迹点到结果集
                        for (int j = 0; j < points.size(); j++) {
                            QueryResultData resultData = new QueryResultData(
                                points.get(j),
                                actualCrossId1,
                                actualCrossId2,
                                j + 1
                            );
                            allResults.add(resultData);
                        }
                    }
                }
            }
            
            // 3. 构造返回结果
            Map<String, Object> resultMap = new HashMap<>();
            resultMap.put("VertexArray", allResults);
            resultMap.put("result", "ok");
            String ret = JSON.toJSONString(resultMap);
            System.out.println(ret);
            return ret;
            
        } catch (Exception e) {
            System.out.println("queryTrajectoryByCrossIds exception: " + e.toString());
            Map<String, Object> map = new HashMap<>();
            map.put("result", "error");
            map.put("message", e.getMessage());
            System.out.println(map);
            return JSON.toJSONString(map);
        }
    }

    @Override
    public TrajectoryMain getModel() {
        return this.trajectoryMain;
    }
}
