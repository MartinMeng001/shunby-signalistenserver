package RegionalCoordinationControl.region;


import java.io.*;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;


	public class readXML {
		//int number;//·����Ŀ
		 ArrayList< Intersection > Network;
		public void  readXML(String FileName,int[] CoorArea, String parameter){
			File pFile = new File(FileName); 
			Document doc = null;
			ArrayList < Intersection> Network = new ArrayList<Intersection >();
			try {
				doc = read(pFile);
				Element root = getRootElement(doc);
				System.out.println("root:"+root.getName());
				int count=0;
	
				for (Iterator i = root.elementIterator(); i.hasNext();) {			
					int Type = 0;//"0:Cross","1:��T-junction","2:��T-junction","3:��T-junction","4:��T-junction"
					int[] Nerbo=new int[4];//"0:��","1:��","2:��","3:��"
					int period[] = new int[2];//·�ں� ;Max_Min(2:0Min;1Max)
					int Phase_Num = 0;
					int Lane[][][] = null;
					int LaneDirection[][][]=null;//"0:��","1:��","2:��","3:��"
					int Queue_length[][] =null;//·��Number,Phase_Num,channelNum
					int Rate_percent[][] = null;//·��Number,Phase_Num,channelNum*/
					Element Intersection = (Element) i.next();
					System.out.println("Name:"+Intersection.getName());
					int IntersectionNumXML=Integer.valueOf(Intersection.attribute("value").getValue());
					System.out.println("IntersectionNum:"+IntersectionNumXML);
					for(Iterator ii=Intersection.elementIterator();ii.hasNext();)
					{
						Element ParaXML = (Element) ii.next();
						String ParaName=ParaXML.getName();
						if (ParaName.equalsIgnoreCase("NeighbourNode"))
						{
							String NeiborValueXML=ParaXML.attribute("value").getValue();
							int NerboNum=Integer.parseInt(ParaXML.getText());
							if  (NeiborValueXML.equalsIgnoreCase("East"))
							{
								Nerbo[0]=NerboNum;
							}
							else if  (NeiborValueXML.equalsIgnoreCase("South"))
							{
								Nerbo[1]=NerboNum;
							}
							else if  (NeiborValueXML.equalsIgnoreCase("West"))
							{
								Nerbo[2]=NerboNum;
							}
							else if  (NeiborValueXML.equalsIgnoreCase("North"))
							{
								Nerbo[3]=NerboNum;
							}
							else{
									System.out.println("NeiborValueXML:"+NeiborValueXML);
							}	
						}
						else if(ParaName.equalsIgnoreCase("Cycle"))
						{
							String CycleValueXML=ParaXML.attribute("value").getValue();
							int CycleNum=Integer.parseInt(ParaXML.getText());
							if  (CycleValueXML.equalsIgnoreCase("Max"))
							{
								period[1]=CycleNum;
							}
							else if  (CycleValueXML.equalsIgnoreCase("Min"))
							{
								period[0]=CycleNum;
							}
							else{
								System.out.println("CycleValueXML:"+CycleValueXML);
						}	
						}
						else if(ParaName.equalsIgnoreCase("Phase_sum"))
						{
							//String PhaseNumValueXML=ParaXML.attribute("value").getValue();
							//Phase_Num=Integer.parseInt(PhaseNumValueXML);	
							Phase_Num=Integer.parseInt(ParaXML.getText());
							Lane=new int[Phase_Num][][];//·�ں� ;��λ��;2chnnel;�����ε�·��(2:0����;1����)
							LaneDirection=new int[Phase_Num][][];//·�ں� ;��λ��;2chnnel;�����η���(2:0����;1����)
							Queue_length=new int [Phase_Num][];
							Rate_percent=new int[Phase_Num][];
						}
						else if(ParaName.equalsIgnoreCase("Type"))
						{
							String TypeValueXML=ParaXML.attribute("value").getValue();
							if (TypeValueXML.equalsIgnoreCase("Cross"))
							{
								Type=0;
							}else if  (TypeValueXML.equalsIgnoreCase("West-T"))
							{
								Type=1;
								}
							else if  (TypeValueXML.equalsIgnoreCase("South-T"))
							{
								Type=2;
							}
							else if  (TypeValueXML.equalsIgnoreCase("East-T"))
							{
								Type=3;
							}
							else if  (TypeValueXML.equalsIgnoreCase("North-T"))
							{
								Type=4;
							}
							else{
								System.out.println("TypeValueXML:"+TypeValueXML);
							}
						}
						else if(ParaName.equalsIgnoreCase("Phase"))
						{
							int SinglePhaseNum=Integer.parseInt(ParaXML.attribute("value").getValue());
							for(Iterator iii=ParaXML.elementIterator();iii.hasNext();)
							{
								Element PhaseParaXML = (Element) iii.next();
								String ParaParaName=PhaseParaXML.getName();
				
								//System.out.println("ParaParaName:"+ParaParaName);
								if(ParaParaName.equalsIgnoreCase("Channel_sum"))
								{
									int ChannelSum=Integer.parseInt(PhaseParaXML.getText());
									Lane[SinglePhaseNum-1]=new int[ChannelSum][2];//·�ں� ;��λ��;2chnnel;�����ε�·��(2:0����;1����)
									LaneDirection[SinglePhaseNum-1]=new int[ChannelSum][2];//·�ں� ;��λ��;2chnnel;�����η���(2:0����;1����)
									Queue_length[SinglePhaseNum-1]=new int [ChannelSum];
									Rate_percent[SinglePhaseNum-1]=new int[ChannelSum];
								}
								else if(ParaParaName.equalsIgnoreCase("Channel"))
								{
									int SingleChannelNum=Integer.parseInt(PhaseParaXML.attribute("value").getValue());
									for(Iterator iiii=PhaseParaXML.elementIterator();iiii.hasNext();)
									{
										Element ChannelParaXML = (Element) iiii.next();
										String ChannelParaName=ChannelParaXML.getName();
										//System.out.println("ChannelParaName:"+ChannelParaName);	
										String ChannelParaValueXML=ChannelParaXML.attribute("value").getValue();
										if(ChannelParaName.equalsIgnoreCase("From_lane"))
										{
											//System.out.println(ChannelParaXML.getText());
											Lane[SinglePhaseNum-1][SingleChannelNum-1][0]=Integer.parseInt(ChannelParaXML.getText());
											System.out.println("IntersectionNum: "+IntersectionNumXML+" SinglePhaseNum: "+SinglePhaseNum+" SingleChannelNum: "+SingleChannelNum+" Rate_percent: "+ChannelParaXML.getText());		
											//"0:��","1:��","2:��","3:��"
											if(ChannelParaValueXML.equalsIgnoreCase("East"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][0]=0;
											}
											else if(ChannelParaValueXML.equalsIgnoreCase("South"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][0]=1;
											}
											else if(ChannelParaValueXML.equalsIgnoreCase("West"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][0]=2;
											}
											else if(ChannelParaValueXML.equalsIgnoreCase("North"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][0]=3;
											}
										}
										else if(ChannelParaName.equalsIgnoreCase("To_lane"))
										{
											Lane[SinglePhaseNum-1][SingleChannelNum-1][1]=Integer.parseInt(ChannelParaXML.getText());
											System.out.println("IntersectionNum: "+IntersectionNumXML+" SinglePhaseNum: "+SinglePhaseNum+" SingleChannelNum: "+SingleChannelNum+" Rate_percent: "+ChannelParaXML.getText());	
											//"0:��","1:��","2:��","3:��"
											if(ChannelParaValueXML.equalsIgnoreCase("East"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][1]=0;
											}
											else if(ChannelParaValueXML.equalsIgnoreCase("South"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][1]=1;
											}
											else if(ChannelParaValueXML.equalsIgnoreCase("West"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][1]=2;
											}
											else if(ChannelParaValueXML.equalsIgnoreCase("North"))
											{
												LaneDirection[SinglePhaseNum-1][SingleChannelNum-1][1]=3;
											}
										}
										 if(ChannelParaValueXML.equalsIgnoreCase("Percent_occupancy"))
										{
											Rate_percent[SinglePhaseNum-1][SingleChannelNum-1]=Integer.parseInt(ChannelParaXML.getText());
											System.out.println("IntersectionNum: "+IntersectionNumXML+" SinglePhaseNum: "+SinglePhaseNum+" SingleChannelNum: "+SingleChannelNum+" Rate_percent: "+ChannelParaXML.getText());	
										}
										else if(ChannelParaValueXML.equalsIgnoreCase("Queue_length"))
										{
											Queue_length[SinglePhaseNum-1][SingleChannelNum-1]=Integer.parseInt(ChannelParaXML.getText());
											System.out.println("IntersectionNum: "+IntersectionNumXML+" SinglePhaseNum: "+SinglePhaseNum+" SingleChannelNum: "+SingleChannelNum+" Queue_length: "+ChannelParaXML.getText()+"  "+Integer.parseInt(ChannelParaXML.getText()));	
										}
										
									}
								}
							}
						}
						else{}
					}	
					Intersection InterInfo = new Intersection(IntersectionNumXML,Type, Nerbo, period, Phase_Num, Lane, LaneDirection, Queue_length, Rate_percent);
					Network.add(count,InterInfo);
					count++;
				}	
			
			//	d.handle(number,Type,Nerbo,period,Lane,LaneDirection,Queue_length,Rate_percent);
			} catch (MalformedURLException e) {
				e.printStackTrace();
			} catch (DocumentException e) {
				e.printStackTrace();
			}	
			//System.out.println("Size: "+Network.size() );
			Deal d=new Deal();			
			d.handle(FileName,Network, CoorArea,parameter);
		}
		public  Document read(File file) throws MalformedURLException,DocumentException {
			SAXReader reader = new SAXReader();
			Document document = reader.read(file);
			return document;
		}

		public  Element getRootElement(Document doc) {
			return doc.getRootElement();
		}
		
		 public static void main(String[] args) throws Exception { 
			 readXML r=new readXML();
			 int []area={1,2,3,4,5,6,7,8,9};
			// r.readXML("XML.xml",area,"QueueLength");
			 r.readXML("XML.xml",area,"ArriveRate");
		 }
	}

	
	
	/*	int flow[][][]=new int[number][4][2]; //·�ں� ;����;0ֱ��1��ת����ͨ�����
	double Rate[][][]=new double[number][4][2]; //·�ں�;����;0ֱ��1��ת��������
	int lane[][][][]=new int[number][4][2][2];//·�ں� ;����;0ֱ��1��ת;�����ε�·��(2:0����;1����)
	int up_down[][][][]=new int[number][4][2][2];//·�ں� ;����;0ֱ��1��ת;������·�ں�(2:0����;1����)
	int scale[]=new int[number]; 
	int whole_period[]=new int [number];
	int plan[][][][]=new int[number][4][2][3];//·�ں�; ����;0ֱ��1��ת��0��1��2��
	int Maxflow[][][]=new int[number][4][2];//·�ں� ;����;0ֱ��1��ת����ͨ�����
	double congestion[]=new double [number];*/
	
/*	if(TypeValueXML.equalsIgnoreCase("Cross"))
	{
		Type[IntersectionNumXML-1]=0;
	}
	else{
		//T-junction
		Type[IntersectionNumXML-1]=1;
	}*/