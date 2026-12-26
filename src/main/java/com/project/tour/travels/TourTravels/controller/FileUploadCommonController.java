package com.project.tour.travels.TourTravels.controller;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.dto.CommonDTO;
import com.project.tour.travels.TourTravels.dto.DocumentResponseDTO;
import com.project.tour.travels.TourTravels.dto.ErrorConstants;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.exception.InvalidConfigurationException;
import com.project.tour.travels.TourTravels.rest.controller.FileUploadRestController;
import com.project.tour.travels.TourTravels.util.IntelUtil;

@Controller
@RequestMapping("/ajaxfile")
public class FileUploadCommonController {

	private static final Logger logger = LoggerFactory.getLogger(FileUploadCommonController.class);
	private final FileUploadRestController fileUploadRestController;
	private final WebAppProperties props;
	private @Autowired IntelUtil intelUtil;
	private @Autowired CloudStorageService cloudStorageService;
	private static final List<String> WHITELISTED_EXTENSIONS = Arrays.asList("jpeg", "jpg", "png", "pdf", "doc",
			"docx");
	@Autowired
	private Environment environment;
	private static final List<String> WHITELISTED_EXTENSIONS_VIDEO = Arrays.asList("mp4", "mov", "avi", "wmv", "avchd",
			"webm", "flv");

	@Autowired
	public FileUploadCommonController(FileUploadRestController fileUploadRestController, WebAppProperties props) {
		this.fileUploadRestController = fileUploadRestController;
		this.props = props;
	}

	@PostMapping("/fileupload")
	public @ResponseBody String fileupload(@RequestParam("files") MultipartFile multipartFile) throws IOException {
		String fileName = FilenameUtils.getName(multipartFile.getOriginalFilename());
		logger.info("Uploading File    teststtsttsts {}", fileName);
		validateFile(fileName);
		logger.info("Validate File Complete");
		logger.info("FileUploadCommonController : multipleFileupload in KB: props.getUploadFilesize(): {}",
				props.getUploadFilesize());
		logger.info("FileUploadCommonController : multipleFileupload : multipartFile.getSize(): {}",
				multipartFile.getSize());
		long fileSizeInKB = multipartFile.getSize() / 1024;
		logger.info("FileUploadCommonController : multipleFileupload : fileSizeInKB: {}", fileSizeInKB);
		if (fileSizeInKB > props.getUploadFilesize()) {
			throw new InvalidConfigurationException(
					"Invalid file Size : please upload max " + props.getUploadFilesize() / 1024 + " MB file");
		}
		String fileNameWithOutExt = FilenameUtils.removeExtension(fileName);
		logger.info("fileNameWithOutExt : {}", fileNameWithOutExt);
		String ext = FilenameUtils.getExtension(fileName);
		String revDateTime = getReverseDateTime(LocalDateTime.now());
		fileName = fileNameWithOutExt + "-" + revDateTime + "." + ext;
		logger.info("Active Spring Profiles: {}", Arrays.toString(environment.getActiveProfiles()));
		logger.info("New Filename is : {}", fileName);
		if (intelUtil.isProduction()) {
			return cloudStorageService.uploadFile(multipartFile,fileName);
		} else {
			String uploadDirectory = props.getUploadedFilePath() + File.separator;
			logger.info("Upload Directory {}", uploadDirectory);
			String filePath = uploadDirectory + fileName;
			logger.info("New Filename with path : {}", filePath);
			File newFile = new File(uploadDirectory, fileName);
			FileUtils.writeByteArrayToFile(newFile, multipartFile.getBytes());
			logger.info("File Written to {}", newFile.getAbsolutePath());
			return filePath.replaceAll("^.*[\\/\\\\]", "");
		}
	}

