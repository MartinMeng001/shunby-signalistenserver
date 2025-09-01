package com.smp2.annuniatorService.toolsZX;

/**
 * WebSocket 相关工具类
 */
public class WebSocketUtils {
    
    /**
     * 将字节数组转换为十六进制字符串
     * @param bytes 要转换的字节数组
     * @return 转换后的十六进制字符串
     */
    public static String bytsToStr(byte[] bytes) {
        if (bytes == null) {
            return "";
        }
        
        StringBuilder ret = new StringBuilder();
        for (byte b : bytes) {
            ret.append(String.format("%02X", b));
        }
        return ret.toString();
    }

    /**
     * 将十六进制字符串转换为字节数组
     * @param hexStr 十六进制字符串
     * @return 转换后的字节数组
     */
    public static byte[] strToByts(String hexStr) {
        if (hexStr == null || hexStr.isEmpty()) {
            return new byte[0];
        }
        
        hexStr = hexStr.toUpperCase();
        int length = hexStr.length() / 2;
        byte[] bytes = new byte[length];
        char[] hexChars = hexStr.toCharArray();
        
        for (int i = 0; i < length; i++) {
            int pos = i * 2;
            bytes[i] = (byte) (charToByte(hexChars[pos]) << 4 | charToByte(hexChars[pos + 1]));
        }
        return bytes;
    }
    
    private static byte charToByte(char c) {
        return (byte) "0123456789ABCDEF".indexOf(c);
    }
    
    /**
     * 检查字符串是否为有效的十六进制字符串
     * @param hexStr 要检查的字符串
     * @return 是否为有效的十六进制字符串
     */
    public static boolean isValidHexString(String hexStr) {
        if (hexStr == null || hexStr.isEmpty()) {
            return false;
        }
        
        return hexStr.matches("^[0-9A-Fa-f]+$");
    }
}