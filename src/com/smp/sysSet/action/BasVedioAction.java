 package com.smp.sysSet.action;
 
 import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.smp.base.BaseAction;
 import com.smp.sysSet.domain.BasCross;
 import com.smp.sysSet.domain.BasVideo;
 import com.smp.sysSet.service.IBasVedioService;
 import com.smp.sysSet.serviceImpl.BasCrossService;
 import com.smp.sysSet.serviceImpl.BasVedioService;
 import java.util.HashSet;
 import java.util.List;
 import java.util.Set;
 import org.apache.struts2.ServletActionContext;
 
 public class BasVedioAction extends BaseAction
 {
   private static final long serialVersionUID = 1L;
   IBasVedioService service = new BasVedioService();
   private BasCrossService basCrossservice = new BasCrossService();
 
   public void UpdateBasVideo() throws Exception
   {
	   try
	   {
	     int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("crossid")).intValue();
	     System.out.println("id="+id);
	     BasCross basCross = this.basCrossservice.findById(Integer.valueOf(id));
	 
	     String txtvedio1 = String.valueOf(ServletActionContext.getRequest().getParameter("txtvedio1"));
	     String txtvedio2 = String.valueOf(ServletActionContext.getRequest().getParameter("txtvedio2"));
	     String txtvedio3 = String.valueOf(ServletActionContext.getRequest().getParameter("txtvedio3"));
	     String txtvedio4 = String.valueOf(ServletActionContext.getRequest().getParameter("txtvedio4"));
	 
	     int itmeid1 = Integer.valueOf(ServletActionContext.getRequest().getParameter("itmeid1")).intValue();
	     int itmeid2 = Integer.valueOf(ServletActionContext.getRequest().getParameter("itmeid2")).intValue();
	     int itmeid3 = Integer.valueOf(ServletActionContext.getRequest().getParameter("itmeid3")).intValue();
	     int itmeid4 = Integer.valueOf(ServletActionContext.getRequest().getParameter("itmeid4")).intValue();
	 
	     Set basVideo = new HashSet(0);
	 
	     BasVideo mdl = new BasVideo();
	     mdl.setItmeid(Integer.valueOf(itmeid1));
	     mdl.setVideoLocation(txtvedio1);
	     mdl.setSeq(Integer.valueOf(1));
	     mdl.setBasCross(basCross);
	     basVideo.add(mdl);
	 
	     BasVideo mdl2 = new BasVideo();
	     mdl2.setItmeid(Integer.valueOf(itmeid2));
	     mdl2.setVideoLocation(txtvedio2);
	     mdl2.setSeq(Integer.valueOf(2));
	     mdl2.setBasCross(basCross);
	     basVideo.add(mdl2);
	 
	     BasVideo md3 = new BasVideo();
	     md3.setItmeid(Integer.valueOf(itmeid3));
	     md3.setVideoLocation(txtvedio3);
	     md3.setSeq(Integer.valueOf(3));
	     md3.setBasCross(basCross);
	     basVideo.add(md3);
	 
	     BasVideo md4 = new BasVideo();
	     md4.setItmeid(Integer.valueOf(itmeid4));
	     md4.setVideoLocation(txtvedio4);
	     md4.setSeq(Integer.valueOf(4));
	     md4.setBasCross(basCross);
	     basVideo.add(md4);
	 
	     this.service.Update(basVideo);
	   }
	   catch(Exception e)
	   {
		   System.out.println(e.toString());
	   }
   }
 
   public String getByCrossId() throws Exception {
	    int id = Integer.valueOf(ServletActionContext.getRequest().getParameter("crossid")).intValue();
	    JSONArray resultArray = new JSONArray();

	    List<BasVideo> re = this.service.FindById(Integer.valueOf(id));
	    for (BasVideo video : re) {
	        JSONObject m = new JSONObject();
	        m.put("location", video.getVideoLocation() != null ? video.getVideoLocation() : "");
	        m.put("seq", video.getSeq());
	        m.put("itemid", video.getItmeid());
	        resultArray.add(m);
	    }

	    this.resultArray = resultArray;
	    System.out.println(this.resultArray.toJSONString());
	    setResultArray(this.resultArray);
	    return "jsonarray";
	}
 }

