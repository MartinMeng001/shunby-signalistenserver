$(function() {
	$('.left .item').draggable( {
		revert : true,
		proxy : 'clone'
	});
	$('.right td.drop').droppable( {
		onDragEnter : function() {
			$(this).addClass('over');
		},
		onDragLeave : function() {
			$(this).removeClass('over');
		},
		onDrop : function(e, source) {
			$(this).removeClass('over');
			if ($(source).hasClass('assigned')) {
				$(this).append(source);
			} else {
				var c = $(source).clone().addClass('assigned');
				$(this).empty().append(c);
				c.draggable( {
					revert : true
				});
			}
		}
	});

	$('.left1 .item').draggable( {
		revert : true,
		proxy : 'clone'
	});
	$('.right1 td.drop1').droppable( {
		onDragEnter : function() {
			$(this).addClass('over1');
		},
		onDragLeave : function() {
			$(this).removeClass('over1');
		},
		onDrop : function(e, source) {
			$(this).removeClass('over1');
			if ($(source).hasClass('assigned')) {
				$(this).append(source);
			} else {
				var c = $(source).clone().addClass('assigned');
				$(this).empty().append(c);
				c.draggable( {
					revert : true
				});
			}
		}
	});
});
