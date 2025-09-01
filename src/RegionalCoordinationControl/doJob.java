package RegionalCoordinationControl;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
//
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

import com.smp.sysSet.domain.Signalscheme;
import com.smp.sysSet.domain.Signalstagetable;

import communicate.ownCommand.ownCommunicateCore;
import communicate.ownCommand.ownControlSchemeConfigurationEntry;
import communicate.ownCommand.ownControlSchemeConfigurationSetAnswer;
import communicate.ownCommand.ownCurrentControlSchemeEntry;
import communicate.ownCommand.ownCurrentControlSchemeEntry.ownControlMode;
import communicate.smpCommunicate.ownSignal;
import RegionalCoordinationControl.region.readXML;

import serverInfo.ServerInfo;

public class doJob {

	private Integer port = 1111;
	public static ownCommunicateCore core = ownCommunicateCore.getCore(
			ServerInfo.getServerIP(), ServerInfo.getServerPort());
	private ownSignal signal;

	private int[] CoorArea;
 

	public doJob() throws NumberFormatException, Exception {

		//Declare Path of XML
		File directory = new File(".");
		String path = directory.getCanonicalPath().toString() + "\\XML.xml"; // 获取当前项目路径

		System.out.println(path);
		
		// 清空缓存
		JobMethod.ownControlSchemeConfigurationEntryList.clear();
		JobMethod.Objects.clear();

		// 准备写入XML
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = null;
		try {
			builder = dbf.newDocumentBuilder();
		} catch (Exception e) {
		}
		Document doc = builder.newDocument();

		// 将根元素添加到文档上
		Element root = doc.createElement("root");
		root.setAttribute("value", "9");
		doc.appendChild(root);

		// 第一步获取所有信号机
		List<Object[]> objects = new JobMethod().GetAllSignals();
		
		CoorArea=new int[objects.size()];
		
		for (int i = 0; i < objects.size(); i++) {
			System.out.println("sid:" + objects.get(i)[0] + "-ip:"
					+ objects.get(i)[1]);

			// 第二步 遍历信号机 获取 每个信号机 信息
			Object[] o = objects.get(i);

			String sigid = String.valueOf(o[0]);
			String ip = String.valueOf(o[1]);
			
			CoorArea[i]=Integer.parseInt(sigid);
			
			// 更新数据库中的信息
			// 连接信号机
			ConnectSignal(ip, port);

			// 读取信号机当前方案
			ownCurrentControlSchemeEntry rtn = signal.getCurrentControlScheme();
			if (rtn.getSucceed()) {


				if ((rtn.CurrentControlMode.getPriority() == 1)
						&& (rtn.CurrentControlMode == ownControlMode.RegionalCoordination)) {

					
					// 读取信号机信息 并更新至数据库
					Signalscheme signalscheme = new JobMethod()
							.ReadRegionSchemeByNo(Integer.parseInt(sigid),
									rtn.CurrentSchemeNo, ip, signal);

					// 记录 连接成功的 信号机
					JobMethod.Objects.add(o);
					
					// 关闭 信号机连接
					core.Close();

					// 从 数据库 中 读取 更新后的最新 信息
					List<HashMap> laneNumbers = new JobMethod().GetLaneNumber(sigid);
				
					// 写入Intersection
					Element Intersection = doc.createElement("Intersection");
					Intersection.setAttribute("value", sigid);
					root.appendChild(Intersection);

					// 写入NeighbourNode					  
					List<Object[]> NeighbourNodes = new JobMethod().GetNeighbours(Integer.parseInt(sigid));

					String tmpdirection="1";
					for(int tmpdir=0;tmpdir < 4;tmpdir++)
					{
						if(String.valueOf(tmpdir).endsWith("0"))
						{
							tmpdirection="1";
						}
						else if(String.valueOf(tmpdir).endsWith("1"))
						{
							tmpdirection="4";
						}
						else if(String.valueOf(tmpdir).endsWith("2"))
						{
							tmpdirection="7";
						} 
						else if(String.valueOf(tmpdir).endsWith("3"))
						{
							tmpdirection="A";
						} 

						Element eNeighbourNode = doc.createElement("NeighbourNode");
						eNeighbourNode.setAttribute("value",TransferDirection(tmpdirection));
						Intersection.appendChild(eNeighbourNode);

						Text tNeighbourNode = doc.createTextNode("0");
						for (int j = 0; j < NeighbourNodes.size(); j++) {
	
							Object[] NeighbourNode = NeighbourNodes.get(j);
								
							String direction = String.valueOf(NeighbourNode[1]);
							
							if(tmpdirection.endsWith(direction))
							{
								String outcrossid = String.valueOf(NeighbourNode[2]);								
								tNeighbourNode = doc.createTextNode(outcrossid);
							} 
						} 

						eNeighbourNode.appendChild(tNeighbourNode);
					}
					// 写入 Cycle
					Element CycleMax = doc.createElement("Cycle");
					CycleMax.setAttribute("value", "Max");
					Intersection.appendChild(CycleMax);
					Text tCycleMax = doc.createTextNode("180");
					CycleMax.appendChild(tCycleMax);

					Element CycleMin = doc.createElement("Cycle");
					CycleMin.setAttribute("value", "Min");
					Intersection.appendChild(CycleMin);
					Text tCycleMin = doc.createTextNode("40");
					CycleMin.appendChild(tCycleMin);

					// 写入 Type
					Element Type = doc.createElement("Type");
					Type.setAttribute("value", "Cross");
					Intersection.appendChild(Type);

					// 写入Phase
					Set signalstagetables = signalscheme.getSignalstagetables();
					int PhaseCount = 1;

					Element Phase_sum = doc.createElement("Phase_sum");
					Phase_sum.setAttribute("value", "Variable");
					Intersection.appendChild(Phase_sum);
					
					if (signalstagetables.size() > 0) {
						for (Object p : signalstagetables) {
							Signalstagetable _Signalstagetable = (Signalstagetable) p;

							Element Phase = doc.createElement("Phase");
							Phase.setAttribute("value", String.valueOf(PhaseCount));
							Intersection.appendChild(Phase);

							Element Green_time = doc.createElement("Time");
							Green_time.setAttribute("value", String.valueOf("Green_time"));
							Phase.appendChild(Green_time);
							Text tGreen_time = doc.createTextNode(String.valueOf(_Signalstagetable.getGreentime()));
							Green_time.appendChild(tGreen_time);

							Element Yellow_time = doc.createElement("Time");
							Yellow_time.setAttribute("value", String.valueOf("Yellow_time"));
							Phase.appendChild(Yellow_time);
							Text tYellow_time = doc.createTextNode(String.valueOf(_Signalstagetable.getYellowtime()));
							Yellow_time.appendChild(tYellow_time);

							Element Red_time = doc.createElement("Time");
							Red_time.setAttribute("value", String.valueOf("Red_time"));
							Phase.appendChild(Red_time);
							Text tRed_time = doc.createTextNode(String.valueOf(_Signalstagetable.getAllredtime()));
							Red_time.appendChild(tRed_time);

							int seq = 1;

							Element Channel_sum = doc.createElement("Channel_sum");
							Channel_sum.setAttribute("value", "Variable");
							Phase.appendChild(Channel_sum);
							
							for (int tmp = 0; tmp < 4; tmp++) {
								String Nlight = "";
								String Ndir = "";
								switch (tmp) {
								case 0:
									Nlight = _Signalstagetable.getNlight();
									Ndir = "1";
									break;
								case 1:
									Nlight = _Signalstagetable.getElight();
									Ndir = "4";
									break;
								case 2:
									Nlight = _Signalstagetable.getSlight();
									Ndir = "7";
									break;
								case 3:
									Nlight = _Signalstagetable.getWlight();
									Ndir = "A";
									break;
								}
								for (int k = 0; k < 8; k++) {
									String s = String.valueOf(Nlight.charAt(k));
									if (s.endsWith("1")) {
										Element Channel = doc.createElement("Channel");
										Channel.setAttribute("value", String.valueOf(seq));
										Phase.appendChild(Channel);

										String ScreenLight = String.valueOf(k + 1);// 屏幕显示的车道
										String Screendir = Ndir;// 屏幕显示的方向

										for (int q = 0; q < laneNumbers.size(); q++) {
											
											Map map=new HashMap();
											map=laneNumbers.get(q); 
											String dbLight="";
											//String 
										 	String dbsigid= map.get("sigid").toString();
										 	String dbIndirection =map.get("indirection").toString();
										 	String dblight =map.get("lights").toString(); 
										 	
										 	String dbinlanenum =map.get("inlanenum").toString(); 
										 	String dboutlanenum =map.get("outlanenum").toString(); 
										 	String dboccupancy =map.get("occupancy").toString();
										 	  
//											Iterator iter = map.entrySet().iterator();
//											while (iter.hasNext()) {
//												Map.Entry entry = (Map.Entry) iter.next();
//												Object key = entry.getKey();
//												Object val = entry.getValue();
//											}
//											 
											 
											if ((dblight.endsWith(ScreenLight)) // 数据库取出的车道(存储过程里已转化) 和 页面显示的车道 相等
													&& (dbIndirection.endsWith(Screendir)) // 数据库取出的方向 和 页面显示的方向 相等
													&& (dbsigid.endsWith(sigid)) // 数据库取出的信号机// 和// 页面显示的信号机 相等
												) 
											{
												String dir = GetFromLaneToLane(Screendir, ScreenLight);
												String FromlaneNumber = dbinlanenum;//laneNumbers.get(q)[3].toString();
												String TolaneNumber = dboutlanenum;//laneNumbers.get(q)[5].toString();
												String occupancy = dboccupancy;//laneNumbers.get(q)[6].toString();
												String Queuelength = "0";

												Element From_lane = doc.createElement("From_lane");
												From_lane.setAttribute("value",dir.split(",")[0]);
												Channel.appendChild(From_lane);
												Text tFrom_lane = doc.createTextNode(FromlaneNumber);
												From_lane.appendChild(tFrom_lane);

												Element To_lane = doc.createElement("To_lane");
												To_lane.setAttribute("value",dir.split(",")[0]);
												Channel.appendChild(To_lane);
												Text tTo_lane = doc.createTextNode(TolaneNumber);
												To_lane.appendChild(tTo_lane);

												Element Percent_occupancy = doc.createElement("Parameter");
												Percent_occupancy.setAttribute("value","Percent_occupancy");
												Channel.appendChild(Percent_occupancy);
												Text tPercent_occupancy = doc.createTextNode(occupancy);
												Percent_occupancy.appendChild(tPercent_occupancy);

												Element Queue_length = doc.createElement("Parameter");
												Queue_length.setAttribute("value","Queue_length");
												Channel.appendChild(Queue_length);
												Text tQueue_length = doc.createTextNode(Queuelength);
												Queue_length.appendChild(tQueue_length);

												break;
											}

										}
										seq++;
									}
								} 
							}
							Text tChannel_sum = doc.createTextNode(String.valueOf(seq-1));
							Channel_sum.appendChild(tChannel_sum);
							PhaseCount++;
						}
					}

					// 写入Phase_sum
					Text tPhase_sum = doc.createTextNode(String.valueOf(signalstagetables.size()));
					Phase_sum.appendChild(tPhase_sum);
				}
			}
			writeXMLFile(path, doc);
		}

		if(JobMethod.Objects.size()>0)
		{
			// Call Method
			readXML r = new readXML();
			
			r.readXML(path, CoorArea, "Percent_occupancy");
	
			WriteToSignalByXML(path);
		}
	}

