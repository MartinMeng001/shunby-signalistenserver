package RegionalCoordinationControl.region;


import java.io.*;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.SAXReader;
import org.dom4j.io.XMLWriter;


	public class WXML {
		//int number;//·����Ŀ
		// ArrayList< Intersection > Network;
		public void  writeXML(String FileName, ArrayList < Intersection> Network,int[] CoorArea){
			File pFile = new File(FileName); 
			Document doc = null;
			//Network = new ArrayList< Intersection >( );
			try {
				doc = read(pFile);
				Element root = getRootElement(doc);
				System.out.println("root:"+root.getName());							
				for (Iterator i = root.elementIterator(); i.hasNext();) {			
				
					Element Intersection = (Element) i.next();
					System.out.println("Name:"+Intersection.getName());
					int IntersectionNumXML=Integer.valueOf(Intersection.attribute("value").getValue());
					System.out.println("IntersectionNum:"+IntersectionNumXML);
					//Judge
					if(JudgeIntersection(IntersectionNumXML,CoorArea))
					{
						for(Iterator ii=Intersection.elementIterator();ii.hasNext();)
						{
							Element ParaXML = (Element) ii.next();
							String ParaName=ParaXML.getName();
						
							if(ParaName.equalsIgnoreCase("Phase"))
							{
								int SinglePhaseNum=Integer.parseInt(ParaXML.attribute("value").getValue());
								System.out.println("SinglePhaseNum: "+SinglePhaseNum);
								for(Iterator iii=ParaXML.elementIterator();iii.hasNext();)
								{
									Element PhaseParaXML = (Element) iii.next();
									String ParaParaName=PhaseParaXML.getName();
									String ParaParaValue=PhaseParaXML.attribute("value").getValue();
									if(ParaParaName.equalsIgnoreCase("Time"))
									{									
											if(ParaParaValue.equalsIgnoreCase("Green_time"))
											{
												int Green_time = 0;
												for(int j=0;j<Network.size();j++)
												{
													Intersection temp=Network.get(j);
													if(IntersectionNumXML==temp.GetIntesectionID())
													{
														Green_time=temp.GetGreen_phase(SinglePhaseNum);
													}
												}
												System.out.println("Green_time: "+String.valueOf(Green_time));
												PhaseParaXML.setText(String.valueOf(Green_time));
											}
									}
								}
							}
							else{}
						}	
					}
					else{System.out.println("Not in Coordintaion Area!!");}
				}	
			} catch (MalformedURLException e) {
				e.printStackTrace();
			} catch (DocumentException e) {
				e.printStackTrace();
			}	
			 //������ڵ����rootElement,��ǩ��Ϊstudent
			 XMLWriter writer=null;
			 
			 try {
					OutputFormat fmt = new OutputFormat();
					//���������ʽ����
					 fmt.setEncoding("gb2312");
					 writer = new XMLWriter(fmt);
					 //�������ʽΪ����,����XML�ļ��������
					 OutputStream out = new FileOutputStream(FileName);
					//���������..
					 writer.setOutputStream(out);
					 } 
			 catch (Exception e) {		
				e.printStackTrace();
			 }	
			 try {
				 writer.write(doc);
				 //���doc����,���γ�XML�ļ�
				 } catch (Exception e) {	
				 e.printStackTrace();
				 }
				 System.out.println("transform ok");
		}
		public  Document read(File file) throws MalformedURLException,DocumentException {
			SAXReader reader = new SAXReader();
			Document document = reader.read(file);
			return document;
		}

		public  Element getRootElement(Document doc) {
			return doc.getRootElement();
		}
		public boolean JudgeIntersection(int Num,int[]CoorArea){
			boolean flag=false;
			System.out.println("Area size:"+CoorArea.length);
			for(int i=0;i<CoorArea.length;i++)
			{
				if(Num==CoorArea[i])
				{
					flag=true;
					break;
				}
			}
			return flag;
		}
		/* public static void main(String[] args) throws Exception { 
			 WXML r=new WXML();
			 r.readXML("XML.xml");
		 }*/
	}

	
	
	