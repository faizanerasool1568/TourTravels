package com.project.tour.travels.TourTravels.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.domain.AirportTrip;
import com.project.tour.travels.TourTravels.domain.BuySellCar;
import com.project.tour.travels.TourTravels.domain.DocumentDetail;
import com.project.tour.travels.TourTravels.domain.OutstationTrip;
import com.project.tour.travels.TourTravels.domain.UserProfileInfo;
import com.project.tour.travels.TourTravels.domain.Vehicle;
import com.project.tour.travels.TourTravels.dto.AbstractDTO;
import com.project.tour.travels.TourTravels.dto.AirportRegisterVo;
import com.project.tour.travels.TourTravels.dto.CommonDTO;
import com.project.tour.travels.TourTravels.dto.DocumentResponseDTO;
import com.project.tour.travels.TourTravels.dto.IdentityDTO;
import com.project.tour.travels.TourTravels.dto.OutstationVo;
import com.project.tour.travels.TourTravels.dto.SellCarVo;
import com.project.tour.travels.TourTravels.dto.UsedCarVo;
import com.project.tour.travels.TourTravels.dto.VehicleVo;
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
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getDlFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getBillFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getOtherFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getGhumastaFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getAdvPayRecpFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getFullPayRecpFileName()).toLowerCase();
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

	public byte[] convertBytes(String fileName) throws IOException {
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
			dto.setAadharFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPanDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPanDocumentId().getId());
			dto.setPanDocumentId(detail.getId());
			dto.setPanFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getAdvPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAdvPayRecpDocumentId().getId());
			dto.setAdvPayRecpDocumentId(detail.getId());
			dto.setAdvPayRecpFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getFullPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getFullPayRecpDocumentId().getId());
			dto.setFullPayRecpDocumentId(detail.getId());
			dto.setFullPayRecpFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getOtherDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getOtherDocumentId().getId());
			dto.setOtherDocumentId(detail.getId());
			dto.setOtherFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getGhumastaDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getGhumastaDocumentId().getId());
			dto.setGhumastaDocumentId(detail.getId());
			dto.setGhumastaFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getBillDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getBillDocumentId().getId());
			dto.setBillDocumentId(detail.getId());
			dto.setBillFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getDlDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getDlDocumentId().getId());
			dto.setDlDocumentId(detail.getId());
			dto.setDlFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
	}

	public String convertDateToString(LocalDate result) {
		if (result != null) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
			return result.format(formatter);
		}
		return new String();
	}

	public String convertDateToStringFormat(LocalDate result) {
		if (result != null) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");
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
		response.setFileName(documentDetail.getFileName().split("-")[0] + "." + documentDetail.getDocumentExt());
		return response;
	}

	public void insertOrUpdateDocuments(VehicleVo vo, Vehicle info) {
		if (StringUtils.isNotBlank(vo.getInsuranceFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getInsuranceFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getInsuranceFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getInsuranceFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getInsuranceFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setInsuranceDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getPucFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPucFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPucFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPucFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPucFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPucDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getRoadTaxFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getRoadTaxFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getRoadTaxFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getRoadTaxFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getRoadTaxFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setRoadTaxDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getFitnessFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getFitnessFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getFitnessFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getFitnessFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getFitnessFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setFitnessDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getCngKitFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getCngKitFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getCngKitFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getCngKitFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getCngKitFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setCngKitDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getPermitFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPermitFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPermitFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPermitFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPermitFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPermitDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getAadharFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getAadharFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
		if (StringUtils.isNotBlank(vo.getTransferCopyFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getTransferCopyFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getTransferCopyFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getTransferCopyFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getTransferCopyFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setTransferCopyDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

	}

	public void setDocuments(Vehicle info, VehicleVo dto) {
		if (info.getInsuranceDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getInsuranceDocumentId().getId());
			dto.setInsuranceDocumentId(detail.getId());
			dto.setInsuranceFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPucDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPucDocumentId().getId());
			dto.setPucDocumentId(detail.getId());
			dto.setPucFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getFitnessDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getFitnessDocumentId().getId());
			dto.setFitnessDocumentId(detail.getId());
			dto.setFitnessFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getRoadTaxDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getRoadTaxDocumentId().getId());
			dto.setRoadTaxDocumentId(detail.getId());
			dto.setRoadTaxFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPermitDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPermitDocumentId().getId());
			dto.setPermitDocumentId(detail.getId());
			dto.setPermitFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getCngKitDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getCngKitDocumentId().getId());
			dto.setCngKitDocumentId(detail.getId());
			dto.setCngKitFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getAadharDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAadharDocumentId().getId());
			dto.setAadharDocumentId(detail.getId());
			dto.setAadharFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getTransferCopyDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getTransferCopyDocumentId().getId());
			dto.setTransferCopyDocumentId(detail.getId());
			dto.setTransferCopyFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
	}

	public void insertOrUpdateDocuments(AbstractDTO vo, OutstationTrip info) {
		if (StringUtils.isNotBlank(vo.getAdvPayRecpFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getAdvPayRecpFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAdvPayRecpFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getFullPayRecpFileName()).toLowerCase();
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

	public void setDocuments(OutstationTrip info, OutstationVo dto) {
		if (info.getAdvPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAdvPayRecpDocumentId().getId());
			dto.setAdvPayRecpDocumentId(detail.getId());
			dto.setAdvPayRecpFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getFullPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getFullPayRecpDocumentId().getId());
			dto.setFullPayRecpDocumentId(detail.getId());
			dto.setFullPayRecpFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
	}

	public void insertOrUpdateDocuments(AbstractDTO vo, AirportTrip info) {
		if (StringUtils.isNotBlank(vo.getAdvPayRecpFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getAdvPayRecpFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAdvPayRecpFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getFullPayRecpFileName()).toLowerCase();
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
		if (StringUtils.isNotBlank(vo.getAadharFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getAadharFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getPanFileName()).toLowerCase();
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

	}

	public void setDocuments(AirportTrip info, AirportRegisterVo dto) {
		if (info.getAdvPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAdvPayRecpDocumentId().getId());
			dto.setAdvPayRecpDocumentId(detail.getId());
			dto.setAdvPayRecpFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getFullPayRecpDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getFullPayRecpDocumentId().getId());
			dto.setFullPayRecpDocumentId(detail.getId());
			dto.setFullPayRecpFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getAadharDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAadharDocumentId().getId());
			dto.setAadharDocumentId(detail.getId());
			dto.setAadharFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPanDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPanDocumentId().getId());
			dto.setPanDocumentId(detail.getId());
			dto.setPanFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
	}

	public void insertOrUpdateDocuments(UsedCarVo vo, BuySellCar info) {
		if (StringUtils.isNotBlank(vo.getAadharFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getAadharFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
		if (StringUtils.isNotBlank(vo.getRcFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getRcFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getRcFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getRcFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getRcFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setRcDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getInsuranceFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getInsuranceFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getInsuranceFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getInsuranceFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getInsuranceFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setInsuranceDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getPucFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPucFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPucFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPucFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPucFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPucDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getSpeedGovernerFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getSpeedGovernerFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getSpeedGovernerFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getSpeedGovernerFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getSpeedGovernerFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setSpeedGovernerDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getPtFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPtFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPtFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPtFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPtFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPtDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getRoadTaxFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getRoadTaxFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getRoadTaxFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getRoadTaxFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getRoadTaxFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setRoadTaxDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getFitnessFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getFitnessFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getFitnessFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getFitnessFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getFitnessFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setFitnessDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getCustomerConsentFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getCustomerConsentFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getCustomerConsentFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getCustomerConsentFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getCustomerConsentFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setCustomerConsentDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getPermitFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPermitFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPermitFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPermitFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPermitFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPermitDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getCustomerPhotoFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getCustomerPhotoFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getCustomerPhotoFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getCustomerPhotoFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getCustomerPhotoFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setCustomerPhotoDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getMainPhotoFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getMainPhotoFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getMainPhotoFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getMainPhotoFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getMainPhotoFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setMainPhotoDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

	}

	public void setDocuments(BuySellCar info, UsedCarVo dto) {
		if (info.getAadharDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAadharDocumentId().getId());
			dto.setAadharDocumentId(detail.getId());
			dto.setAadharFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPanDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPanDocumentId().getId());
			dto.setPanDocumentId(detail.getId());
			dto.setPanFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getRcDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getRcDocumentId().getId());
			dto.setRcDocumentId(detail.getId());
			dto.setRcFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getInsuranceDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getInsuranceDocumentId().getId());
			dto.setInsuranceDocumentId(detail.getId());
			dto.setInsuranceFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPucDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPucDocumentId().getId());
			dto.setPucDocumentId(detail.getId());
			dto.setPucFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getFitnessDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getFitnessDocumentId().getId());
			dto.setFitnessDocumentId(detail.getId());
			dto.setFitnessFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getRoadTaxDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getRoadTaxDocumentId().getId());
			dto.setRoadTaxDocumentId(detail.getId());
			dto.setRoadTaxFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPermitDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPermitDocumentId().getId());
			dto.setPermitDocumentId(detail.getId());
			dto.setPermitFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}

		if (info.getSpeedGovernerDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getSpeedGovernerDocumentId().getId());
			dto.setSpeedGovernerDocumentId(detail.getId());
			dto.setSpeedGovernerFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPtDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPtDocumentId().getId());
			dto.setPtDocumentId(detail.getId());
			dto.setPtFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getCustomerConsentDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getCustomerConsentDocumentId().getId());
			dto.setCustomerConsentDocumentId(detail.getId());
			dto.setCustomerConsentFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getCustomerPhotoDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getCustomerPhotoDocumentId().getId());
			dto.setCustomerPhotoDocumentId(detail.getId());
			dto.setCustomerPhotoFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getMainPhotoDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getMainPhotoDocumentId().getId());
			dto.setMainPhotoDocumentId(detail.getId());
			dto.setMainPhotoFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getMainVideoDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getMainVideoDocumentId().getId());
			dto.setMainVideoDocumentId(detail.getId());
			dto.setMainVideoFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		List<DocumentDetail> details = DocumentDetailRepo.findByBuyCarServiceId(info.getId());
		for (DocumentDetail doc : details) {
			CommonDTO commonDTO = new CommonDTO();
			commonDTO.setAttribute3(doc.getFileName());
			commonDTO.setContent(doc.getFile());
			commonDTO.setId(doc.getId());
			dto.getAttachedPhotos().add(commonDTO);
		}
	}

	public void insertOrUpdateDocuments(SellCarVo vo, BuySellCar info) {
		if (StringUtils.isNotBlank(vo.getAadharFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getAadharFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
				String fileExtn = FilenameUtils.getExtension(vo.getAadharFileName()).toLowerCase();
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
		if (StringUtils.isNotBlank(vo.getRcFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getRcFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getRcFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getRcFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getRcFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setRcDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getInsuranceFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getInsuranceFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getInsuranceFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getInsuranceFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getInsuranceFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setInsuranceDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getPucFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPucFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPucFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPucFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPucFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPucDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getSpeedGovernerFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getSpeedGovernerFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getSpeedGovernerFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getSpeedGovernerFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getSpeedGovernerFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setSpeedGovernerDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getPtFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPtFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPtFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPtFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPtFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPtDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getRoadTaxFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getRoadTaxFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getRoadTaxFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getRoadTaxFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getRoadTaxFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setRoadTaxDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getFitnessFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getFitnessFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getFitnessFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getFitnessFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getFitnessFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setFitnessDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getCustomerConsentFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getCustomerConsentFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getCustomerConsentFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getCustomerConsentFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getCustomerConsentFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setCustomerConsentDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getPermitFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getPermitFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getPermitFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getPermitFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getPermitFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setPermitDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getCustomerPhotoFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getCustomerPhotoFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getCustomerPhotoFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getCustomerPhotoFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getCustomerPhotoFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setCustomerPhotoDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getMainPhotoFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getMainPhotoFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getMainPhotoFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getMainPhotoFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getMainPhotoFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setMainPhotoDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}
		if (StringUtils.isNotBlank(vo.getOtherFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getOtherFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getOtherFileName()).toLowerCase();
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

		if (StringUtils.isNotBlank(vo.getNocFileName())) {
			try {
				byte[] fileBytes = convertBytes(props.getUploadedFilePath() + File.separator + vo.getNocFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getNocFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getNocFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getNocFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setNocDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

		if (StringUtils.isNotBlank(vo.getTransferFileName())) {
			try {
				byte[] fileBytes = convertBytes(
						props.getUploadedFilePath() + File.separator + vo.getTransferFileName());
				String fileExtn = FilenameUtils.getExtension(vo.getTransferFileName()).toLowerCase();
				DocumentDetail documentDetail = new DocumentDetail();
				documentDetail.setDocumentExt(fileExtn);
				documentDetail.setCreatedBy(SecurityUtils.getCurrentUserLoginProfileId());
				documentDetail.setCreatedDate(LocalDateTime.now());
				documentDetail.setFile(fileBytes);
				documentDetail.setFileName(vo.getTransferFileName());
				documentDetail.setPath(props.getUploadedFilePath() + File.separator + vo.getTransferFileName());
				DocumentDetailRepo.save(documentDetail);
				info.setTransferDocumentId(documentDetail);
			} catch (IOException e) {
				e.printStackTrace();
				LOGGER.info("IOException occurred: {}", e.getMessage(), e);
			}
		}

	}

	public void setDocuments(BuySellCar info, SellCarVo dto) {
		if (info.getAadharDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getAadharDocumentId().getId());
			dto.setAadharDocumentId(detail.getId());
			dto.setAadharFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPanDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPanDocumentId().getId());
			dto.setPanDocumentId(detail.getId());
			dto.setPanFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getRcDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getRcDocumentId().getId());
			dto.setRcDocumentId(detail.getId());
			dto.setRcFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getInsuranceDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getInsuranceDocumentId().getId());
			dto.setInsuranceDocumentId(detail.getId());
			dto.setInsuranceFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPucDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPucDocumentId().getId());
			dto.setPucDocumentId(detail.getId());
			dto.setPucFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getFitnessDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getFitnessDocumentId().getId());
			dto.setFitnessDocumentId(detail.getId());
			dto.setFitnessFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getRoadTaxDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getRoadTaxDocumentId().getId());
			dto.setRoadTaxDocumentId(detail.getId());
			dto.setRoadTaxFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPermitDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPermitDocumentId().getId());
			dto.setPermitDocumentId(detail.getId());
			dto.setPermitFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}

		if (info.getSpeedGovernerDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getSpeedGovernerDocumentId().getId());
			dto.setSpeedGovernerDocumentId(detail.getId());
			dto.setSpeedGovernerFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getPtDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getPtDocumentId().getId());
			dto.setPtDocumentId(detail.getId());
			dto.setPtFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getCustomerConsentDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getCustomerConsentDocumentId().getId());
			dto.setCustomerConsentDocumentId(detail.getId());
			dto.setCustomerConsentFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getCustomerPhotoDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getCustomerPhotoDocumentId().getId());
			dto.setCustomerPhotoDocumentId(detail.getId());
			dto.setCustomerPhotoFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getMainPhotoDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getMainPhotoDocumentId().getId());
			dto.setMainPhotoDocumentId(detail.getId());
			dto.setMainPhotoFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getMainVideoDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getMainVideoDocumentId().getId());
			dto.setMainVideoDocumentId(detail.getId());
			dto.setMainVideoFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getOtherDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getOtherDocumentId().getId());
			dto.setOtherDocumentId(detail.getId());
			dto.setOtherFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getNocDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getNocDocumentId().getId());
			dto.setNocDocumentId(detail.getId());
			dto.setNocFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		if (info.getTransferDocumentId() != null) {
			DocumentDetail detail = DocumentDetailRepo.findOne(info.getTransferDocumentId().getId());
			dto.setTransferDocumentId(detail.getId());
			dto.setTransferFileName(detail.getFileName().split("-")[0] + "." + detail.getDocumentExt());
		}
		List<DocumentDetail> details = DocumentDetailRepo.findByBuyCarServiceId(info.getId());
		for (DocumentDetail doc : details) {
			CommonDTO commonDTO = new CommonDTO();
			commonDTO.setAttribute3(doc.getFileName());
			commonDTO.setContent(doc.getFile());
			commonDTO.setId(doc.getId());
			dto.getAttachedPhotos().add(commonDTO);
		}
	}

}