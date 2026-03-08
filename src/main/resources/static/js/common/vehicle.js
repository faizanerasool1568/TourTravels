let BASE_URL = "/vehicle";
let PROFILE_NEW_URL = BASE_URL + "/new";
let PROFILE_CREATE_URL = BASE_URL + "/create";
let PROFILE_GET_URL = BASE_URL + "/get";
let PROFILE_UPDATE_URL = BASE_URL + "/update";
let PROFILE_SEARCH_URL = BASE_URL + "/start";
let PROFILE_DELETE_URL = BASE_URL + "/delete";
let PROFILE_DOWNLOAD_URL = BASE_URL + "/download";

$(document).on("click", "#btnNotifNew", function(e) {
	 $("#airportTypeDiv").empty();
    $("#userType").val('');
	            postToCanvas(PROFILE_NEW_URL);
	});
	$(document).on("click", "#btnCancel", function(e) {
		postToCanvas(PROFILE_SEARCH_URL);
	});
	$(document).on("click", ".edit-admin-link", function(e) {
	    postToCanvasJson(PROFILE_GET_URL, {
		'id': $(this).data("id")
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
			data: $("#vehicleFilter").serialize(),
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
	
	
	 $(document).on("change", "#uploadTransferCopy", function(e) {
	  var fileName = e.target.files[0].name;
            $("#transferCopyfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadTransferCopy").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileupload"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#transferCopySuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#transferCopyFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
             $("#transferCopyfail").text(textStatus.responseText);
            $("#transferCopyfail").show();
            $("#transferCopySuccess").text("No File Choosen");
            $("#uploadTransferCopy").val("");
            }            
        });
    });
	
	
	
		 $(document).on("change", "#uploadInsuranceFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#insurancefail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadInsuranceFile").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileupload"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#insuranceSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#insuranceFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
             $("#insurancefail").text(textStatus.responseText);
            $("#insurancefail").show();
            $("#insuranceSuccess").text("No File Choosen");
            $("#uploadInsuranceFile").val("");
            }            
        });
    });
    
    	 $(document).on("change", "#uploadPucFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#pucfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadPucFile").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileupload"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#pucSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#pucFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
             $("#pucfail").text(textStatus.responseText);
            $("#pucfail").show();
            $("#pucSuccess").text("No File Choosen");
            $("#uploadPucFile").val("");
            }            
        });
    });
    	 $(document).on("change", "#uploadRoadTaxFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#roadTaxfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadRoadTaxFile").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileupload"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#roadTaxSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#roadTaxFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
             $("#roadTaxfail").text(textStatus.responseText);
            $("#roadTaxfail").show();
            $("#roadTaxSuccess").text("No File Choosen");
            $("#uploadRoadTaxFile").val("");
            }            
        });
    });
    	 $(document).on("change", "#uploadFitnessFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#fitnessfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadFitnessFile").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileupload"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#fitnessSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#fitnessFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
             $("#fitnessfail").text(textStatus.responseText);
            $("#fitnessfail").show();
            $("#fitnessSuccess").text("No File Choosen");
            $("#uploadFitnessFile").val("");
            }            
        });
    });
    	 $(document).on("change", "#uploadCngKitFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#cngKitfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadCngKitFile").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileupload"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#cngKitSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#cngKitFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
             $("#cngKitfail").text(textStatus.responseText);
            $("#cngKitfail").show();
            $("#cngKitSuccess").text("No File Choosen");
            $("#uploadCngKitFile").val("");
            }            
        });
    });
    	 $(document).on("change", "#uploadPermitFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#permitfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadPermitFile").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileupload"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#permitSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#permitFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
             $("#permitfail").text(textStatus.responseText);
            $("#permitfail").show();
            $("#permitSuccess").text("No File Choosen");
            $("#uploadPermitFile").val("");
            }            
        });
    });
    
    function getOptionsByReminder(){
    $("#comments_remind_date").empty();
	var userType = $("#reminder").val();
	$.ajax({
			type: 'POST',
			url: getURL(BASE_URL+"/getFragmentByReminderType"),
			data: {
				'code': userType
			},
			success: function(data) {
				showFragment($('#comments_remind_date'),data);
			}
	});
}

 function getOptionsByVehicleManufacturer(){
 var brandType = $("#brandType").val();
	$("#modelNumber").empty();
			$('#modelNumber').trigger("chosen:updated");
	if (brandType != '') {
		$.ajax({
			type: 'POST',
			url: getURL(BASE_URL+"/getFragmentByVehicleManufacturer"),
			data: {
				'id': brandType
			},
			success: function(data) {
				var defOption = "<option selected value =''>Select an Option</option>";
				$("#modelNumber").append(defOption);

				data.forEach(function(item, i) {
					var option = "<option value =" + item.id + ">" + item.description
						+ "</option>";
					$("#modelNumber").append(option);
				});
				$('#modelNumber').trigger("chosen:updated");
			}
		});
	} else {
		var defOption = "<option selected value =''>Select an Option</option>";
		$("#modelNumber").append(defOption);
		$('#modelNumber').trigger("chosen:updated");
	}
}