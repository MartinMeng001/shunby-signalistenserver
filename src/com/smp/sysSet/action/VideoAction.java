package com.smp.sysSet.action;

import java.awt.*; 
import java.awt.image.BufferedImage;
import java.io.*; 
import java.sql.Blob;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.ServletActionContext;

//import sun.misc.BASE64Encoder;

import com.smp.base.BaseAction;
import com.smp.sysSet.domain.Signaldayschedule;
import com.smp.sysSet.domain.VideoBufferData;
import com.smp.sysSet.domain.VideoCamera;
import com.smp.sysSet.domain.VideoThreadPool;
import com.smp.sysSet.domain.ownCamera;
import com.smp.sysSet.domain.ownCameraPool;
import com.smp.sysSet.serviceImpl.SignalHolidayscheduleService;

public class VideoAction extends BaseAction {
	private static final long serialVersionUID = -2935007868903382201L;
	private HttpServletRequest request; 
     
	@Override
	protected void ListpageInAction() throws Exception {

	}

	@Override
	protected void AddpageInAction() throws Exception {

	}

	@Override
	protected void EditpageInAction() throws Exception {

	}  
	/**
	 * 页面显示大图片
	 * 
	 * @author Bean
	 * @return
	 */
	@SuppressWarnings("null")
	public String getBigImgFromByte() {
		try {
		 	//String sip = ServletActionContext.getRequest().getParameter("sip"); 
		 //	int sport =Integer.parseInt( ServletActionContext.getRequest().getParameter("sport")); 
		 
		 	     
			ownCameraPool pool;	
			if(VideoBufferData.CameraPool==null)
			{
				pool=new ownCameraPool();
				VideoBufferData.CameraPool=pool;
			}
			else			
			{
				pool=VideoBufferData.CameraPool;
			}
			ownCamera camera=pool.getCamera("192.168.0.168", 9003);
			
			byte[] bigImgByte = camera.getImage(true);
			//BufferedImage bf= FrameDataToImage.createImage(bigImgByte,320,240);
			//byte[] data = ((DataBufferByte) bf.getData().getDataBuffer()).getData();
			ServletOutputStream out = null;
			HttpServletResponse response = ServletActionContext.getResponse();

			 
			try {  
				response.setContentType("image/jpeg"); 
				out = response.getOutputStream();
				out.write(bigImgByte);
				out.flush();
			} catch (Exception e) {
				System.out.println("没有图片！！");
			} finally {
				try {
					if (null != out)
						out.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			} 
		 	
//			if(!VideoBufferData.IsLock)
//			{
//				VideoCamera item=new VideoCamera();
//				item.IP="192.158.0.l1";
//				item.Port=22;
//				VideoThreadPool tp=new VideoThreadPool();
//				item=tp.CreateThread(item,false);
//				
//				//启动成功后，开始读取Buffer数据	 
//				if(VideoBufferData.BufferData.length>0)
//				{
//					byte[] bigImgByte = VideoBufferData.BufferData;
//					ServletOutputStream out = null;
//					HttpServletResponse response = ServletActionContext.getResponse();
//
//					 
//					try {  
//						response.setContentType("image/jpeg");
//						out = response.getOutputStream();
//						out.write(bigImgByte);
//						out.flush();
//					} catch (Exception e) {
//						System.out.println("没有图片！！");
//					} finally {
//						try {
//							if (null != out)
//								out.close();
//						} catch (IOException e) {
//							e.printStackTrace();
//						}
//					} 
//				}	 
//			} 
		 	
//		 		Map map = new HashMap();
//		 		if(!VideoBufferData.IsLock)
//				{
//					VideoCamera item=new VideoCamera();
//					item.IP=sip;
//					item.Port=sport;
//					VideoThreadPool tp=new VideoThreadPool();
//					item=tp.CreateThread(item,false);
//					
//					//启动成功后，开始读取Buffer数据	 
//					if(VideoBufferData.BufferData.length>0)
//					{
//						byte[] bigImgByte = VideoBufferData.BufferData; 
//						  //加密转换  
//					 long dat=System.currentTimeMillis();
//				        BASE64Encoder enc = new BASE64Encoder();  
//				        //加密运算之后 将byte[]转化为base64的String  
//				        String encryptedtext = enc.encode(bigImgByte);  
//
//						System.out.println("减肥："+(System.currentTimeMillis() - dat));
//						System.out.println();
//						map.put("src", encryptedtext);					 
//					}	 
//				} 
//		 		else
//		 		{
//		 			map.put("src", "-1");
//		 		}
		 			
//					BufferedInputStream in = new BufferedInputStream(new FileInputStream("c:\\s.jpg"));
//					ByteArrayOutputStream out = new ByteArrayOutputStream(in.available());
//
//					byte[] temp = new byte[in.available()];
//					int size = 0;
//					while ((size = in.read(temp)) != -1) {
//						out.write(temp, 0, size);
//					}
//					in.close();
//					// byte[] content = out.toByteArray();
//					byte[] tmp = out.toByteArray();
//					  //加密转换  
//			        BASE64Encoder enc = new BASE64Encoder();  
//			        //加密运算之后 将byte[]转化为base64的String  
//			        String encryptedtext = enc.encode(tmp);  
//					Map map = new HashMap();
//					map.put("src", encryptedtext);
//				 
//					resultObj = JSONObject.fromObject(map);
//					System.out.println(resultObj.toString());
//					setResultObj(resultObj);
//				 	 
//			//启动成功后，开始读取Buffer数据	 
//			if (VideoBufferData.BufferData.length > 0) {
//				  
//				out.clear(); 
//
//				int width = 300, height = 300;
//				
//				ByteArrayInputStream in = new ByteArrayInputStream(VideoBufferData.BufferData);    //将b作为输入流；
//				
//			 	BufferedImage image = ImageIO.read(in); 
//			 		
//				Graphics g = image.getGraphics();
//				 
//				g.drawImage(image, 0, 0, null, null); 
//				
//				//BufferedImage image = new BufferedImage(width, height,BufferedImage.TYPE_4BYTE_ABGR);
//
//
//				//以下填充背景颜色
//
//				//g.setColor(Color.GREEN);
//
//				//g.fillRect(0, 0, width, height);
//	 
//				//g.drawString(random,5,14); 
//				 
//
//				g.dispose();
//
//				ServletOutputStream outStream = response.getOutputStream();
//
//				JPEGImageEncoder encoder = JPEGCodec
//						.createJPEGEncoder(outStream);
//
//				encoder.encode(image);
//
//				outStream.close();
//			}
//			else
//			{
//			
//			}
		//	return "streams";
			return null;
		} catch (Exception e) {
			System.out.println("error");

			return null;
		}
	}

	public String CallVideo() throws Exception {
		String sigids = ServletActionContext.getRequest().getParameter("SIGID");

		// vvcbcxvxvxcv
		//
		System.out.println(sigids);
		return "view";
	}

	public void setServletRequest(HttpServletRequest arg0  ) {
		this.request = arg0; 
	}

 
}
