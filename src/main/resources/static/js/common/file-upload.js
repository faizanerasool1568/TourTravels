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
                 $("#aadharfail").text("Please upload with valid format");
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
            $("#panfail").text("Please upload with valid format");
            $("#panfail").show();
            $("#panSuccess").text("No File Choosen");
            $("#uploadPanFile").val("");
            }            
        });
    });
    
     $(document).on("change", "#uploadDlFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#dlfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadDlFile").get(0).files;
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
                    $("#dlSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#dlFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#dlfail").text("Please upload with valid format");
            $("#dlfail").show();
            $("#dlSuccess").text("No File Choosen");
            $("#uploadDlFile").val("");
            }            
        });
    });
    
     $(document).on("change", "#uploadbillFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#billfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadbillFile").get(0).files;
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
                    $("#billSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#billFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#billfail").text("Please upload with valid format");
            $("#billfail").show();
            $("#billSuccess").text("No File Choosen");
            $("#uploadbillFile").val("");
            }            
        });
    });
    
     $(document).on("change", "#uploadghumastaFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#ghumastafail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadghumastaFile").get(0).files;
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
                    $("#ghumastaSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#ghumastaFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#ghumastafail").text("Please upload with valid format");
            $("#ghumastafail").show();
            $("#ghumastaSuccess").text("No File Choosen");
            $("#uploadghumastaFile").val("");
            }            
        });
    });
    
     $(document).on("change", "#uploadAdvPayRecpFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#advPayRecpfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadAdvPayRecpFile").get(0).files;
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
                    $("#advPayRecpSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#advPayRecpFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#advPayRecpfail").text("Please upload with valid format");
            $("#advPayRecpfail").show();
            $("#advPayRecpSuccess").text("No File Choosen");
            $("#uploadAdvPayRecpFile").val("");
            }            
        });
    });
    
     $(document).on("change", "#uploadfullPayRecpFile", function(e) {
	  var fileName = e.target.files[0].name;
            $("#fullPayRecpfail").empty();
            var token = $("meta[name='_csrf']").attr("content");
            var files = $("#uploadfullPayRecpFile").get(0).files;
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
                    $("#fullPayRecpSuccess").text(fileName);
                    $("#ajaxError").empty();
                    $('#fullPayRecpFileName').val(data);
                },
                error: function(textStatus, errorThrown) {
            $("#fullPayRecpfail").text("Please upload with valid format");
            $("#fullPayRecpfail").show();
            $("#fullPayRecpSuccess").text("No File Choosen");
            $("#uploadfullPayRecpFile").val("");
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
            $("#otherfail").text("Please upload with valid format");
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