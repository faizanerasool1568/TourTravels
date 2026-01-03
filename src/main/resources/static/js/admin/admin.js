let ADMIN_BASE_URL = "/admin";
let ADMIN_PROFILE_NEW_URL = ADMIN_BASE_URL + "/new";
let ADMIN_PROFILE_CREATE_URL = ADMIN_BASE_URL + "/create";
let ADMIN_PROFILE_GET_URL = ADMIN_BASE_URL + "/get";
let ADMIN_PROFILE_UPDATE_URL = ADMIN_BASE_URL + "/update";
let ADMIN_PROFILE_SEARCH_URL = ADMIN_BASE_URL + "/start";
let ADMIN_PROFILE_DELETE_URL = ADMIN_BASE_URL + "/delete";

$(document).on("click", "#btnNotifNew", function(e) {
	     $("#edit").empty();
		$.ajax({
			type: 'POST',
			url: getURL(ADMIN_PROFILE_NEW_URL),
			processData: false,
			contentType: false,
			success: function(data) {
				showModal($('#myModal'), data);
				getFocused($("#myModal"));
				$('.chosen-select').trigger('chosen:updated');
			}
		});
	});
	
	$(document).on("click", "#btnCreate", function(e) {
		
			$.ajax({
				type: 'POST',
				url: getURL(ADMIN_PROFILE_CREATE_URL),
				data: $("#frmCreate").serialize(),
				dataType: 'json',
				success: function(data) {
					postToCanvas(NOTIFICATION_SEARCH_URL);
					recordCreatedEvent();
				}
			});
		
	});
	
	$(document).on("click", ".edit-admin-link", function(e) {
	     $("#myModal").empty(); 
	     $('#edit').html("");
		var id = $(this).data("id");
			$.ajax({
				type: 'POST',
				url: getURL(ADMIN_PROFILE_GET_URL),
				data: { 'id': id },
				success: function(data) {
					showModal($("#edit"), data);
					getFocused($("#edit"));
				}
			});
	});
	
	$(document).on("click", "#btnUpdate", function(e) {
		if ($("#frmUpdate").checkValidity()) {
			$.ajax({
				type: 'POST',
				url: getURL(ADMIN_PROFILE_UPDATE_URL),
				data: $("#frmUpdate").serialize(),
				dataType: 'json',
				success: function(data) {
					postToCanvas(ADMIN_PROFILE_SEARCH_URL);
					recordUpdatedEvent();
				}
				
			});
		}
	});
	$(document).ready(function() {
	$(document).on("click", "#btnDelete", function(event) {
		$('#btnDelete').addClass('disabled');
		var id = $(this).data("id");
		$.confirm({
			title: 'Delete Confirmation',
			content: 'Are you Sure?',
			rtl: false,
			type: 'red',
			escapeKey: 'No',
			backgroundDismiss: true,
			typeAnimated: true,
			buttons: {
				Yes: {
					text: 'Yes',
					btnClass: 'btn-red',
					action: function() {
						$.ajax({
							type: 'POST',
							url: getURL(ADMIN_PROFILE_DELETE_URL),
							data: { 'id': id },
							success: function(data) {
								postToCanvas(ADMIN_PROFILE_SEARCH_URL);
								recordDeleted();
							},
							error: function(jqXHR, errorThrown) {
								$('#btnDelete').removeClass('disabled');
							}
						});
					}
				},
				No: function() {
					$('#btnDelete').removeClass('disabled');
				}
			}
		});
	});
	});
	
	
	
	
	/*
$(document).ready(function() {
	
		
	});

	$(document).on("click", "#pdf,#xlsx", function(e) {
		var format = this.id;
		$.ajax({
			type: 'POST',
			url: getURL(PUSH_NOTIFICATION_BASE_URL + "/download-statement"),
			data: $("#notificationFilter").serialize(),
			beforeSend: function(xhr) {
				this.data += '&' + $.param({
					"format": format
				});
			},
			success: function(data) {
				if (data !== "") {
					postToCanvas(PUSH_NOTIFICATION_BASE_URL + '/download-file');
				}
				else {
					//var ierror = $('#ierror').val();
					window.parent.toastr.error('No record available to download');
				}
			}
		});

	});

	
 $(document)
			.on(
					"click",
					".downloadDoc",
					function(e) {
						var detailId = $(this).attr(
								'data-id');
						$.ajax({
									type : 'POST',
									url : getURL("/ajaxfile/download"),
									data : {
										'id' : detailId
									},
									success : function(data) {
									var file = data
												.substring(0,data
														.lastIndexOf("."));
									var format = data
												.substring(data
														.lastIndexOf(".") + 1);
										postToCanvas('ajaxfile/downloadDoc/'
												+ file+'/'+format
												);
                                    }
								});
					});



	
    $(document).on('click', ".deleteDocument", function(e) {
        var fileName = $(this).attr("fileName");
        $.ajax({
            type: "POST",
            url: getURL("/ajaxfile/delete"),
            data: {
                'fileName': fileName
            },
            success: function(data) {
                showFragment($("#uploadedListDiv"), data);
            }

        });
    });
  

    $(document).on('click', ".downloadDocument", function(e) {
        var fileName = $(this).attr("fileName");
        var id = $(this).attr("id");
        $.ajax({
            type: "POST",
            url: getURL("/ajaxfile/file-download"),
            data: {
                'fileName': fileName,
                'id': id
            },
            success: function(data) {
              if("error"!=data)
                postToCanvas('/report-statement/download');
              else
				window.parent.toastr.error('No record available to download');
            }

        });
    });


*/


