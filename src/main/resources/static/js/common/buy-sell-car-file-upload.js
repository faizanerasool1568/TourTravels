

 $(document).on("change", "#uploadAadharFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#aadharfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadAadharFile").get(0).files;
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
                    $("#aadharSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#aadharFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
                 $("#aadharfail").text(textStatus.responseText);
            $("#aadharfail").show();
            $("#aadharSuccess").text("No File Choosen");
            $("#uploadAadharFile").val("");
            }            
        });
    });
    
    $(document).on("change", "#uploadPanFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#panfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadPanFile").get(0).files;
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
                    $("#panSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#panFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#panfail").text(textStatus.responseText);
            $("#panfail").show();
            $("#panSuccess").text("No File Choosen");
            $("#uploadPanFile").val("");
            }            
        });
    });
    
     $(document).on("change", "#uploadRcFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#rcfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadRcFile").get(0).files;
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
                    $("#rcSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#rcFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#rcfail").text(textStatus.responseText);
            $("#rcfail").show();
            $("#rcSuccess").text("No File Choosen");
            $("#uploadRcFile").val("");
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
    
     $(document).on("change", "#uploadPtFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#ptfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadPtFile").get(0).files;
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
                    $("#ptSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#ptFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#ptfail").text(textStatus.responseText);
            $("#ptfail").show();
            $("#ptSuccess").text("No File Choosen");
            $("#uploadPtFile").val("");
            }            
        });
    });
    
     $(document).on("change", "#uploadSpeedGovernerFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#speedGovernerfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadSpeedGovernerFile").get(0).files;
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
                    $("#speedGovernerSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#speedGovernerFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#speedGovernerfail").text(textStatus.responseText);
            $("#speedGovernerfail").show();
            $("#speedGovernerSuccess").text("No File Choosen");
            $("#uploadSpeedGovernerFile").val("");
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
    
      $(document).on("change", "#uploadCustomerConsentFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#customerConsentfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadCustomerConsentFile").get(0).files;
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
                    $("#customerConsentSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#customerConsentFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#customerConsentfail").text(textStatus.responseText);
            $("#customerConsentfail").show();
            $("#customerConsentSuccess").text("No File Choosen");
            $("#uploadCustomerConsentFile").val("");
            }            
        });
    });
    
       $(document).on("change", "#uploadCustomerPhotoFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#customerPhotofail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadCustomerPhotoFile").get(0).files;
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
                    $("#customerPhotoSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#customerPhotoFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#customerPhotofail").text(textStatus.responseText);
            $("#customerPhotofail").show();
            $("#customerPhotoSuccess").text("No File Choosen");
            $("#uploadCustomerPhotoFile").val("");
            }            
        });
    });
    
       $(document).on("change", "#uploadMainPhotoFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#mainPhotofail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadMainPhotoFile").get(0).files;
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
                    $("#mainPhotoSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#mainPhotoFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#mainPhotofail").text(textStatus.responseText);
            $("#mainPhotofail").show();
            $("#mainPhotoSuccess").text("No File Choosen");
            $("#uploadMainPhotoFile").val("");
            }            
        });
    });
    
       $(document).on("change", "#uploadMainVideoFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#mainVideofail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadMainVideoFile").get(0).files;
            var fileData = new FormData();
            for (var i = 0; i < files.length; i++) {
                fileData.append("files", files[i]);
            }
            $.ajax({
                type: "POST",
                url: getURL("/ajaxfile/fileuploadVideo"),
                contentType: false, // Not to set any content header
                processData: false, // Not to process data
                data: fileData,
                headers: {
                    "X-CSRF-TOKEN": token
                },
                success: function(data) {
                    $("#mainVideoSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#mainVideoFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#mainVideofail").text(textStatus.responseText);
            $("#mainVideofail").show();
            $("#mainVideoSuccess").text("No File Choosen");
            $("#uploadMainVideoFile").val("");
            }            
        });
    });
      $(document).on("change", "#uploadTransferFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#transferfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadTransferFile").get(0).files;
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
                    $("#transferSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#transferFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#transferfail").text(textStatus.responseText);
            $("#transferfail").show();
            $("#transferSuccess").text("No File Choosen");
            $("#uploadTransferFile").val("");
            }            
        });
    });
      $(document).on("change", "#uploadNocFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#nocfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadNocFile").get(0).files;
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
                    $("#nocSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#nocFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#nocfail").text(textStatus.responseText);
            $("#nocfail").show();
            $("#nocSuccess").text("No File Choosen");
            $("#uploadNocFile").val("");
            }            
        });
    });
    
          $(document).on("change", "#uploadOtherFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#otherfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadOtherFile").get(0).files;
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
                    $("#otherSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#otherFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#otherfail").text(textStatus.responseText);
            $("#otherfail").show();
            $("#otherSuccess").text("No File Choosen");
            $("#uploadOtherFile").val("");
            }            
        });
    });
    
    $(document).on("click",".downloadDoc",function(e) {
		var detailId = $(this).attr('data-id');
				$.ajax({
						type : 'POST',
						url : getURL("/ajaxfile/download"),
						data : {'id' : detailId },
						success : function(data) {
							if (data !== "") { postToCanvas("/ajaxfile" + '/download-file');  }
				else {
					window.parent.toastr.error('No record available to download');
				}
                              }
					});
	});
	
	
	$(document).on("change", "#multiplePhotoUpload", function(e) {
        var token = $("meta[name='_csrf']").attr("content");
        var files = $("#multiplePhotoUpload").get(0).files;
        var fileData = new FormData();
        for (var i = 0; i < files.length; i++) {
            fileData.append("files", files[i]);
        }
        $.ajax({
            type: "POST",
            url: getURL("/ajaxfile/multiple/photoUpload"),
            contentType: false, // Not to set any content header
            processData: false, // Not to process data
            data: fileData,
            headers: {
                "X-CSRF-TOKEN": token
            },
            success: function(data) {
                showFragment($("#uploadedPhotoListDiv"), data);
            }
        });

    });


    $(document).on('click', ".deletePhoto", function(e) {
        var fileName = $(this).attr("fileName");
        $.ajax({
            type: "POST",
            url: getURL("/ajaxfile/deletePhoto"),
            data: {
                'fileName': fileName
            },
            success: function(data) {
                showFragment($("#uploadedPhotoListDiv"), data);
            }

        });
    });

    $(document).on('click', ".deleteAllPhoto", function(e) {
        $.ajax({
            type: "POST",
            url: getURL("/ajaxfile/deleteAllPhoto"),
            success: function(data) {
                showFragment($("#uploadedPhotoListDiv"), data);
            }

        });
    });
    
    $(document).on('click', ".downloadPhoto", function(e) {
        var fileName = $(this).attr("fileName");
        var id = $(this).attr("id");
        $.ajax({
            type: "POST",
            url: getURL("/ajaxfile/file-downloadPhoto"),
            data: {
                'fileName': fileName,
                'id': id
            },
            success: function(data) {
             if (data !== "") { postToCanvas("/ajaxfile" + '/download-file');  }
				else {
					window.parent.toastr.error('No record available to download');
				}
            }

        });
    });

    $(document).on('click', ".downloadAllPhoto", function(e) {
        $.ajax({
            type: "POST",
            url: getURL("/ajaxfile/file-download-allPhoto"),
            success: function(data) {
              if (data !== "") { postToCanvas("/ajaxfile" + '/download-file');  }
				else {
					window.parent.toastr.error('No record available to download');
				}
            }

        });
    });