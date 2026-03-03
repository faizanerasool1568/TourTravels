package com.project.tour.travels.TourTravels.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class OutstationVo extends AbstractDTO {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8694186944446538174L;
	private CodeAndDescriptionDTO type;
	private String firstName;
	private String lastName;
	private String mobileNumber;
	private String whatsAppNumber;
	private String email;
	private CodeAndDescriptionDTO gender;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate fromDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate toDate;
	private String fromTime;
	private String toTime;

	private String fromLocation;
	private String toLocation;
	private String exactFrom;
	private String exactTo;

	private String returnLocation;
	private String toReturn;
	private String returnExactFrom;
	private String returnExactTo;
	private CodeAndDescriptionDTO numberOfPax;
	private CodeAndDescriptionDTO referredBy;
	private CodeAndDescriptionDTO dailyCommuter;
	private CodeAndDescriptionDTO vehicleType;

	private BigDecimal amount;
	private BigDecimal balanceAmount;
	private BigDecimal advPaymentAmount;
	private CodeAndDescriptionDTO gst;

	private String comments;
	private String status;

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getWhatsAppNumber() {
		return whatsAppNumber;
	}

	public void setWhatsAppNumber(String whatsAppNumber) {
		this.whatsAppNumber = whatsAppNumber;
	}

	public CodeAndDescriptionDTO getGender() {
		return gender;
	}

	public void setGender(CodeAndDescriptionDTO gender) {
		this.gender = gender;
	}

	public CodeAndDescriptionDTO getReferredBy() {
		return referredBy;
	}

	public void setReferredBy(CodeAndDescriptionDTO referredBy) {
		this.referredBy = referredBy;
	}

	public CodeAndDescriptionDTO getDailyCommuter() {
		return dailyCommuter;
	}

	public void setDailyCommuter(CodeAndDescriptionDTO dailyCommuter) {
		this.dailyCommuter = dailyCommuter;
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

	public CodeAndDescriptionDTO getType() {
		return type;
	}

	public void setType(CodeAndDescriptionDTO type) {
		this.type = type;
	}

	public LocalDate getFromDate() {
		return fromDate;
	}

	public void setFromDate(LocalDate fromDate) {
		this.fromDate = fromDate;
	}

	public LocalDate getToDate() {
		return toDate;
	}

	public void setToDate(LocalDate toDate) {
		this.toDate = toDate;
	}

	public String getFromTime() {
		return fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	public String getToTime() {
		return toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public String getFromLocation() {
		return fromLocation;
	}

	public void setFromLocation(String fromLocation) {
		this.fromLocation = fromLocation;
	}

	public String getToLocation() {
		return toLocation;
	}

	public void setToLocation(String toLocation) {
		this.toLocation = toLocation;
	}

	public String getExactFrom() {
		return exactFrom;
	}

	public void setExactFrom(String exactFrom) {
		this.exactFrom = exactFrom;
	}

	public String getExactTo() {
		return exactTo;
	}

	public void setExactTo(String exactTo) {
		this.exactTo = exactTo;
	}

	public CodeAndDescriptionDTO getNumberOfPax() {
		return numberOfPax;
	}

	public void setNumberOfPax(CodeAndDescriptionDTO numberOfPax) {
		this.numberOfPax = numberOfPax;
	}

	public CodeAndDescriptionDTO getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(CodeAndDescriptionDTO vehicleType) {
		this.vehicleType = vehicleType;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(BigDecimal balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public BigDecimal getAdvPaymentAmount() {
		return advPaymentAmount;
	}

	public void setAdvPaymentAmount(BigDecimal advPaymentAmount) {
		this.advPaymentAmount = advPaymentAmount;
	}

	public CodeAndDescriptionDTO getGst() {
		return gst;
	}

	public void setGst(CodeAndDescriptionDTO gst) {
		this.gst = gst;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getReturnLocation() {
		return returnLocation;
	}

	public void setReturnLocation(String returnLocation) {
		this.returnLocation = returnLocation;
	}

	public String getToReturn() {
		return toReturn;
	}

	public void setToReturn(String toReturn) {
		this.toReturn = toReturn;
	}

	public String getReturnExactFrom() {
		return returnExactFrom;
	}

	public void setReturnExactFrom(String returnExactFrom) {
		this.returnExactFrom = returnExactFrom;
	}

	public String getReturnExactTo() {
		return returnExactTo;
	}

	public void setReturnExactTo(String returnExactTo) {
		this.returnExactTo = returnExactTo;
	}

	public boolean isReturn() {
		if (this.type != null && "BOTH_WAY".equals(this.type.getCode()))
			return true;
		return false;
	}

	@Override
	public String toString() {
		return "OutstationVo [type=" + type + ", firstName=" + firstName + ", lastName=" + lastName + ", mobileNumber="
				+ mobileNumber + ", whatsAppNumber=" + whatsAppNumber + ", email=" + email + ", gender=" + gender
				+ ", fromDate=" + fromDate + ", toDate=" + toDate + ", fromTime=" + fromTime + ", toTime=" + toTime
				+ ", fromLocation=" + fromLocation + ", toLocation=" + toLocation + ", exactFrom=" + exactFrom
				+ ", exactTo=" + exactTo + ", returnLocation=" + returnLocation + ", toReturn=" + toReturn
				+ ", returnExactFrom=" + returnExactFrom + ", returnExactTo=" + returnExactTo + ", numberOfPax="
				+ numberOfPax + ", referredBy=" + referredBy + ", dailyCommuter=" + dailyCommuter + ", vehicleType="
				+ vehicleType + ", amount=" + amount + ", balanceAmount=" + balanceAmount + ", advPaymentAmount="
				+ advPaymentAmount + ", gst=" + gst + ", comments=" + comments + ", status=" + status
				+ ", getMobileNumber()=" + getMobileNumber() + ", getEmail()=" + getEmail() + ", getFirstName()="
				+ getFirstName() + ", getLastName()=" + getLastName() + ", getWhatsAppNumber()=" + getWhatsAppNumber()
				+ ", getGender()=" + getGender() + ", getReferredBy()=" + getReferredBy() + ", getDailyCommuter()="
				+ getDailyCommuter() + ", getComments()=" + getComments() + ", getStatus()=" + getStatus()
				+ ", getType()=" + getType() + ", getFromDate()=" + getFromDate() + ", getToDate()=" + getToDate()
				+ ", getFromTime()=" + getFromTime() + ", getToTime()=" + getToTime() + ", getFromLocation()="
				+ getFromLocation() + ", getToLocation()=" + getToLocation() + ", getExactFrom()=" + getExactFrom()
				+ ", getExactTo()=" + getExactTo() + ", getNumberOfPax()=" + getNumberOfPax() + ", getVehicleType()="
				+ getVehicleType() + ", getAmount()=" + getAmount() + ", getBalanceAmount()=" + getBalanceAmount()
				+ ", getAdvPaymentAmount()=" + getAdvPaymentAmount() + ", getGst()=" + getGst()
				+ ", getReturnLocation()=" + getReturnLocation() + ", getToReturn()=" + getToReturn()
				+ ", getReturnExactFrom()=" + getReturnExactFrom() + ", getReturnExactTo()=" + getReturnExactTo()
				+ ", getExtras()=" + getExtras() + ", getAadharFileName()=" + getAadharFileName()
				+ ", getAadharUploadFile()=" + getAadharUploadFile() + ", getAadharDocumentId()="
				+ getAadharDocumentId() + ", getPanFileName()=" + getPanFileName() + ", getPanUploadFile()="
				+ getPanUploadFile() + ", getPanDocumentId()=" + getPanDocumentId() + ", getDlFileName()="
				+ getDlFileName() + ", getDlUploadFile()=" + getDlUploadFile() + ", getDlDocumentId()="
				+ getDlDocumentId() + ", getBillFileName()=" + getBillFileName() + ", getBillUploadFile()="
				+ getBillUploadFile() + ", getBillDocumentId()=" + getBillDocumentId() + ", getOtherFileName()="
				+ getOtherFileName() + ", getOtherUploadFile()=" + getOtherUploadFile() + ", getOtherDocumentId()="
				+ getOtherDocumentId() + ", getGhumastaFileName()=" + getGhumastaFileName()
				+ ", getGhumastaUploadFile()=" + getGhumastaUploadFile() + ", getGhumastaDocumentId()="
				+ getGhumastaDocumentId() + ", getAdvPayRecpFileName()=" + getAdvPayRecpFileName()
				+ ", getAdvPayRecpUploadFile()=" + getAdvPayRecpUploadFile() + ", getAdvPayRecpDocumentId()="
				+ getAdvPayRecpDocumentId() + ", getFullPayRecpFileName()=" + getFullPayRecpFileName()
				+ ", getFullPayRecpUploadFile()=" + getFullPayRecpUploadFile() + ", getFullPayRecpDocumentId()="
				+ getFullPayRecpDocumentId() + ", getId()=" + getId() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}
