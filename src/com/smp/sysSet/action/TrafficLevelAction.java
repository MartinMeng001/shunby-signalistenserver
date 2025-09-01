package com.smp.sysSet.action;

import com.smp.base.BaseAction;
import com.smp.sysSet.domain.LevelClass;
import com.smp.sysSet.domain.RoadRunLevel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.jdom2.Comment;
import org.jdom2.Document;
import org.jdom2.Element;
import org.jdom2.JDOMException;
import org.jdom2.input.SAXBuilder;
import org.jdom2.output.XMLOutputter;

// FastJSON imports
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class TrafficLevelAction extends BaseAction implements ServletRequestAware {
	private static final long serialVersionUID = -2935007868903382201L;
	private HttpServletRequest request;
	private RoadRunLevel roadRunLevel = new RoadRunLevel();
	private String FilePath = "";

	public RoadRunLevel getRoadRunLevel() {
		return this.roadRunLevel;
	}

	public void setRoadRunLevel(RoadRunLevel roadRunLevel) {
		this.roadRunLevel = roadRunLevel;
	}
	
	@SuppressWarnings("unchecked")
	public String Read() throws Exception {
		List arrlist = getRoadRunLevelXml(this.FilePath);
		Map<String, Object> map = new HashMap<String, Object>();
		int count = 0;
		ArrayList<Map<String, Object>> al = new ArrayList<Map<String, Object>>();
		for (int i = 0; i < arrlist.size(); i++) {
			int size = ((RoadRunLevel) arrlist.get(i)).getLevelClasses().size();
			for (int j = 0; j < size; j++) {
				Map<String, Object> m = new HashMap<String, Object>();
				m.put("roadid", Integer.valueOf(((RoadRunLevel) arrlist.get(i)).getRoadID()));
				m.put("roadname", ((RoadRunLevel) arrlist.get(i)).getRoadName());
				m.put("runlevel", Integer.valueOf(((LevelClass) ((RoadRunLevel) arrlist.get(i)).getLevelClasses().get(j)).getRunLevel()));
				m.put("max", Integer.valueOf(((LevelClass) ((RoadRunLevel) arrlist.get(i)).getLevelClasses().get(j)).getMaximum()));
				m.put("min", Integer.valueOf(((LevelClass) ((RoadRunLevel) arrlist.get(i)).getLevelClasses().get(j)).getMinimum()));
				al.add(m);
			}
			count += size;
		}
		map.put("total", Integer.valueOf(count));
		map.put("rows", al);

		// Convert to FastJSON
		this.resultObj = JSON.parseObject(JSON.toJSONString(map));
		System.out.println(this.resultObj.toString());
		setResultObj(this.resultObj);

		return "success";
	}
	
	@SuppressWarnings("unchecked")
	public String Write() throws Exception {
		// Convert to FastJSON
		this.resultObj = JSON.parseObject(getJsonObjects());
		Map<String, Object> map = new HashMap<String, Object>();
		
		for (String key : this.resultObj.keySet()) {
			map.put(key, this.resultObj.get(key));
		}

		// Convert to FastJSON JSONArray
		JSONArray array = JSON.parseArray(map.get("trafficlevel").toString());
		List<RoadRunLevel> list = new ArrayList<RoadRunLevel>();

		for (int i = 0; i < 3; i++) {
			List<LevelClass> lclist = new ArrayList<LevelClass>();
			JSONObject jsonObject = array.getJSONObject(i * 5);
			System.out.println(jsonObject.toString());
			RoadRunLevel rrl = new RoadRunLevel();

			rrl.setRoadID(jsonObject.getIntValue("roadid"));
			rrl.setRoadName(jsonObject.getString("roadname"));

			for (int j = 0; j < 5; j++) {
				JSONObject jsonObjectlist = array.getJSONObject(j + i * 5);
				LevelClass lc = new LevelClass();
				lc.setRunLevel(jsonObjectlist.getIntValue("runlevel"));
				lc.setMaximum(jsonObjectlist.getIntValue("max"));
				lc.setMinimum(jsonObjectlist.getIntValue("min"));
				lclist.add(lc);
			}
			rrl.setLevelClasses(lclist);
			list.add(rrl);
		}
		WriterNewXml(list, this.FilePath);
		return "success";
	}

	public List<RoadRunLevel> getRoadRunLevelXml(String FilePath)
			throws JDOMException, IOException {
		List<RoadRunLevel> roadList = new ArrayList<RoadRunLevel>();

		SAXBuilder sb = new SAXBuilder();
		Document doc = sb.build(FilePath);
		Element root = doc.getRootElement();
		List<Element> list = root.getChildren();
		for (int i = 0; i < list.size(); i++) {
			Element element = list.get(i);

			RoadRunLevel road = new RoadRunLevel();
			road.setRoadID(Integer.parseInt(element.getAttributeValue("id")));
			road.setRoadName(element.getAttributeValue("name"));

			List<Element> childs = element.getChildren();

			for (int j = 0; j < childs.size(); j++) {
				Element eChild = childs.get(j);

				LevelClass lc = new LevelClass();
				lc.setRunLevel(Integer.parseInt(eChild.getAttributeValue("id")));
				if (!eChild.getChildText("Maximum").equals("")) {
					lc.setMaximum(Integer.parseInt(eChild.getChildText("Maximum")));
				}
				if (!eChild.getChildText("Minimum").equals("")) {
					lc.setMinimum(Integer.parseInt(eChild.getChildText("Minimum")));
				}
				road.LevelClasses.add(lc);
			}
			roadList.add(road);
		}
		return roadList;
	}

	public void setRoadRunLevelXml(List<RoadRunLevel> roadList, String FilePath)
			throws JDOMException, IOException {
		WriterNewXml(roadList, FilePath);
	}

	private void WriterNewXml(List<RoadRunLevel> roadList, String FilePath) {
		Element root = new Element("Root");
		root.setAttribute("name", "运行等级");
		root.setAttribute("id", "RunLevel");

		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		Comment ttComment = new Comment("修改时间：" + df.format(new Date()));
		Document doc = new Document(root);
		root.addContent(ttComment);

		for (int i = 0; i < roadList.size(); i++) {
			RoadRunLevel roadLevel = roadList.get(i);

			Element subRoad = new Element("RunLevel");
			subRoad.setAttribute("id", Integer.toString(roadLevel.getRoadID()));
			subRoad.setAttribute("name", roadLevel.getRoadName());

			for (int j = 0; j < roadLevel.getLevelClasses().size(); j++) {
				LevelClass lc = roadLevel.getLevelClasses().get(j);
				Element subClass = new Element("LevelClassification");
				subClass.setAttribute("id", String.valueOf(lc.getRunLevel()));

				Element Minimum = new Element("Minimum");
				Element Maximum = new Element("Maximum");

				Minimum.setText(Integer.toString(lc.getMinimum()));
				Maximum.setText(Integer.toString(lc.getMaximum()));

				subClass.addContent(Minimum);
				subClass.addContent(Maximum);
				System.out.println(Maximum);
				subRoad.addContent(subClass);
			}
			root.addContent(subRoad);
		}

		XMLOutputter out = new XMLOutputter();
		out.setFormat(out.getFormat().setEncoding("GBK"));
		try {
			out.output(doc, new FileOutputStream(new File(FilePath)));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setServletRequest(HttpServletRequest arg0) {
		this.request = arg0;
		//this.FilePath = this.request.getRealPath("Resources//Trafficlevel//RoadTrafficRunLevelClassification.XML");
	}
}