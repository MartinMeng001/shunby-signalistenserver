package EM;

import java.util.ArrayList;
import java.util.List;

/**
 * 坐标转换工具类
 * 支持各种坐标系之间的转换
 */
public class CoordinateConverter {
    
    // 常量定义
    private static final double PI = 3.1415926535897932384626;
    private static final double X_PI = 3.14159265358979324 * 3000.0 / 180.0;
    
    /**
     * 坐标点类
     */
    public static class Point {
        private double longitude; // 经度
        private double latitude;  // 纬度
        
        public Point() {}
        
        public Point(double longitude, double latitude) {
            this.longitude = longitude;
            this.latitude = latitude;
        }
        
        public double getLongitude() { return longitude; }
        public void setLongitude(double longitude) { this.longitude = longitude; }
        
        public double getLatitude() { return latitude; }
        public void setLatitude(double latitude) { this.latitude = latitude; }
        
        @Override
        public String toString() {
            return String.format("Point{longitude=%.6f, latitude=%.6f}", longitude, latitude);
        }
    }
    
    /**
     * 高德坐标系（GCJ-02）转百度坐标系（BD-09）
     * @param gcjLon 高德经度
     * @param gcjLat 高德纬度
     * @return 百度坐标点
     */
    public static Point gcj02ToBd09(double gcjLon, double gcjLat) {
        double z = Math.sqrt(gcjLon * gcjLon + gcjLat * gcjLat) + 0.00002 * Math.sin(gcjLat * X_PI);
        double theta = Math.atan2(gcjLat, gcjLon) + 0.000003 * Math.cos(gcjLon * X_PI);
        double bdLon = z * Math.cos(theta) + 0.0065;
        double bdLat = z * Math.sin(theta) + 0.006;
        return new Point(bdLon, bdLat);
    }
    
    /**
     * 高德坐标系（GCJ-02）转百度坐标系（BD-09）
     * @param gcjPoint 高德坐标点
     * @return 百度坐标点
     */
    public static Point gcj02ToBd09(Point gcjPoint) {
        if (gcjPoint == null) {
            return null;
        }
        return gcj02ToBd09(gcjPoint.getLongitude(), gcjPoint.getLatitude());
    }
    
    /**
     * 百度坐标系（BD-09）转高德坐标系（GCJ-02）
     * @param bdLon 百度经度
     * @param bdLat 百度纬度
     * @return 高德坐标点
     */
    public static Point bd09ToGcj02(double bdLon, double bdLat) {
        double x = bdLon - 0.0065;
        double y = bdLat - 0.006;
        double z = Math.sqrt(x * x + y * y) - 0.00002 * Math.sin(y * X_PI);
        double theta = Math.atan2(y, x) - 0.000003 * Math.cos(x * X_PI);
        double gcjLon = z * Math.cos(theta);
        double gcjLat = z * Math.sin(theta);
        return new Point(gcjLon, gcjLat);
    }
    
    /**
     * 百度坐标系（BD-09）转高德坐标系（GCJ-02）
     * @param bdPoint 百度坐标点
     * @return 高德坐标点
     */
    public static Point bd09ToGcj02(Point bdPoint) {
        if (bdPoint == null) {
            return null;
        }
        return bd09ToGcj02(bdPoint.getLongitude(), bdPoint.getLatitude());
    }
    
    /**
     * WGS84坐标系转高德坐标系（GCJ-02）
     * @param wgsLon WGS84经度
     * @param wgsLat WGS84纬度
     * @return 高德坐标点
     */
    public static Point wgs84ToGcj02(double wgsLon, double wgsLat) {
        if (outOfChina(wgsLon, wgsLat)) {
            return new Point(wgsLon, wgsLat);
        }
        
        double dLat = transformLat(wgsLon - 105.0, wgsLat - 35.0);
        double dLon = transformLon(wgsLon - 105.0, wgsLat - 35.0);
        double radLat = wgsLat / 180.0 * PI;
        double magic = Math.sin(radLat);
        magic = 1 - 0.00669342162296594323 * magic * magic;
        double sqrtMagic = Math.sqrt(magic);
        dLat = (dLat * 180.0) / ((6378245.0 * (1 - 0.00669342162296594323)) / (magic * sqrtMagic) * PI);
        dLon = (dLon * 180.0) / (6378245.0 / sqrtMagic * Math.cos(radLat) * PI);
        
        double gcjLat = wgsLat + dLat;
        double gcjLon = wgsLon + dLon;
        return new Point(gcjLon, gcjLat);
    }
    
