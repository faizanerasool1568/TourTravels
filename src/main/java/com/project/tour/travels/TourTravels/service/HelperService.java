package com.project.tour.travels.TourTravels.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;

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
import com.project.tour.travels.TourTravels.dto.AdminProfileVo;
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getAadharFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setAadharId(documentDetail);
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPanFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPanId(documentDetail);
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getDlFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setDlId(documentDetail);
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getBillFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setBillId(documentDetail);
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getOtherFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setOtherFileId(documentDetail);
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getGhumastaFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setGhumastaId(documentDetail);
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getAdvPayRecpFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setAdvAmtFileId(documentDetail);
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
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getFullPayRecpFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setFullAmtFileId(documentDetail);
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

}