let ADMIN_BASE_URL = "/admin";
let ADMIN_PROFILE_NEW_URL = ADMIN_BASE_URL + "/new";
let ADMIN_PROFILE_CREATE_URL = ADMIN_BASE_URL + "/create";
let ADMIN_PROFILE_GET_URL = ADMIN_BASE_URL + "/get";
let ADMIN_PROFILE_UPDATE_URL = ADMIN_BASE_URL + "/update";
let ADMIN_PROFILE_SEARCH_URL = ADMIN_BASE_URL + "/start";
let ADMIN_PROFILE_DELETE_URL = ADMIN_BASE_URL + "/delete";
let ADMIN_PROFILE_DOWNLOAD_URL = ADMIN_BASE_URL + "/download";

$(document).on("click", "#btnNotifNew", function(e) {
        postToCanvas(ADMIN_PROFILE_NEW_URL);
	});
	$(document).on("click", "#btnCancel", function(e) {
		postToCanvas(ADMIN_PROFILE_SEARCH_URL);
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
	postToCanvasJson(ADMIN_PROFILE_GET_URL, {
		'id': $(this).data("id")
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
			content: 'Are you sure, Do you want to delete this record ?',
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
	
$(document).on("change", "#services", function(evt, params) {
	var $s = $(this);
	if (params.selected && params.selected == "0") {
		// disable the select
		$('.service2-options').prop('selected', false);
		$('#pService').prop('selected', true);
		$s.children('.service2-options').not(':selected').each(function() {
			$(this).attr('disabled', 'disabled');
		});
	}
	else if (params.deselected && params.deselected == "0") {
		// enable back
		$s.children('.service2-options').each(function() {
			$(this).removeAttr('disabled');
		});
	}
	// force chosen update
	$('.chosen-select').trigger('chosen:updated');
});
