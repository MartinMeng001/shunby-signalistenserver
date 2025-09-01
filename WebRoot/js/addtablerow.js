var index = 0;


function addRow(id, ishead) {
	var rowCount = document.getElementById(id).rows.length;
	var userRows = 0;
	if (ishead == "yes")
		userRows = rowCount - 2;
	else
		userRows = rowCount - 1;
	index = userRows + 1;
	var countCell = document.getElementById(id).rows.item(1).cells.length;
	var row = document.getElementById(id).insertRow(
			document.getElementById(id).rows.length);

	for ( var i = 0; i < countCell; i++) {

		var varTd = row.insertCell(i);
		// varTd.id=index+"_"+(i+1);
		if (i == 0) {
			varTd.innerHTML = "<input type='text' id='" + index + '_' + (i + 1) + "' value='" + index + "' class='editInput' size='1'/>";
		} else if (i == 2) {
			if (id == "edittable_color") {
				varTd.innerHTML = "<input id='"	+ index	+ '_' + (i + 1)	+ "'  style='background-color:green;width:30px;' onclick='coloropen(this.id)'/>  ";
			} else {
				varTd.innerHTML = "<input type='text' class='editInput' id='" + index + '_' + (i + 1) + "' />";
			}
		} else if (i == countCell - 1) {
			varTd.innerHTML = "<a href=javascript:del(" + rowCount + ",'" + id + "') class='button' title='删除' style='border:none;width:10px;background-color:#ffffff;left:0px;'><span class='cross icon'></span></a>";
		} else {
			varTd.innerHTML = "<input type='text' class='editInput' id='" + index + '_' + (i + 1) + "'/>";
		}
	}
}

function addRow123(id, ishead) {
	var rowCount = document.getElementById(id).rows.length;
	var userRows = 0;
	if (ishead == "yes")
		userRows = rowCount - 2;
	else
		userRows = rowCount - 1;
	index = userRows + 1;
	var countCell = document.getElementById(id).rows.item(1).cells.length;
	var row = document.getElementById(id).insertRow(
			document.getElementById(id).rows.length);

	for ( var i = 0; i < countCell; i++) {

		var varTd = row.insertCell(i);
		// varTd.id=index+"_"+(i+1);
		if (i == 0) {
			varTd.innerHTML = "<input type='text' id='" + index + '_' + (i + 1)
					+ "' value='" + index + "' class='editInput' size='1'/>";
		} else if (i == 2) {
			if (id == "edittable_color") {
				varTd.innerHTML = "<input id='"
						+ index
						+ '_'
						+ (i + 1)
						+ "'  style='background-color:green;width:30px;' onclick='coloropen(this.id)'/>  ";
			} else {
				varTd.innerHTML = "<input type='text' class='editInput' id='"
						+ index + '_' + (i + 1) + "' />";
			}
		} else if (i == countCell - 1) {
			varTd.innerHTML = "<a href=javascript:del("
					+ rowCount
					+ ",'"
					+ id
					+ "') class='button' style='border:none;width:10px;background-color:#ffffff;left:0px;'><span class='cross icon'></span></a>";
		} else {
			varTd.innerHTML = "<input type='text' class='editInput' id='"
					+ index + '_' + (i + 1) + "'/>";
		}
	}
}

function del(rowIndex, id) {
	var styles = document.getElementById(id);
	styles.deleteRow(rowIndex);
}
