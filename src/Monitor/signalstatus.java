package Monitor;

//import java.io.File;
//import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
//import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;

//import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import com.smp.base.BaseAction;
//import jakarta.servlet.http.HttpServletRequest;
public class signalstatus extends BaseAction implements ServletRequestAware {//
	private static final long serialVersionUID = -2935007868903382201L;
	private HttpServletRequest request;
    public static List<signalstatusmodel> signalstatuslist =  new ArrayList<signalstatusmodel>();
    public signalstatus(){  }
	
//	public void setServletRequest(HttpServletRequest arg0) {
//		 this.request = arg0;
//	}

	@Override
	public void setServletRequest(HttpServletRequest arg0) {
		// TODO Auto-generated method stub
		this.request = arg0;
	}

	
}