    /**
     * WGS84坐标系直接转百度坐标系（BD-09）
     * @param wgsLon WGS84经度
     * @param wgsLat WGS84纬度
     * @return 百度坐标点
     */
    public static Point wgs84ToBd09(double wgsLon, double wgsLat) {
        Point gcjPoint = wgs84ToGcj02(wgsLon, wgsLat);
        return gcj02ToBd09(gcjPoint);
    }
    
    /**
     * 判断坐标是否在中国境外
     * @param lon 经度
     * @param lat 纬度
     * @return true表示在中国境外
     */
    private static boolean outOfChina(double lon, double lat) {
        return (lon < 72.004 || lon > 137.8347) || (lat < 0.8293 || lat > 55.8271);
    }
    
    /**
     * 纬度转换
     */
    private static double transformLat(double x, double y) {
        double ret = -100.0 + 2.0 * x + 3.0 * y + 0.2 * y * y + 0.1 * x * y + 0.2 * Math.sqrt(Math.abs(x));
        ret += (20.0 * Math.sin(6.0 * x * PI) + 20.0 * Math.sin(2.0 * x * PI)) * 2.0 / 3.0;
        ret += (20.0 * Math.sin(y * PI) + 40.0 * Math.sin(y / 3.0 * PI)) * 2.0 / 3.0;
        ret += (160.0 * Math.sin(y / 12.0 * PI) + 320 * Math.sin(y * PI / 30.0)) * 2.0 / 3.0;
        return ret;
    }
    
    /**
     * 经度转换
     */
    private static double transformLon(double x, double y) {
        double ret = 300.0 + x + 2.0 * y + 0.1 * x * x + 0.1 * x * y + 0.1 * Math.sqrt(Math.abs(x));
        ret += (20.0 * Math.sin(6.0 * x * PI) + 20.0 * Math.sin(2.0 * x * PI)) * 2.0 / 3.0;
        ret += (20.0 * Math.sin(x * PI) + 40.0 * Math.sin(x / 3.0 * PI)) * 2.0 / 3.0;
        ret += (150.0 * Math.sin(x / 12.0 * PI) + 300.0 * Math.sin(x / 30.0 * PI)) * 2.0 / 3.0;
        return ret;
    }
    
    /**
     * 批量转换高德坐标到百度坐标
     * @param gcjPoints 高德坐标点列表
     * @return 百度坐标点列表
     */
    public static List<Point> batchGcj02ToBd09(List<Point> gcjPoints) {
        if (gcjPoints == null || gcjPoints.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Point> bdPoints = new ArrayList<>();
        for (Point gcjPoint : gcjPoints) {
            bdPoints.add(gcj02ToBd09(gcjPoint));
        }
        return bdPoints;
    }
    
    /**
     * 验证坐标是否有效
     * @param longitude 经度
     * @param latitude 纬度
     * @return true表示坐标有效
     */
    public static boolean isValidCoordinate(double longitude, double latitude) {
        return longitude >= -180 && longitude <= 180 && latitude >= -90 && latitude <= 90;
    }
    
    /**
     * 计算两点之间的距离（米）
     * @param point1 点1
     * @param point2 点2
     * @return 距离（米）
     */
    public static double calculateDistance(Point point1, Point point2) {
        if (point1 == null || point2 == null) {
            return 0;
        }
        
        double lat1 = Math.toRadians(point1.getLatitude());
        double lat2 = Math.toRadians(point2.getLatitude());
        double deltaLat = Math.toRadians(point2.getLatitude() - point1.getLatitude());
        double deltaLon = Math.toRadians(point2.getLongitude() - point1.getLongitude());
        
        double a = Math.sin(deltaLat/2) * Math.sin(deltaLat/2) +
                Math.cos(lat1) * Math.cos(lat2) *
                Math.sin(deltaLon/2) * Math.sin(deltaLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        
        return 6371000 * c; // 地球半径约为6371公里
    }
}
