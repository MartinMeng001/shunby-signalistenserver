package com.smp.common;

import java.io.IOException;
import java.util.List;
import java.util.ResourceBundle;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.apache.struts2.ServletActionContext;
import com.smp.authority.servcieImpl.PermissionServiceImpl;
import com.smp.authority.service.PermissionService;
import com.smp.userGroup.domain.PubUser;


public class CommPermmision {

	   private static final long serialVersionUID = 1L;
		//public static boolean Event_ADD_Status;
		//public static boolean Event_EDT_Status;
		//public static  boolean Event_DEL_Status;
		//public static  boolean Event_VIW_Status;	
	   
	   private PermissionServiceImpl pservice = new PermissionServiceImpl();
	   
	   public String Permission(int ModuleID) throws IOException
	   {
		   HttpServletRequest request=ServletActionContext.getRequest();
		   HttpSession session = request.getSession(true);	
		   String username = (String)session.getAttribute("username"); 
		  
		   if(username!=null && username!="")
		   {
			   int userID = GetUserID(username);
			   List  moduleList = pservice.GetEventList(userID, ModuleID);
			   if(moduleList.size()!=0)
				   return "yesAuth";
			   else return "noAuth";			
		   }		   
		   else
			   return "noLogin";
	   }
	   
	  /* public void SetEventStatus(int eventID) throws IOException
		{
			String eventText= pservice.GetEventTextList(eventID);
			 ResourceBundle bundle = ResourceBundle.getBundle("errormessages");
			if(eventText.equals(bundle.getString("event.add")))
			{
				Event_ADD_Status = true;
			}
			if(eventText.equals(bundle.getString("event.edit")))
			{
				Event_EDT_Status = true;
			}
			if(eventText.equals(bundle.getString("event.del")))
			{
				Event_DEL_Status = true;
			}
			if(eventText.equals(bundle.getString("event.view")))
			{
				Event_VIW_Status = true;
			}			
			
		}*/
	   
	   public int GetModuleID(String Module)
	   {
		   return pservice.GetModuleID(Module);
	   }
	   
	   public int  GetEventID(String Event)
	   {
		   return pservice.GetEventID(Event);
	   }
	   
	   public int GetUserID(String username)
	   {
		   PubUser user = pservice.GetUserID(username);
		   if(user!=null) return user.getId();
		   return 0;
	   }
	   
	   public String GetUserName(int userid)
	   {
		   return pservice.GetUserName(userid);
	   }
	   
	   public boolean UniqueField(String tableName,String fieldName,String fieldValue)  {
			if(pservice.UniqueField(tableName, fieldName,fieldValue)>0)
				return false;
			else return true;
				
		}
	   
	  /* public void SetinitEventStatus()
	   {
		  Event_ADD_Status = false;
		  Event_EDT_Status = false;
		  Event_DEL_Status = false;
		  Event_VIW_Status = false;	
		   
	   }*/
}

