 package com.smp.sysSet.action;
 
 import java.io.PrintStream;
 import java.util.Arrays;
 
 public class DivideTimeAction
 {
   public static double[] divideTime(double[] flow, int num)
   {
     double sum = 0.0D;
     int n = flow.length;
     double[][] X = new double[n][n];
     double[][] D = new double[n][n];
     for (int i = 0; i < n; i++) {
       sum = 0.0D;
       for (int j = i; j < n; j++) {
         sum += flow[j];
         X[i][j] = (sum / j - i + 1);
       }
     }
 
     for (int i = 0; i < n; i++) {
       for (int j = i; j < n; j++) {
         sum = 0.0D;
         for (int k = i; k <= j; k++)
           sum += (flow[k] - X[i][j]) * (flow[k] - X[i][j]);
         D[i][j] = sum;
       }
     }
 
     double[][] H = new double[num][n];
     int[][] M = new int[num][n];
     for (int i = 0; i < num; i++) {
       for (int j = 0; j < n; j++) {
         if (i == 0)
           H[i][j] = D[i][j];
         else {
           H[i][j] = 0.0D;
         }
       }
     }
 
     double minVal = 0.0D;
     int min = 0;
     for (int k = 1; k < num; k++) {
       for (int m = k; m < n; m++) {
         minVal = 1.7976931348623157E+308D;
         min = -1;
         for (int i = k - 1; i < m; i++) {
           if (minVal > H[(k - 1)][i] + D[(i + 1)][m]) {
             minVal = H[(k - 1)][i] + D[(i + 1)][m];
             min = i;
           }
         }
         H[k][m] = minVal;
         M[k][m] = min;
       }
     }
 
     n--;
     double[] result = new double[num];
     result[0] = H[(num - 1)][n];
     int k = 1;
     System.out.println("val:" + result[0]);
     while (num > 1) {
       result[(k++)] = M[(num - 1)][n];
       System.out.println("M:" + M[(num - 1)][n] + "," + flow[M[(num - 1)][n]]);
       n = M[(num - 1)][n];
       num--;
     }
 
     return result;
   }
 
   public static void main(String[] args)
   {
     double[] y = { 1306.0D, 1056.0D, 1117.0D, 2058.0D, 1223.0D, 994.0D, 1348.0D, 
       1435.0D, 1578.0D, 1044.0D, 1065.0D, 1649.0D, 1128.0D, 1378.0D, 929.0D, 731.0D, 1184.0D, 993.0D, 
       1748.0D, 1239.0D, 801.0D, 1080.0D, 1232.0D, 968.0D, 1322.0D, 895.0D, 1199.0D, 816.0D, 1003.0D, 
       1624.0D, 1157.0D, 1632.0D, 1895.0D, 1208.0D, 1030.0D, 1051.0D, 1449.0D, 1332.0D, 1656.0D, 
       1332.0D, 1796.0D, 1118.0D, 1584.0D, 1047.0D, 1297.0D, 1327.0D, 947.0D, 1731.0D, 1380.0D, 
       1183.0D, 909.0D, 1516.0D, 1236.0D, 1072.0D };
 
     Arrays.sort(y);
 
     divideTime(y, 5);
   }
 }

