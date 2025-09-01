package RegionalCoordinationControl.region;


import java.io.IOException;
import java.net.*;
public class UDP {

	/**
	 * @param args
	 */
	private static final int SENDPORT = 7777;//�Է����Ͱ�
	private static final int RECEIVEPORT = 6666;
	private DatagramSocket dataSocket;
    private DatagramPacket dataPacket;
    private byte receiveByte[];
   private String receiveStr;
   private byte sendDataByte[];
   private String sendStr;
   private int TimeIndex;//5min
   private static int[] CoorArea;
   
	 public boolean SeverInit() {
	        try {
	            dataSocket = new DatagramSocket(SENDPORT);
	            receiveByte = new byte[1024];
	            dataPacket = new DatagramPacket(receiveByte, receiveByte.length);
	            receiveStr = "";
	            int i = 0;
	            while (i == 0)// ����ݣ���ѭ��
	            {
	            	System.out.print("I am looking for an infomation!");
	            	//Thread.sleep(200);
	                dataSocket.receive(dataPacket); 
	                i = dataPacket.getLength();
	                //System.out.println("i:"+i);
	                // �������
	                if (i ==8) {
	                    // ָ�����յ���ݵĳ���,��ʹ�����������ʾ,��ʼʱ�����׺�����һ��
	                    receiveStr = new String(receiveByte, 0, dataPacket.getLength());
	                    System.out.println(receiveStr);
	                    TimeIndex=Integer.parseInt(receiveStr.substring(0, 3));
	                    System.out.println(TimeIndex);
	                    System.out.println("------------------------------------------------------------------------");
	                    System.out.println("------------------------------------------------------------------------");
	                    if (TimeIndex>0)
	                   {
	                	   CoorArea=new Period(TimeIndex).JudgeArea();
	                	   System.out.println("CoorArea Size:"+CoorArea.length);
	                	   dataSocket.close();
	                	   return true;
	                   }
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        dataSocket.close();
			return false;
	    }
	 public void ClientInit() {
	        try {
	            // ָ���˿ںţ�����������Ӧ�ó������ͻ
	            dataSocket = new DatagramSocket(SENDPORT+1);//PORT+1
	            sendDataByte = new byte[1024];
	            sendStr = "ddccbbaa";
	            sendDataByte = sendStr.getBytes();
	            InetAddress addr = InetAddress.getLocalHost().getLocalHost();
	            dataPacket = new DatagramPacket(sendDataByte, sendDataByte.length,addr, RECEIVEPORT);
	            dataSocket.send(dataPacket);
	            System.out.println("I have sent the data!!"+RECEIVEPORT+";"+addr);
	            dataSocket.close();
	        } catch (SocketException se) {
	            se.printStackTrace();
	        } catch (IOException ie) {
	            ie.printStackTrace();
	        }
	    }
	
	
	public static void main(String[] args) throws InterruptedException {
		UDP u=new UDP();
		readXML r=new readXML();
	//	writeXML w=new writeXML();
		boolean ListenFlag=false;
		//����UDP�ź�
		while(true)
		{
			if(ListenFlag)//�յ���д�ź���
			{
				//Deal
				 //r.readXML("XML.xml",CoorArea);
				r.readXML("C://Users//Public//paramics//programmer//plugins//2//XML.xml", CoorArea,"QueueLength");
				//UDP�ź�֪ͨ
				u.ClientInit();
				ListenFlag=false;
			}
			else{
				ListenFlag=u.SeverInit();
				System.out.print("ListenFlag: "+ ListenFlag);
				}
		}
	}
}
