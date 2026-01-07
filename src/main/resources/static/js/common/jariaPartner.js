let BASE_URL = "/jariaPartner";
let PROFILE_NEW_URL = BASE_URL + "/new";
let PROFILE_CREATE_URL = BASE_URL + "/create";
let PROFILE_GET_URL = BASE_URL + "/get";
let PROFILE_UPDATE_URL = BASE_URL + "/update";
let PROFILE_SEARCH_URL = BASE_URL + "/start";
let PROFILE_DELETE_URL = BASE_URL + "/delete";
let PROFILE_DOWNLOAD_URL = BASE_URL + "/download";

$(document).on("click", "#btnNotifNew", function(e) {
	     $("#edit").empty();
		$.ajax({
			type: 'POST',
			url: getURL(PROFILE_NEW_URL),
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
				url: getURL(PROFILE_CREATE_URL),
				data: $("#frmCreate").serialize(),
				dataType: 'json',
				success: function(data) {
					postToCanvas(PROFILE_SEARCH_URL);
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
				url: getURL(PROFILE_GET_URL),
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
				url: getURL(PROFILE_UPDATE_URL),
				data: $("#frmUpdate").serialize(),
				dataType: 'json',
				success: function(data) {
					postToCanvas(PROFILE_SEARCH_URL);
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
							url: getURL(PROFILE_DELETE_URL),
							data: { 'id': id },
							success: function(data) {
								postToCanvas(PROFILE_SEARCH_URL);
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
			url: getURL(PROFILE_DOWNLOAD_URL),
			data: $("#jariaPartnerFilter").serialize(),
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
	$(document).on("change", "#same-address", function(e) {
		if ($(this).is(':checked')) {
		   $('#permanentRoomNumber').val($('#roomNumber').val());
		   $('#permanentNagar').val($('#nagar').val());
		   $('#permanentPinCode').val($('#pinCode').val());
		   $('#permanentStreet').val($('#street').val());
		   $('#permanentNearBy').val($('#nearBy').val());
        } else {
           $('#permanentRoomNumber').val('');
		   $('#permanentNagar').val('');
		   $('#permanentPinCode').val('');
		   $('#permanentStreet').val('');
		   $('#permanentNearBy').val('');
        }
	});
	
	