package com.project.tour.travels.TourTravels.controller;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.dto.DocumentResponseDTO;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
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

	@PostMapping("/download")
	@ResponseBody
	public String document(@Valid IdentityDTO dto, HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		DocumentResponseDTO documentResponseDTO = fileUploadRestController.download(dto);
		downloadFile(documentResponseDTO.getFileName(), documentResponseDTO.getContent(), request);
		return documentResponseDTO.getFileName();
	}

	public void downloadFile(String fileName, byte[] content, HttpServletRequest request) throws IOException {
		logger.info("------FileHandlerClientService : downloadFile : Enter ---------------- ");
		logger.info("FileHandlerClientService : downloadFile : fileName : {}", fileName);
		logger.info("FileHandlerClientService : downloadFile : content.length : {}", content.length);
		String downloadDirectory = props.getDownloadedFilePath() + File.separator
				+ SecurityUtils.getCurrentUserLoginProfileId();
		String filePath = downloadDirectory + File.separator + fileName;
		if (content.length != 0) {
			FileUtils.forceMkdir(new File(downloadDirectory));
			File serverFile = new File(filePath);
			BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
			logger.info("FileHandlerClientService : downloadFile : serverFile.exists() : {}", serverFile.exists());
			logger.info("FileHandlerClientService : downloadFile : serverFile.getAbsolutePath() : {}",
					serverFile.getAbsolutePath());
			stream.write(content);
			stream.close();
			if (fileName != null) {
				HttpSession session = request.getSession();
				session.setAttribute("fileName", fileName);
			}
		}
		logger.info("------FileHandlerClientService : downloadFile : End ---------------- ");
	}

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

	@PostMapping("/download-file")
	public void reportDownload(HttpServletRequest request, HttpServletResponse response) throws Exception {
		HttpSession session = request.getSession();
		String name = (String) session.getAttribute("fileName");
		String extension = name.split("\\.")[1];
		session.removeAttribute("fileName");
		// getting file
		File file = new File(props.getDownloadedFilePath() + File.separator
				+ SecurityUtils.getCurrentUserLoginProfileId() + File.separator + name);
		InputStream is = new FileInputStream(file);
		if (extension.equals("pdf"))
			response.setContentType("application/pdf");
		if (extension.equals("xlsx"))
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

		response.setHeader("Content-Disposition", "attachment; filename=\"" + name);
		FileCopyUtils.copy(is, response.getOutputStream());
		is.close();
		// delete file on server file system
		file.delete();
		// close stream and return to view
		response.flushBuffer();
	}

}
