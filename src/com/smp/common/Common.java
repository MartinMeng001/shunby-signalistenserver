package com.smp.common;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.ServletActionContext;

public class Common {

	public static String TomcatApplicationPath = "";
	public static void  writeJson(Object _object) throws IOException{
		//Gson g=new Gson();
		HttpServletResponse response = ServletActionContext.getResponse();
		response .setCharacterEncoding("UTF-8");
		PrintWriter out = response.getWriter();
		//out.print(g.toJson(_object));
		out.flush();
		out.close();
		}
	public static  Set ListConvertSet(List lists)
	{
		Set set = new HashSet();
        for (Iterator it =lists.iterator();it.hasNext();) {
            set.add(it.next());            
       }
        return set;
	}
	public static List SetConvertList(Set set)
	{
		List list = new ArrayList<>();
		for (Iterator it =set.iterator();it.hasNext();) {
            list.add(it.next());          
       }
		return list;
	}
	public static Date StringToDate(String dateStr,String formatStr){
		DateFormat sdf=new SimpleDateFormat(formatStr);
		Date date=null;
		try {
			date = sdf.parse(dateStr);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return date;
	} 
	public static String TimeStampToString(Timestamp time ){
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");	
		return df.format(time);
	}
	

	public static String GetDirLightsName(String direction, String lights) throws Exception{
		
		String ret="";
		if((direction!=null) && (direction.equals("1")))
		{
			ret="北";
		}
		else if((direction!=null) && (direction.equals("2")))
		{
			ret="北偏东";
		}
		else if((direction!=null) && (direction.equals("3")))
		{
			ret="东偏北";
		}
		else if((direction!=null) && (direction.equals("4")))
		{
			ret="东";
		}
		else if((direction!=null) && (direction.equals("5")))
		{
			ret="东偏南";
		}
		else if((direction!=null) && (direction.equals("6")))
		{
			 ret="南偏东";
		}
		else if((direction!=null) && (direction.equals("7")))
		{
			ret="南";
		}
		else if((direction!=null) && (direction.equals("8")))
		{
			ret="南偏西";
		}
		else if((direction!=null) && (direction.equals("9")))
		{
			ret="西偏南";
		}
		else if((direction!=null) && (direction.equals("A")))
		{
			ret="西";
		}
		else if((direction!=null) && (direction.equals("B")))
		{
			ret="西偏北";
		}
		else if((direction!=null) && (direction.equals("C")))
		{
			ret="北偏西";
		} 
		
		
		if((lights!=null) && (lights.equals("1")))
		{
			ret+="直行";
		}
		else if((lights!=null) && (lights.equals("2")))
		{
			ret+="左转";
		}
		else if((lights!=null) && (lights.equals("3")))
		{
			ret+="右转";
		}
		else if((lights!=null) && (lights.equals("4")))
		{
			ret+="行人";
		}
		else if((lights!=null) && (lights.equals("5")))
		{
			ret+="非机动车";
		}
		else if((lights!=null) && (lights.equals("6")))
		{
			ret+="掉头";
		}
		else if((lights!=null) && (lights.equals("7")))
		{
			ret+="扩展1";
		}
		else if((lights!=null) && (lights.equals("8")))
		{
			ret+="扩展2";
		}	 
		return ret; 
	}
	
	
	public static List<Map<String, Object>> ResultSetToListStr(ResultSet rs) throws SQLException {

		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		ResultSetMetaData md = rs.getMetaData();
		int columnCount = md.getColumnCount(); //Map rowData;

		while (rs.next()) { //rowData = new HashMap(columnCount);

			Map<String, Object> rowData = new HashMap<String, Object>();
			for (int i = 1; i <= columnCount; i++) {
				if (md.getColumnType(i) == java.sql.Types.TIMESTAMP)
				{
					String tmp="";
					if (rs.getObject(i)==null){
						
					}else{
						tmp=  TimeStampToString((Timestamp)(rs.getObject(i)));
					}
					rowData.put(((String)md.getColumnName(i)).toLowerCase(), tmp);

				}else{
					rowData.put(((String)md.getColumnName(i)).toLowerCase(), rs.getObject(i)==null? " ":rs.getObject(i));

				}
						}
			list.add(rowData);

		} 
		return list;

	}
	
	public static List ResultSetToList(ResultSet rs) throws SQLException {

		List list = new ArrayList<>();
		ResultSetMetaData md = rs.getMetaData();
		int columnCount = md.getColumnCount(); //Map rowData;

		while (rs.next()) { //rowData = new HashMap(columnCount);

			Map rowData = new HashMap();
			for (int i = 1; i <= columnCount; i++) {
				rowData.put(((String)md.getColumnName(i)).toLowerCase(), rs.getObject(i)==null? " ":rs.getObject(i));
			}
			list.add(rowData);

		} 
		return list;

	}
	
	
	public static String GetCrossShape(String shape) throws SQLException {
		if (shape.equals("1")) {
			return "十字路口";
		}
		if (shape.equals("2")) {
			return "北丁字路口";
		}
		if (shape.equals("3")) {
			return "东丁字路口";
		}
		if (shape.equals("4")) {
			return "南丁字路口";
		}
		if (shape.equals("5")) {
			return "西丁字路口";
		}
		if (shape.equals("6")) {
			return "东西行人过街路口";
		}
		if (shape.equals("7")) {
			return "南北行人过街路口";
		}
		if (shape.equals("8")) {
			return "自定义路口";
		}
		return "";

	}

	public static  String isvalid(String nlight,String elight,String slight,String wlight,List<Object[]> validlist)throws Exception{
		//nlight...wlight 1位 掉头2 位 左转 3 直行4 行人5非机动车6 右转， 1表示有，0表示无
		//light  1：直行；2：左转；3：右转；4：行人；5：非机动车；6：掉头；
		boolean isvalid = true;
		String ErrorMsg = "";
		if(!nlight.equals("")){
		for (int i=0;i<validlist.size();i++){
			Object[] obj= validlist.get(i);
			String direction = String.valueOf(obj[0]);
			String light = String.valueOf(obj[1]);
			String vdirection = String.valueOf(obj[2]);
			String vlight = String.valueOf(obj[3]);
            int findnum = 0;
            String lighttemp = nlight;
            String lightdir="1";
            ErrorMsg = "";
		    if (lighttemp.substring(0, 1).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("6"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("6"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "北掉头";
		    }
		    if (lighttemp.substring(1, 2).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("2"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("2"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "北左转";
		    }
		    if (lighttemp.substring(2, 3).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("1"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("1"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "北直行";
		    }
		    if (lighttemp.substring(3, 4).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("4"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("4"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "北行人";
		    }
		    if (lighttemp.substring(4, 5).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("5"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("5"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "北非机动车";
		    }
		    if (lighttemp.substring(5, 6).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("3"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("3"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "北右转";
		    }

		    lighttemp = elight;
            lightdir="4";
		    if (lighttemp.substring(0, 1).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("6"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("6"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "东掉头";
		    }
		    if (lighttemp.substring(1, 2).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("2"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("2"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "东左转";
		    }
		    if (lighttemp.substring(2, 3).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("1"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("1"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "东直行";
		    }
		    if (lighttemp.substring(3, 4).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("4"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("4"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "东行人";
		    }
		    if (lighttemp.substring(4, 5).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("5"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("5"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "东非机动车";
		    }
		    if (lighttemp.substring(5, 6).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("3"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("3"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "东右转";
		    }
		    
		    lighttemp = slight;
            lightdir="7";
		    if (lighttemp.substring(0, 1).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("6"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("6"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "南掉头";
		    }
		    if (lighttemp.substring(1, 2).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("2"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("2"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "南左转";
		    }
		    if (lighttemp.substring(2, 3).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("1"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("1"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "南直行";
		    }
		    if (lighttemp.substring(3, 4).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("4"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("4"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "南行人";
		    }
		    if (lighttemp.substring(4, 5).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("5"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("5"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "南非机动车";
		    }
		    if (lighttemp.substring(5, 6).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("3"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("3"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "南右转";
		    }
			
		    lighttemp = wlight;
            lightdir="A";
		    if (lighttemp.substring(0, 1).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("6"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("6"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "西掉头";
		    }
		    if (lighttemp.substring(1, 2).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("2"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("2"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "西左转";
		    }
		    if (lighttemp.substring(2, 3).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("1"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("1"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "西直行";
		    }
		    if (lighttemp.substring(3, 4).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("4"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("4"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "西行人";
		    }
		    if (lighttemp.substring(4, 5).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("5"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("5"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "西非机动车";
		    }
		    if (lighttemp.substring(5, 6).equals("1")
		    		&&(
		    				(direction.equals(lightdir)&&light.equals("3"))
		    				||(vdirection.equals(lightdir)&&vlight.equals("3"))
		    		)
		    	) 
		    {
		    	findnum= findnum + 1;
		    	ErrorMsg = ErrorMsg + "西右转";
		    }
		    
		    if (findnum > 1){
		    	isvalid = false;
		    	ErrorMsg="相位冲突：" + ErrorMsg;
		    	break;
		    }else{
		    	ErrorMsg="";
		    }
		}
		}
		return ErrorMsg;
	}
	
	
	public static int TimingStartNO = 1;
	public static int TimingEndNO = 64;
	
	public static int SensingStartNO = 65;
	public static int SensingEndNO = 128;
	
	public static int LineCoordinationStartNO = 129;
	public static int LineCoordinationEndNO = 192;
	
	public static int RegionalCoordinationStartNO = 193;
	public static int RegionalCoordinationEndNO = 256;
	
	public static int AdaptiveControlStartNO =257 ;
	public static int AdaptiveControlEndNO = 320;
	
	public static int LineCoordinationInductionStartNO = 321;
	public static int LineCoordinationInductionEndNO = 384;
	
	
   

}
