package com.project.tour.travels.TourTravels.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.domain.DocumentDetail;
import com.project.tour.travels.TourTravels.domain.UserProfileInfo;
import com.project.tour.travels.TourTravels.dto.AbstractDTO;
import com.project.tour.travels.TourTravels.dto.DocumentResponseDTO;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.repo.DocumentDetailRepository;

@Service
public class HelperService {

	private static final Logger LOGGER = LoggerFactory.getLogger(HelperService.class);
	@Autowired
	private DocumentDetailRepository DocumentDetailRepo;
	@Autowired
	private WebAppProperties props;

	public void insertOrUpdateDocuments(AbstractDTO vo, UserProfileInfo info) {
		if (StringUtils.isNotBlank(vo.getAadharFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getAadharFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getAadharFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getAadharFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setAadharDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getPanFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPanFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPanFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPanFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPanDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getDlFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getDlFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getDlFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getDlFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getDlFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setDlDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getBillFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getBillFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getBillFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getBillFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getBillFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setBillDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getOtherFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getOtherFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getOtherFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getOtherFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getOtherFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setOtherDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getGhumastaFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getGhumastaFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getGhumastaFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getGhumastaFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getGhumastaFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setGhumastaDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getAdvPayRecpFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getAdvPayRecpFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAdvPayRecpFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getAdvPayRecpFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getAdvPayRecpFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setAdvPayRecpDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getFullPayRecpFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getFullPayRecpFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getFullPayRecpFileName()).toUpperCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getFullPayRecpFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getFullPayRecpFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setFullPayRecpDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

	}

	public static byte[] convertBytes(String fileName) throws IOException {
		InputStream is = new FileInputStream(fileName);
		// convert the file into byte array
		byte[] fileBytes = IOUtils.toByteArray(is);
		is.close();
		return fileBytes;
	}

	public void setDocuments(UserProfileInfo info, AbstractDTO dto) {
		if (info.getAadharDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAadharDocumentId().getId());
			dto.setAadharDocumentId(detail.getId());
			dto.setAadharFileName(detail.getFileName().split("-")[0]);
		}
		if (info.getPanDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPanDocumentId().getId());
			dto.setPanDocumentId(detail.getId());
			dto.setPanFileName(detail.getFileName().split("-")[0]);
		}
		if (info.getAdvPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAdvPayRecpDocumentId().getId());
			dto.setAdvPayRecpDocumentId(detail.getId());
			dto.setAdvPayRecpFileName(detail.getFileName().split("-")[0]);
		}
		if (info.getFullPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getFullPayRecpDocumentId().getId());
			dto.setFullPayRecpDocumentId(detail.getId());
			dto.setFullPayRecpFileName(detail.getFileName().split("-")[0]);
		}
		if (info.getOtherDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getOtherDocumentId().getId());
			dto.setOtherDocumentId(detail.getId());
			dto.setOtherFileName(detail.getFileName().split("-")[0]);
		}
		if (info.getGhumastaDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getGhumastaDocumentId().getId());
			dto.setGhumastaDocumentId(detail.getId());
			dto.setGhumastaFileName(detail.getFileName().split("-")[0]);
		}
		if (info.getBillDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getBillDocumentId().getId());
			dto.setBillDocumentId(detail.getId());
			dto.setBillFileName(detail.getFileName().split("-")[0]);
		}
		if (info.getDlDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getDlDocumentId().getId());
			dto.setDlDocumentId(detail.getId());
			dto.setDlFileName(detail.getFileName().split("-")[0]);
		}
	}

	public String convertDateToString(LocalDate result) {
		if (result != null) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			return result.format(formatter);
		}
		return new String();
	}

	public String getCurrentDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String formatDateTime = LocalDate.now().format(formatter);
		return formatDateTime;
	}

	public DocumentResponseDTO downloadDeatilAttachment(IdentityDTO dto) throws IOException {
		DocumentResponseDTO response = new DocumentResponseDTO();
		DocumentDetail documentDetail = DocumentDetailRepo.findOne(dto.getId());
		byte[] fileBytes = documentDetail.getFile();
		response.setContent(fileBytes);
		response.setFileName(documentDetail.getFileName().split("-")[0]);
		return response;
	}
}