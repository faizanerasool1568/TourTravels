let ADMIN_BASE_URL = "/admin";
let ADMIN_PROFILE_NEW_URL = ADMIN_BASE_URL + "/new";
let ADMIN_PROFILE_CREATE_URL = ADMIN_BASE_URL + "/create";
let ADMIN_PROFILE_GET_URL = ADMIN_BASE_URL + "/get";
let ADMIN_PROFILE_UPDATE_URL = ADMIN_BASE_URL + "/update";
let ADMIN_PROFILE_SEARCH_URL = ADMIN_BASE_URL + "/start";
let ADMIN_PROFILE_DELETE_URL = ADMIN_BASE_URL + "/delete";
let ADMIN_PROFILE_DOWNLOAD_URL = ADMIN_BASE_URL + "/download";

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
					postToCanvas(ADMIN_PROFILE_SEARCH_URL);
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
	
	$(document).on("click", "#xlsx", function(e) {
		$.ajax({
			type: 'POST',
			url: getURL(ADMIN_PROFILE_DOWNLOAD_URL),
			data: $("#adminProfileFilter").serialize(),
			success: function(data) {
				if (data !== "") {
					postToCanvas("/ajaxfile" + '/download-file');
				}
				else {
					window.parent.toastr.error('No record available to download');
				}
			}
		});

	});
