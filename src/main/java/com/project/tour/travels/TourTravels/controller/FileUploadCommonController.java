package com.project.tour.travels.TourTravels.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.exception.InvalidConfigurationException;
import com.project.tour.travels.TourTravels.rest.controller.FileUploadRestController;

@Controller
@RequestMapping("/ajaxfile")
public class FileUploadCommonController {

	private static final Logger logger = LoggerFactory.getLogger(FileUploadCommonController.class);
	private final FileUploadRestController fileUploadRestController;
	private final WebAppProperties props;

	private static final List<String> WHITELISTED_EXTENSIONS = Arrays.asList("jpeg", "jpg", "png", "pdf", "doc",
			"docx");

	@Autowired
	public FileUploadCommonController(FileUploadRestController fileUploadRestController, WebAppProperties props) {
		this.fileUploadRestController = fileUploadRestController;
		this.props = props;
	}

	@PostMapping("/fileupload")
	public @ResponseBody String fileupload(@RequestParam("files") MultipartFile multipartFile) throws IOException {
		// String fileName = multipartFile.getOriginalFilename();
		String fileName = FilenameUtils.getName(multipartFile.getOriginalFilename());
		logger.info("Uploading File {}", fileName);
		validateFile(fileName);
		logger.info("Validate File Complete");
		String uploadDirectory = props.getUploadedFilePath() + File.separator;
		logger.info("Upload Directory {}", uploadDirectory);
		String fileNameWithOutExt = FilenameUtils.removeExtension(fileName);
		logger.info("fileNameWithOutExt : {}", fileNameWithOutExt);
		String ext = FilenameUtils.getExtension(fileName);
		String revDateTime = getReverseDateTime(LocalDateTime.now());
		fileName = fileNameWithOutExt + "-" + revDateTime + "." + ext;
		logger.info("New Filename is : {}", fileName);
		String filePath = uploadDirectory + fileName;
		logger.info("New Filename with path : {}", filePath);
		File newFile = new File(uploadDirectory, fileName);
		FileUtils.writeByteArrayToFile(newFile, multipartFile.getBytes());
		logger.info("File Written to {}", newFile.getAbsolutePath());
		return filePath.replaceAll("^.*[\\/\\\\]", "");

	}

//	@PostMapping("/deletefile")
//	public @ResponseBody String deleteFile(@RequestParam("file") String fileName, HttpServletResponse response)
//			throws IOException {
//		String uploadDirectory = props.getCibUploadFolderPath() + File.separator;
//		String download = props.getCibImageFolderPath() + File.separator + "user";
//		File file = null;
//
//		String status = "";
//		try {
//			file = new File(uploadDirectory + "/" + fileName);
//			if (file.exists()) {
//				file.delete();
//
//				status = "new";
//
//			} else {
//
//				file = new File(download + "/" + fileName);
//				file.delete();
//				status = "edit";
//			}
//		} catch (Exception e) {
//			file = new File(download + "/" + fileName);
//			file.delete();
//			status = "edit";
//		}
//		return status;
//	}

//	@PostMapping("/download")
//	@ResponseBody
//	public String document(@Valid IdentityDTO dto, HttpServletResponse response) throws Exception {
//		ResponseEntity<byte[]> response1 = userMessageClientService.downloadDeatilAttachment(dto);
//		DocumentDTO documentDto = userMessageClientService.getDocDetail(dto.getId());
//		String fileName = FilenameUtils
//				.getName(documentDto.getPath().substring(documentDto.getPath().lastIndexOf("/") + 1));
//		byte[] content = response1.getBody();
//		fileClientService.downloadFile(fileName, content);
//		return fileName;
//	}

//	@PostMapping("/download/{file}")
//	public void docDownload(@PathVariable("file") String fileName, HttpServletResponse response) throws Exception {
//		Long ulpid = SecurityUtils.getCurrentUserLoginProfileId();
//		// getting file
//		String downloadDirectory = props.getCibDownloadFolderPath() + File.separator + ulpid;
//		File file = new File(downloadDirectory + "/" + fileName);
//		InputStream is = new FileInputStream(file);
//
//		// set file as attached data and copy file data to response output
//		// stream
//		fileName = URLEncoder.encode(fileName, "UTF-8");
//		fileName = fileName.replace("+", " ");
//		response.setCharacterEncoding("UTF-8");
//		response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName);
//		FileCopyUtils.copy(is, response.getOutputStream());
//		is.close();
//		// delete file on server file system
//		file.delete();
//		FileUtils.cleanDirectory(new File(downloadDirectory));
//		// close stream and return to view
//		response.flushBuffer();
//	}

	public void validateFile(String fileName) throws IOException {
		ValidateFileExtension(fileName);
		ValidateFileName(fileName);
	}

	public void ValidateFileExtension(String fileName) {
		if (!WHITELISTED_EXTENSIONS.contains(FilenameUtils.getExtension(fileName).toLowerCase())) {
			throw new InvalidConfigurationException(ErrorConstants.FILE_TYPE_INVALID_EXTENSION);
		}
	}

	public void ValidateFileName(String fileName) {
		if (FilenameUtils.getBaseName(fileName).isEmpty()) {
			throw new InvalidConfigurationException(ErrorConstants.FILE_TYPE_INVALID_NAME);
		}
	}


	public static String getReverseDateTime(LocalDateTime dateTime) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
		String formatDateTime = dateTime.format(formatter);
		return formatDateTime;
	}

}