	// 连接信号机
	private void ConnectSignal(String ip, Integer port) throws Exception {
		core.Open();

		// 建立信号机对象，使用远程信号机地址，需指定端口以及通信内核

		signal = ownSignal.getSignal(ip, port, core);

	}

	private void writeXMLFile(String outfile, Document doc) throws IOException {
	
		FileOutputStream fos = new FileOutputStream(outfile);
		OutputStreamWriter outwriter = new OutputStreamWriter(fos);
		// ((XmlDocument)doc).write(outwriter); //出错！
		callWriteXmlFile(doc, outwriter, "gb2312");
		outwriter.close();
		fos.close();
	}

	// 写入XML文件
	private void callWriteXmlFile(Document doc, Writer w, String encoding) {
		try {
			Source source = new DOMSource(doc);
			Result result = new StreamResult(w);
			Transformer xformer = TransformerFactory.newInstance()
					.newTransformer();
			xformer.setOutputProperty(OutputKeys.ENCODING, encoding);
			xformer.transform(source, result);
		} catch (TransformerConfigurationException e) {
			e.printStackTrace();
		} catch (TransformerException e) {
			e.printStackTrace();
		}
	}

	public void WriteToSignalByXML(String xmlFile) throws Exception {

	
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		
		Document doc = db.parse(new File(xmlFile));

		// root
		Element root = doc.getDocumentElement();
		//System.out.println("根元素为:" + root.getTagName());

		// 定义存储
		// 获取所有 Intersection
		NodeList IntersectionList = root.getElementsByTagName("Intersection");

		for (int i = 0; i < IntersectionList.getLength(); i++) {
			Element Intersection = (Element) IntersectionList.item(i);

			// 获取 Intersection ID
			int Intersection_ID = Integer.parseInt(Intersection.getAttribute("value"));

			// 连接信号机
			String ip = "";
			String sigid = "";
//			if(JobMethod.Objects.size()>i)
//			{
//				Object[] o = (Object[]) JobMethod.Objects.get(i);
//				sigid=	String.valueOf(o[0]);	
//				ip = String.valueOf(o[1]);
//			}
			if(JobMethod.Objects.size()>i)
			{
				for (Object p : JobMethod.Objects) {
					Object[] o = (Object[]) p;
	
					sigid = String.valueOf(o[0]);
					if (String.valueOf(Intersection_ID).equals(sigid)) {
						ip = String.valueOf(o[1]);
					}
				}
			}
			if (!(ip.equals(""))) {
				ConnectSignal(ip, port);

				NodeList PhaseList = Intersection.getElementsByTagName("Phase");
				for (int j = 0; j < PhaseList.getLength(); j++) {
					Element Phase = (Element) PhaseList.item(j);
					NodeList TimeList = Phase.getElementsByTagName("Time");
					for (int k = 0; k < TimeList.getLength(); k++) {
						Element Time = (Element) TimeList.item(k);
						if (Time.getAttribute("value").toString().equals("Green_time")) {
							int Phase_ID = Integer.parseInt(Phase.getAttribute("value"));
							int Green_time = Integer.parseInt(Time.getTextContent());

							System.out.println("Intersection_ID:"
									+ Intersection_ID + ";Phase:" + Phase_ID
									+ ";Green_time:" + Green_time);

							JobMethod.ownControlSchemeConfigurationEntryList
									.get(i).PhaseConfigurations.get(j).PhaseGreenTime = Green_time;

						}
					}
				}

				ownControlSchemeConfigurationSetAnswer rtn = signal
						.setControlSchemeConfiguration(JobMethod.ownControlSchemeConfigurationEntryList
								.get(i));
				if (rtn.getSucceed()) {
					System.out.println("更新成功。");
				} else {
					System.out.println("更新失败。");
				}
				core.Close();
			}
		}
	}

