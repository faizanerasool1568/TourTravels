package com.project.tour.travels.TourTravels.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;
import org.springframework.web.multipart.MultipartFile;

public class VehicleVo extends AbstractDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8694186944446538174L;
	private CodeAndDescriptionDTO vehicleType;
	private String vehicleTypeValue;

	private String mobileNumber;
	private String vehicleNumber;
	private CodeAndDescriptionDTO month;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate registrationDate;

	private CodeAndDescriptionDTO numberOfOwner;
	private String sellerName;
	private String vehiclePrice;
	private CodeAndDescriptionDTO insuranceProvider;
	private String modelNumber;
	private String chesisNumber;

	private CodeAndDescriptionDTO year;
	private CodeAndDescriptionDTO brandType;
	private CodeAndDescriptionDTO ownership;
	private CodeAndDescriptionDTO paymentType;
	private CodeAndDescriptionDTO insuranceType;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate insuranceStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate insuranceEndDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate pucStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate pucEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate roadTaxStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate roadTaxEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate fitnessStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate fitnessEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate cngKitStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate cngKitEndDate;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate permitStartDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate permitEndDate;

	private String insuranceFileName;
	private MultipartFile insuranceUploadFile;
	private Long insuranceDocumentId;

	private String pucFileName;
	private MultipartFile pucUploadFile;
	private Long pucDocumentId;

	private String roadTaxFileName;
	private MultipartFile roadTaxUploadFile;
	private Long roadTaxDocumentId;

	private String fitnessFileName;
	private MultipartFile fitnessUploadFile;
	private Long fitnessDocumentId;

	private String cngKitFileName;
	private MultipartFile cngKitUploadFile;
	private Long cngKitDocumentId;

	private String permitFileName;
	private MultipartFile permitUploadFile;
	private Long permitDocumentId;

	private String comments;
	private String status;

	private String transferCopyFileName;
	private MultipartFile transferCopyUploadFile;
	private Long transferCopyDocumentId;

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public CodeAndDescriptionDTO getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(CodeAndDescriptionDTO vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public CodeAndDescriptionDTO getMonth() {
		return month;
	}

	public void setMonth(CodeAndDescriptionDTO month) {
		this.month = month;
	}

	public LocalDate getRegistrationDate() {
		return registrationDate;
	}

	public String getVehicleTypeValue() {
		return vehicleTypeValue;
	}

	public void setVehicleTypeValue(String vehicleTypeValue) {
		this.vehicleTypeValue = vehicleTypeValue;
	}

	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}

	public CodeAndDescriptionDTO getNumberOfOwner() {
		return numberOfOwner;
	}

	public void setNumberOfOwner(CodeAndDescriptionDTO numberOfOwner) {
		this.numberOfOwner = numberOfOwner;
	}

	public String getSellerName() {
		return sellerName;
	}

	public void setSellerName(String sellerName) {
		this.sellerName = sellerName;
	}

	public String getVehiclePrice() {
		return vehiclePrice;
	}

	public void setVehiclePrice(String vehiclePrice) {
		this.vehiclePrice = vehiclePrice;
	}

	public CodeAndDescriptionDTO getInsuranceProvider() {
		return insuranceProvider;
	}

	public void setInsuranceProvider(CodeAndDescriptionDTO insuranceProvider) {
		this.insuranceProvider = insuranceProvider;
	}

	public String getModelNumber() {
		return modelNumber;
	}

	public void setModelNumber(String modelNumber) {
		this.modelNumber = modelNumber;
	}

	public String getChesisNumber() {
		return chesisNumber;
	}

	public void setChesisNumber(String chesisNumber) {
		this.chesisNumber = chesisNumber;
	}

	public CodeAndDescriptionDTO getYear() {
		return year;
	}

	public void setYear(CodeAndDescriptionDTO year) {
		this.year = year;
	}

	public CodeAndDescriptionDTO getBrandType() {
		return brandType;
	}

	public void setBrandType(CodeAndDescriptionDTO brandType) {
		this.brandType = brandType;
	}

	public CodeAndDescriptionDTO getOwnership() {
		return ownership;
	}

	public void setOwnership(CodeAndDescriptionDTO ownership) {
		this.ownership = ownership;
	}

	public CodeAndDescriptionDTO getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(CodeAndDescriptionDTO paymentType) {
		this.paymentType = paymentType;
	}

	public CodeAndDescriptionDTO getInsuranceType() {
		return insuranceType;
	}

	public void setInsuranceType(CodeAndDescriptionDTO insuranceType) {
		this.insuranceType = insuranceType;
	}

	public LocalDate getInsuranceStartDate() {
		return insuranceStartDate;
	}

	public void setInsuranceStartDate(LocalDate insuranceStartDate) {
		this.insuranceStartDate = insuranceStartDate;
	}

	public LocalDate getInsuranceEndDate() {
		return insuranceEndDate;
	}

	public void setInsuranceEndDate(LocalDate insuranceEndDate) {
		this.insuranceEndDate = insuranceEndDate;
	}

	public LocalDate getPucStartDate() {
		return pucStartDate;
	}

	public void setPucStartDate(LocalDate pucStartDate) {
		this.pucStartDate = pucStartDate;
	}

	public LocalDate getPucEndDate() {
		return pucEndDate;
	}

	public void setPucEndDate(LocalDate pucEndDate) {
		this.pucEndDate = pucEndDate;
	}

	public LocalDate getRoadTaxStartDate() {
		return roadTaxStartDate;
	}

	public void setRoadTaxStartDate(LocalDate roadTaxStartDate) {
		this.roadTaxStartDate = roadTaxStartDate;
	}

	public LocalDate getRoadTaxEndDate() {
		return roadTaxEndDate;
	}

	public void setRoadTaxEndDate(LocalDate roadTaxEndDate) {
		this.roadTaxEndDate = roadTaxEndDate;
	}

	public LocalDate getFitnessStartDate() {
		return fitnessStartDate;
	}

	public void setFitnessStartDate(LocalDate fitnessStartDate) {
		this.fitnessStartDate = fitnessStartDate;
	}

	public LocalDate getFitnessEndDate() {
		return fitnessEndDate;
	}

	public void setFitnessEndDate(LocalDate fitnessEndDate) {
		this.fitnessEndDate = fitnessEndDate;
	}

	public LocalDate getCngKitStartDate() {
		return cngKitStartDate;
	}

	public void setCngKitStartDate(LocalDate cngKitStartDate) {
		this.cngKitStartDate = cngKitStartDate;
	}

	public LocalDate getCngKitEndDate() {
		return cngKitEndDate;
	}

	public void setCngKitEndDate(LocalDate cngKitEndDate) {
		this.cngKitEndDate = cngKitEndDate;
	}

	public LocalDate getPermitStartDate() {
		return permitStartDate;
	}

	public void setPermitStartDate(LocalDate permitStartDate) {
		this.permitStartDate = permitStartDate;
	}

	public LocalDate getPermitEndDate() {
		return permitEndDate;
	}

	public void setPermitEndDate(LocalDate permitEndDate) {
		this.permitEndDate = permitEndDate;
	}

	public String getInsuranceFileName() {
		return insuranceFileName;
	}

	public void setInsuranceFileName(String insuranceFileName) {
		this.insuranceFileName = insuranceFileName;
	}

	public MultipartFile getInsuranceUploadFile() {
		return insuranceUploadFile;
	}

	public void setInsuranceUploadFile(MultipartFile insuranceUploadFile) {
		this.insuranceUploadFile = insuranceUploadFile;
	}

	public Long getInsuranceDocumentId() {
		return insuranceDocumentId;
	}

	public void setInsuranceDocumentId(Long insuranceDocumentId) {
		this.insuranceDocumentId = insuranceDocumentId;
	}

	public String getPucFileName() {
		return pucFileName;
	}

	public void setPucFileName(String pucFileName) {
		this.pucFileName = pucFileName;
	}

	public MultipartFile getPucUploadFile() {
		return pucUploadFile;
	}

	public void setPucUploadFile(MultipartFile pucUploadFile) {
		this.pucUploadFile = pucUploadFile;
	}

	public Long getPucDocumentId() {
		return pucDocumentId;
	}

	public void setPucDocumentId(Long pucDocumentId) {
		this.pucDocumentId = pucDocumentId;
	}

	public String getRoadTaxFileName() {
		return roadTaxFileName;
	}

	public void setRoadTaxFileName(String roadTaxFileName) {
		this.roadTaxFileName = roadTaxFileName;
	}

	public MultipartFile getRoadTaxUploadFile() {
		return roadTaxUploadFile;
	}

	public void setRoadTaxUploadFile(MultipartFile roadTaxUploadFile) {
		this.roadTaxUploadFile = roadTaxUploadFile;
	}

	public Long getRoadTaxDocumentId() {
		return roadTaxDocumentId;
	}

	public void setRoadTaxDocumentId(Long roadTaxDocumentId) {
		this.roadTaxDocumentId = roadTaxDocumentId;
	}

	public String getFitnessFileName() {
		return fitnessFileName;
	}

	public void setFitnessFileName(String fitnessFileName) {
		this.fitnessFileName = fitnessFileName;
	}

	public MultipartFile getFitnessUploadFile() {
		return fitnessUploadFile;
	}

	public void setFitnessUploadFile(MultipartFile fitnessUploadFile) {
		this.fitnessUploadFile = fitnessUploadFile;
	}

	public Long getFitnessDocumentId() {
		return fitnessDocumentId;
	}

	public void setFitnessDocumentId(Long fitnessDocumentId) {
		this.fitnessDocumentId = fitnessDocumentId;
	}

	public String getCngKitFileName() {
		return cngKitFileName;
	}

	public void setCngKitFileName(String cngKitFileName) {
		this.cngKitFileName = cngKitFileName;
	}

	public MultipartFile getCngKitUploadFile() {
		return cngKitUploadFile;
	}

	public void setCngKitUploadFile(MultipartFile cngKitUploadFile) {
		this.cngKitUploadFile = cngKitUploadFile;
	}

	public Long getCngKitDocumentId() {
		return cngKitDocumentId;
	}

	public void setCngKitDocumentId(Long cngKitDocumentId) {
		this.cngKitDocumentId = cngKitDocumentId;
	}

	public String getPermitFileName() {
		return permitFileName;
	}

	public void setPermitFileName(String permitFileName) {
		this.permitFileName = permitFileName;
	}

	public MultipartFile getPermitUploadFile() {
		return permitUploadFile;
	}

	public void setPermitUploadFile(MultipartFile permitUploadFile) {
		this.permitUploadFile = permitUploadFile;
	}

	public Long getPermitDocumentId() {
		return permitDocumentId;
	}

	public void setPermitDocumentId(Long permitDocumentId) {
		this.permitDocumentId = permitDocumentId;
	}

	public String getTransferCopyFileName() {
		return transferCopyFileName;
	}

	public void setTransferCopyFileName(String transferCopyFileName) {
		this.transferCopyFileName = transferCopyFileName;
	}

	public MultipartFile getTransferCopyUploadFile() {
		return transferCopyUploadFile;
	}

	public void setTransferCopyUploadFile(MultipartFile transferCopyUploadFile) {
		this.transferCopyUploadFile = transferCopyUploadFile;
	}

	public Long getTransferCopyDocumentId() {
		return transferCopyDocumentId;
	}

	public void setTransferCopyDocumentId(Long transferCopyDocumentId) {
		this.transferCopyDocumentId = transferCopyDocumentId;
	}

	@Override
	public String toString() {
		return "VehicleVo [vehicleType=" + vehicleType + ", mobileNumber=" + mobileNumber + ", vehicleNumber="
				+ vehicleNumber + ", month=" + month + ", registrationDate=" + registrationDate + ", numberOfOwner="
				+ numberOfOwner + ", sellerName=" + sellerName + ", vehiclePrice=" + vehiclePrice
				+ ", insuranceProvider=" + insuranceProvider + ", modelNumber=" + modelNumber + ", chesisNumber="
				+ chesisNumber + ", year=" + year + ", brandType=" + brandType + ", ownership=" + ownership
				+ ", paymentType=" + paymentType + ", insuranceType=" + insuranceType + ", insuranceStartDate="
				+ insuranceStartDate + ", insuranceEndDate=" + insuranceEndDate + ", pucStartDate=" + pucStartDate
				+ ", pucEndDate=" + pucEndDate + ", roadTaxStartDate=" + roadTaxStartDate + ", roadTaxEndDate="
				+ roadTaxEndDate + ", fitnessStartDate=" + fitnessStartDate + ", fitnessEndDate=" + fitnessEndDate
				+ ", cngKitStartDate=" + cngKitStartDate + ", cngKitEndDate=" + cngKitEndDate + ", permitStartDate="
				+ permitStartDate + ", permitEndDate=" + permitEndDate + ", insuranceFileName=" + insuranceFileName
				+ ", insuranceUploadFile=" + insuranceUploadFile + ", insuranceDocumentId=" + insuranceDocumentId
				+ ", pucFileName=" + pucFileName + ", pucUploadFile=" + pucUploadFile + ", pucDocumentId="
				+ pucDocumentId + ", roadTaxFileName=" + roadTaxFileName + ", roadTaxUploadFile=" + roadTaxUploadFile
				+ ", roadTaxDocumentId=" + roadTaxDocumentId + ", fitnessFileName=" + fitnessFileName
				+ ", fitnessUploadFile=" + fitnessUploadFile + ", fitnessDocumentId=" + fitnessDocumentId
				+ ", cngKitFileName=" + cngKitFileName + ", cngKitUploadFile=" + cngKitUploadFile
				+ ", cngKitDocumentId=" + cngKitDocumentId + ", permitFileName=" + permitFileName
				+ ", permitUploadFile=" + permitUploadFile + ", permitDocumentId=" + permitDocumentId + ", comments="
				+ comments + ", status=" + status + ", getMobileNumber()=" + getMobileNumber() + ", getComments()="
				+ getComments() + ", getStatus()=" + getStatus() + ", getVehicleType()=" + getVehicleType()
				+ ", getVehicleNumber()=" + getVehicleNumber() + ", getMonth()=" + getMonth()
				+ ", getRegistrationDate()=" + getRegistrationDate() + ", getNumberOfOwner()=" + getNumberOfOwner()
				+ ", getSellerName()=" + getSellerName() + ", getVehiclePrice()=" + getVehiclePrice()
				+ ", getInsuranceProvider()=" + getInsuranceProvider() + ", getModelNumber()=" + getModelNumber()
				+ ", getChesisNumber()=" + getChesisNumber() + ", getYear()=" + getYear() + ", getBrandType()="
				+ getBrandType() + ", getOwnership()=" + getOwnership() + ", getPaymentType()=" + getPaymentType()
				+ ", getInsuranceType()=" + getInsuranceType() + ", getInsuranceStartDate()=" + getInsuranceStartDate()
				+ ", getInsuranceEndDate()=" + getInsuranceEndDate() + ", getPucStartDate()=" + getPucStartDate()
				+ ", getPucEndDate()=" + getPucEndDate() + ", getRoadTaxStartDate()=" + getRoadTaxStartDate()
				+ ", getRoadTaxEndDate()=" + getRoadTaxEndDate() + ", getFitnessStartDate()=" + getFitnessStartDate()
				+ ", getFitnessEndDate()=" + getFitnessEndDate() + ", getCngKitStartDate()=" + getCngKitStartDate()
				+ ", getCngKitEndDate()=" + getCngKitEndDate() + ", getPermitStartDate()=" + getPermitStartDate()
				+ ", getPermitEndDate()=" + getPermitEndDate() + ", getInsuranceFileName()=" + getInsuranceFileName()
				+ ", getInsuranceUploadFile()=" + getInsuranceUploadFile() + ", getInsuranceDocumentId()="
				+ getInsuranceDocumentId() + ", getPucFileName()=" + getPucFileName() + ", getPucUploadFile()="
				+ getPucUploadFile() + ", getPucDocumentId()=" + getPucDocumentId() + ", getRoadTaxFileName()="
				+ getRoadTaxFileName() + ", getRoadTaxUploadFile()=" + getRoadTaxUploadFile()
				+ ", getRoadTaxDocumentId()=" + getRoadTaxDocumentId() + ", getFitnessFileName()="
				+ getFitnessFileName() + ", getFitnessUploadFile()=" + getFitnessUploadFile()
				+ ", getFitnessDocumentId()=" + getFitnessDocumentId() + ", getCngKitFileName()=" + getCngKitFileName()
				+ ", getCngKitUploadFile()=" + getCngKitUploadFile() + ", getCngKitDocumentId()="
				+ getCngKitDocumentId() + ", getPermitFileName()=" + getPermitFileName() + ", getPermitUploadFile()="
				+ getPermitUploadFile() + ", getPermitDocumentId()=" + getPermitDocumentId() + "]";
	}

}