	@PostMapping("/fileuploadVideo")
	public @ResponseBody String fileuploadVideo(@RequestParam("files") MultipartFile multipartFile) throws IOException {
		// String fileName = multipartFile.getOriginalFilename();
		String fileName = FilenameUtils.getName(multipartFile.getOriginalFilename());
		logger.info("Uploading File f1   {}", fileName);
		validateVideoFile(fileName);
		logger.info("Validate File Complete");
		String uploadDirectory = props.getUploadedFilePath() + File.separator;
		logger.info("Upload Directory {}", uploadDirectory);
		logger.info("FileUploadCommonController : multipleFileupload in KB: props.getUploadFilesize(): {}",
				props.getUploadFilesize());
		logger.info("FileUploadCommonController : multipleFileupload : multipartFile.getSize(): {}",
				multipartFile.getSize());
		long fileSizeInKB = multipartFile.getSize() / 1024;
		logger.info("FileUploadCommonController : multipleFileupload : fileSizeInKB: {}", fileSizeInKB);
		if (fileSizeInKB > props.getUploadVideosize()) {
			throw new InvalidConfigurationException(
					"Invalid file Size : please upload max " + props.getUploadFilesize() / 1024 + " MB file");
		}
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

	@SuppressWarnings("unchecked")
	@PostMapping("/multiple/photoUpload")
	public String multipleFileupload(@RequestParam("files") List<MultipartFile> multipartFiles, Model model,
			HttpSession session) throws IOException {
		logger.info("-------FileUploadCommonController : multipleFileupload :ENTER----");
		Map<String, CommonDTO> fileNames = (LinkedHashMap<String, CommonDTO>) session.getAttribute("uploadedPhotolist");
		List<CommonDTO> commonDTOs = new ArrayList<CommonDTO>();
		if (null == fileNames) {
			fileNames = new LinkedHashMap<String, CommonDTO>();
		}
		int total = multipartFiles.size() + fileNames.size();
		logger.info("FileUploadCommonController : multipleFileupload : total: {}", total);
		logger.info("FileUploadCommonController : multipleFileupload : props.getMaxfileUpload(): {}",
				props.getMaxfileUpload());
		logger.info("FileUploadCommonController : multipleFileupload in KB: props.getUploadFilesize(): {}",
				props.getUploadFilesize());
		if (total > props.getMaxfileUpload()) {
			model.addAttribute("maxPhotoUpload", "you can upload max " + props.getMaxfileUpload() + " files");
		}
		if (null != multipartFiles && !multipartFiles.isEmpty() && total < props.getMaxfileUpload() + 1) {
			for (int i = 0; i < multipartFiles.size(); i++) {
				MultipartFile multipartFile = multipartFiles.get(i);
				CommonDTO dto = new CommonDTO();
				String errorMsg = new String();
				logger.info("FileUploadCommonController : multipleFileupload : multipartFile.getSize(): {}",
						multipartFile.getSize());
				long fileSizeInKB = multipartFile.getSize() / 1024;
				logger.info("FileUploadCommonController : multipleFileupload : fileSizeInKB: {}", fileSizeInKB);

				String extn = multipartFile.getOriginalFilename().split("\\.")[1];
				if (!("jpeg".equals(extn) || "jpg".equals(extn) || "png".equals(extn))) {
					errorMsg = "Invalid file format : please upload either jpeg or jpg or png file";
					dto.setAttribute1(errorMsg);
				} else if (fileSizeInKB > props.getUploadFilesize()) {
					errorMsg = "Invalid file Size : please upload max " + props.getUploadFilesize() / 1024 + " MB file";
					dto.setAttribute1(errorMsg);
				}
				dto.setAttribute2(multipartFile.getOriginalFilename());
				String fileName = null;
				if (StringUtils.isEmpty(errorMsg)) {
					String filePath = fileUpload(multipartFile);
					String[] file = filePath.split("/");
					fileName = file[file.length - 1];
				}
				dto.setAttribute3(fileName);
				if (StringUtils.isEmpty(errorMsg)) {
					fileNames.put(fileName, dto);
				} else {
					commonDTOs.add(dto);
				}

			}
		}
		model.addAttribute("commonDTOs", commonDTOs);
		model.addAttribute("uploadedPhotolist", fileNames);
		session.setAttribute("uploadedPhotolist", fileNames);
		logger.info("-------FileUploadCommonController : multipleFileupload :END----");
		return "module/common/photoUpload :: uploadedPhotoListDiv";
	}

	public String fileUpload(MultipartFile multipartFile) throws IOException {
		String fileName = FilenameUtils.getName(multipartFile.getOriginalFilename());
		logger.info("Uploading File    f   3333 {}", fileName);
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

	@SuppressWarnings("unchecked")
	@PostMapping("/deletePhoto")
	public String delete(@RequestParam("fileName") String fileName, Model model, HttpSession session)
			throws IOException {
		Map<String, CommonDTO> fileNames = (LinkedHashMap<String, CommonDTO>) session.getAttribute("uploadedPhotolist");
		fileNames.remove(fileName);
		model.addAttribute("uploadedPhotolist", fileNames);
		session.setAttribute("uploadedPhotolist", fileNames);
		return "module/common/photoUpload :: uploadedPhotoListDiv";
	}

	@PostMapping("/deleteAllPhoto")
	public String deleteAll(Model model, HttpSession session) throws IOException {
		session.removeAttribute("uploadedPhotolist");
		Map<String, CommonDTO> fileNames = new LinkedHashMap<String, CommonDTO>();
		model.addAttribute("uploadedPhotolist", fileNames);
		session.setAttribute("uploadedPhotolist", fileNames);
		return "module/common/photoUpload :: uploadedPhotoListDiv";
	}

	@PostMapping("/file-downloadPhoto")
	@ResponseBody
	public String documentDownload(@RequestParam("fileName") String fileName, Long id, HttpServletRequest request,
			HttpServletResponse response, HttpSession session) throws Exception {
		logger.info("-------FileUploadCommonController : documentDownload :ENTER----");
		logger.info("FileUploadCommonController : documentDownload :fileName : {}", fileName);
		logger.info("FileUploadCommonController : documentDownload :id : {}", id);
		String uploadDirectory = props.getUploadedFilePath() + File.separator;
		File file = new File(uploadDirectory + "/" + fileName);
		logger.info("FileUploadCommonController : documentDownload :file.exists() : {}", file.exists());
		byte[] content = null;
		try {
			if (file.exists()) {
				content = Files.readAllBytes(file.toPath());
			} else {
				if (null != id) {
					IdentityDTO dto = new IdentityDTO();
					dto.setId(id);
					DocumentResponseDTO documentResponseDTO = fileUploadRestController.download(dto);
					downloadFile(documentResponseDTO.getFileName(), documentResponseDTO.getContent(), request);
				}
			}
			if (null != content) {
				savefile(props, content, null, fileName);
			} else {
				return "error";
			}

		} catch (IOException ioe) {
			logger.info("FileUploadCommonController : documentDownloadAll : ioe : {}", ioe);
		}
		session.setAttribute("fileName", fileName);
		logger.info("-------FileUploadCommonController : documentDownload :END----");
		return fileName;
	}

	public void uploadFilesIntoLocal(List<CommonDTO> attachedPhotos, Model model, HttpSession session) {
		Map<String, CommonDTO> fileNames = new LinkedHashMap<String, CommonDTO>();
		for (CommonDTO commonDTO : attachedPhotos) {
			logger.info("------FileUploadCommonController : uploadFilesIntoLocal : Enter ---------------- ");
			logger.info("FileUploadCommonController : uploadFilesIntoLocal : fileName : {}", commonDTO.getAttribute3());
			String downloadDirectory = props.getDownloadedFilePath() + File.separator
					+ SecurityUtils.getCurrentUserLoginProfileId();
			String filePath = downloadDirectory + File.separator + commonDTO.getAttribute3();
			if (commonDTO.getContent().length != 0) {
				try {
					FileUtils.forceMkdir(new File(downloadDirectory));
					File serverFile = new File(filePath);
					if (!serverFile.exists()) {
						BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
						logger.info("FileUploadCommonController : uploadFilesIntoLocal : serverFile.exists() : {}",
								serverFile.exists());
						logger.info(
								"FileUploadCommonController : uploadFilesIntoLocal : serverFile.getAbsolutePath() : {}",
								serverFile.getAbsolutePath());
						stream.write(commonDTO.getContent());
						stream.close();
					} else {
						logger.info("File already exists, skipping upload: {}", serverFile.getAbsolutePath());
					}
					fileNames.put(commonDTO.getAttribute3(), commonDTO);
				} catch (IOException ioe) {
					logger.info("FileUploadCommonController : uploadFilesIntoLocal : ioe : {}", ioe);
				}
			}
			logger.info("------FileUploadCommonController : uploadFilesIntoLocal : End ---------------- ");
		}
		model.addAttribute("uploadedPhotolist", fileNames);
		session.setAttribute("uploadedPhotolist", fileNames);
	}

	@PostMapping("/download")
	@ResponseBody
	public String document(@Valid IdentityDTO dto, HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		DocumentResponseDTO documentResponseDTO = fileUploadRestController.download(dto);
		downloadFile(documentResponseDTO.getFileName(), documentResponseDTO.getContent(), request);
		return documentResponseDTO.getFileName();
	}

	public void downloadFile(String fileName, byte[] content, HttpServletRequest request) throws IOException {
		logger.info("------FileUploadCommonController : downloadFile : Enter ---------------- ");
		logger.info("FileUploadCommonController : downloadFile : fileName : {}", fileName);
		logger.info("FileUploadCommonController : downloadFile : content.length : {}", content.length);
		String downloadDirectory = props.getDownloadedFilePath() + File.separator
				+ SecurityUtils.getCurrentUserLoginProfileId();
		String filePath = downloadDirectory + File.separator + fileName;
		if (content.length != 0) {
			FileUtils.forceMkdir(new File(downloadDirectory));
			File serverFile = new File(filePath);
			BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
			logger.info("FileUploadCommonController : downloadFile : serverFile.exists() : {}", serverFile.exists());
			logger.info("FileUploadCommonController : downloadFile : serverFile.getAbsolutePath() : {}",
					serverFile.getAbsolutePath());
			stream.write(content);
			stream.close();
			if (fileName != null) {
				HttpSession session = request.getSession();
				session.setAttribute("fileName", fileName);
			}
		}
		logger.info("------FileUploadCommonController : downloadFile : End ---------------- ");
	}

	public void validateFile(String fileName) throws IOException {
		ValidateFileExtension(fileName);
		ValidateFileName(fileName);
	}

	public void validateVideoFile(String fileName) throws IOException {
		ValidateVideoFileExtension(fileName);
		ValidateFileName(fileName);
	}

	public void ValidateVideoFileExtension(String fileName) {
		if (!WHITELISTED_EXTENSIONS_VIDEO.contains(FilenameUtils.getExtension(fileName).toLowerCase())) {
			throw new InvalidConfigurationException(ErrorConstants.FILE_TYPE_INVALID_EXTENSION);
		}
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

	public static void savefile(WebAppProperties props, byte[] content, String format, String fileName)
			throws IOException {
		logger.info("***********************************************************************");
		logger.info("SaveFileToFolder : savefile : FileName {}", fileName);
		logger.info("************************************************************************");
		if (content.length != 0) {
			File dir = new File(
					props.getDownloadedFilePath() + File.separator + SecurityUtils.getCurrentUserLoginProfileId());
			// if director not present, create folder here
			if (!dir.exists())
				dir.mkdirs();

			File serverFile = null;
			if (StringUtils.isEmpty(format)) {
				serverFile = new File(dir + File.separator + fileName);
			} else {
				serverFile = new File(dir + File.separator + fileName + "." + format);
			}

			BufferedOutputStream stream = new BufferedOutputStream(new FileOutputStream(serverFile));
			stream.write(content);
			stream.close();
		}
	}

	@SuppressWarnings("unchecked")
	@PostMapping("/file-download-allPhoto")
	@ResponseBody
	public String documentDownloadAll(HttpSession session, HttpServletRequest request) {
		logger.info("-------FileUploadCommonController : documentDownloadAll :ENTER----");
		String zipFileName = new String();
		Map<String, CommonDTO> fileNames = (LinkedHashMap<String, CommonDTO>) session.getAttribute("uploadedPhotolist");
		try {
			for (String fileName : fileNames.keySet()) {
				String uploadDirectory = props.getUploadedFilePath() + File.separator;
				File file = new File(uploadDirectory + "/" + fileName);
				logger.info("FileUploadCommonController : documentDownloadAll :fileName : {}", fileName);
				logger.info("FileUploadCommonController : documentDownloadAll :file.exists() : {}", file.exists());
				byte[] content = null;
				if (file.exists()) {
					content = Files.readAllBytes(file.toPath());
				} else {
					logger.info(
							"FileUploadCommonController : documentDownloadAll :fileNames.get(fileName).getId() : {}",
							fileNames.get(fileName).getId());
					if (null != fileNames.get(fileName).getId()) {
						IdentityDTO dto = new IdentityDTO();
						dto.setId(fileNames.get(fileName).getId());
						DocumentResponseDTO documentResponseDTO = fileUploadRestController.download(dto);
						downloadFile(documentResponseDTO.getFileName(), documentResponseDTO.getContent(), request);
					}
				}
				if (null != content) {
					savefile(props, content, null, fileName);
				} else {
					return "error";
				}
			}
			String revDateTime = getReverseDateTime(LocalDateTime.now());
			zipFileName = SecurityUtils.getCurrentUser().getUsername() + "-" + revDateTime + ".zip";
			File dir = new File(
					props.getDownloadedFilePath() + File.separator + SecurityUtils.getCurrentUserLoginProfileId());
			if (!dir.exists())
				dir.mkdirs();
			String downloadDirectory = props.getDownloadedFilePath() + File.separator
					+ SecurityUtils.getCurrentUserLoginProfileId() + File.separator;
			String zipFile = downloadDirectory + zipFileName;
			// create byte buffer
			byte[] buffer = new byte[1024];

			FileOutputStream fos = new FileOutputStream(zipFile);

			ZipOutputStream zos = new ZipOutputStream(fos);

			for (String fileName : fileNames.keySet()) {

				File srcFile = new File(downloadDirectory + fileName);

				FileInputStream fis = new FileInputStream(srcFile);

				// begin writing a new ZIP entry, positions the stream to the start of the entry
				// data
				zos.putNextEntry(new ZipEntry(srcFile.getName()));

				int length;

				while ((length = fis.read(buffer)) > 0) {
					zos.write(buffer, 0, length);
				}

				zos.closeEntry();

				// close the InputStream
				fis.close();

			}

			// close the ZipOutputStream
			zos.close();

		} catch (IOException ioe) {
			logger.info("FileUploadCommonController : documentDownloadAll : ioe : {}", ioe);
			return "error";
		}
		session.setAttribute("fileName", zipFileName);
		logger.info("-------FileUploadCommonController : documentDownloadAll :END----");
		return zipFileName;
	}

}