	private String TransferDirection(String dir) {
		String ret = "";
		if (dir.endsWith("1")) {
			ret = "north";
		} else if (dir.endsWith("4")) {
			ret = "east";
		} else if (dir.endsWith("7")) {
			ret = "south";
		} else if (dir.endsWith("A")) {
			ret = "west";
		}

		return ret;
	}

	// 页面方向转换成 数据库方向
	private String TransferLightToDb(String light) {
		String ret = "";

		if (light.endsWith("1")) {
			ret = "6";
		} else if (light.endsWith("2")) {
			ret = "2";
		} else if (light.endsWith("3")) {
			ret = "1";
		} else if (light.endsWith("4")) {
			ret = "4";
		} else if (light.endsWith("5")) {
			ret = "5";
		} else if (light.endsWith("6")) {
			ret = "3";
		}
		return ret;
	}

	private String GetFromLaneToLane(String dir, String light) {
		String ret = "";
		if (dir.endsWith("1")) {
			if (light.endsWith("1")) {
				ret = "north,north";
			}
			if (light.endsWith("2")) {
				ret = "north,east";
			}
			if (light.endsWith("3")) {
				ret = "north,south";
			}
			if (light.endsWith("6")) {
				ret = "north,west";
			}
		}
		if (dir.endsWith("4")) {
			if (light.endsWith("1")) {
				ret = "east,east";
			}
			if (light.endsWith("2")) {
				ret = "east,south";
			}
			if (light.endsWith("3")) {
				ret = "east,west";
			}
			if (light.endsWith("6")) {
				ret = "east,north";
			}
		}
		if (dir.endsWith("7")) {
			if (light.endsWith("1")) {
				ret = "south,south";
			}
			if (light.endsWith("2")) {
				ret = "south,west";
			}
			if (light.endsWith("3")) {
				ret = "south,north";
			}
			if (light.endsWith("6")) {
				ret = "south,east";
			}
		}
		if (dir.endsWith("A")) {
			if (light.endsWith("1")) {
				ret = "west,west";
			}
			if (light.endsWith("2")) {
				ret = "west,north";
			}
			if (light.endsWith("3")) {
				ret = "west,east";
			}
			if (light.endsWith("6")) {
				ret = "west,south";
			}
		}
		return ret;
	}

}
