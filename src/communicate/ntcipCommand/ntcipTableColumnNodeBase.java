

// TableColumnNodeBase 类表示一个 NTCIP 树上的表格类型节点的下属节点，同样具有唯一 OID 标识
// 继承自 NodeBase 类，使用父类封装的 NTCIP 的数据获取方法，并不负责 UDP 通信和 SNMP 封包功能
// 提供了 getValue 方法，用来从设备读取 Variable 数据（需要提供 CommunicateCore 对象用于通信和 Signal 对象获取设备地址）
// getValue 不同于 NodeBase 类，需要提供行索引来获取指定行的数据


package communicate.ntcipCommand;

import org.snmp4j.smi.OID;
import org.snmp4j.smi.OctetString;
import org.snmp4j.smi.Variable;

import communicate.smpCommunicate.ntcipSignal;

public class ntcipTableColumnNodeBase extends ntcipNodeBase {

	public ntcipTableColumnNodeBase( OID nodeOID, objectStatus nodeStatus, objectType nodeType, objectSupport nodeSupport,
			objectAccess nodeAccess, objectSyntax nodeSyntax ) 
	{
		super(nodeOID, nodeStatus, nodeType, nodeSupport, nodeAccess, nodeSyntax);
	}

	// 根据指定的行索引获取数据
	public ntcipVariables getValue( ntcipCommunicateCore core, ntcipSignal signal, int Index ) throws Exception
	{
		return super.getValue( core, signal,  new OID( this.getOID().toString() + "." + ((Integer)Index).toString() ) );
	}

	// 设定指定行索引的数据
	public void setValue ( ntcipCommunicateCore core, ntcipSignal signal, Variable data, int Index ) throws Exception
	{
		super.setValue( core, signal, (OctetString)data, new OID( this.getOID().toString() + "." + ((Integer)Index).toString() ) );
	}

}
