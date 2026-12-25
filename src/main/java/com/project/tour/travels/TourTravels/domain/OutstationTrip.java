package com.project.tour.travels.TourTravels.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Version;

@Entity
@Table(name = "INF_OUTSTATION_TRIP")
//@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "outstationtripgen", sequenceName = "INF_OUTSTATION_TRIP_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class OutstationTrip extends AbstractEntity {

	private static final long serialVersionUID = -2600136362917470259L;

	@Version
	@Column(name = "VERSION", nullable = false)
	private Long version;

	@OneToOne
	@JoinColumn(name = "TYPE_ID", nullable = false)
	private ConfigurationValue type;

	@Column(name = "FIRST_NAME", nullable = false)
	private String firstName;

	@Column(name = "LAST_NAME")
	private String lastName;

	@Column(name = "EMAIL_ADDRESS", nullable = false)
	private String email;

	@Column(name = "WHATSAPP_NUMBER")
	private String whatsAppNumber;

	@OneToOne
	@JoinColumn(name = "GENDER_ID")
	private ConfigurationValue genderId;

	@OneToOne
	@JoinColumn(name = "VEHICLE_TYPE_ID")
	private ConfigurationValue vehicleType;

	@Column(name = "MOBILE_NUMBER", nullable = false)
	private String mobileNumber;

	@Column(name = "CREATED_DATE")
	private LocalDateTime createdDate = LocalDateTime.now();

	@Column(name = "MODIFIED_DATE")
	private LocalDateTime modifiedDate;

	@Column(name = "CREATED_BY", nullable = false)
	private Long createdBy;

	@Column(name = "MODIFIED_BY")
	private Long modifiedBy;

	@OneToOne
	@JoinColumn(name = "STATUS_ID", nullable = false)
	private ConfigurationValue status;

	@Column(name = "FROM_DATE")
	private LocalDate fromDate;

	@Column(name = "TO_DATE")
	private LocalDate toDate;

	@Column(name = "FROM_TIME")
	private String fromTime;

	@Column(name = "TO_TIME")
	private String toTime;

	@Column(name = "FROM_LOCATION")
	private String fromLocation;

	@Column(name = "TO_LOCATION")
	private String toLocation;

	@Column(name = "EXACT_FROM")
	private String exactFrom;

	@Column(name = "EXACT_TO")
	private String exactTo;

	@OneToOne
	@JoinColumn(name = "NUMBER_OF_PAX_ID")
	private ConfigurationValue numberOfPax;

	@OneToOne
	@JoinColumn(name = "REFER_BY_ID")
	private ConfigurationValue referById;

	@OneToOne
	@JoinColumn(name = "DAILY_COMMUTER_ID")
	private ConfigurationValue dailyCommuterId;

	@OneToOne
	@JoinColumn(name = "GST_ID")
	private ConfigurationValue gst;

	@Column(name = "COMMENTS")
	private String comments;

	@Column(name = "AMOUNT")
	private String amount;

	@Column(name = "BALANCE_AMOUNT")
	private String balanceAmount;

	@Column(name = "ADV_PAYMENT_AMOUNT")
	private String advPaymentAmount;

	@OneToOne
	@JoinColumn(name = "ADVANCE_AMT_FILE_ID")
	private DocumentDetail advPayRecpDocumentId;

	@OneToOne
	@JoinColumn(name = "FULL_AMT_FILE_ID")
	private DocumentDetail fullPayRecpDocumentId;

	@Column(name = "RETURN_LOCATION")
	private String returnLocation;

	@Column(name = "RETURN_TO")
	private String toReturn;

	@Column(name = "RETURN_EXACT_FROM")
	private String returnExactFrom;

	@Column(name = "RETURN_EXACT_TO")
	private String returnExactTo;

	@Column(name = "REMINDER_REQUIRED")
	private String reminderRequired;

	@Column(name = "REMINDER_DATE")
	private LocalDate reminderDate;

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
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

	public Long getVersion() {
		return version;
	}

	public void setVersion(Long version) {
		this.version = version;
	}

	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}

	public Long getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(Long modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public ConfigurationValue getStatus() {
		return status;
	}

	public void setStatus(ConfigurationValue status) {
		this.status = status;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public ConfigurationValue getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(ConfigurationValue vehicleType) {
		this.vehicleType = vehicleType;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public ConfigurationValue getType() {
		return type;
	}

	public void setType(ConfigurationValue type) {
		this.type = type;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getWhatsAppNumber() {
		return whatsAppNumber;
	}

	public void setWhatsAppNumber(String whatsAppNumber) {
		this.whatsAppNumber = whatsAppNumber;
	}

	public ConfigurationValue getGenderId() {
		return genderId;
	}

	public void setGenderId(ConfigurationValue genderId) {
		this.genderId = genderId;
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

	public ConfigurationValue getNumberOfPax() {
		return numberOfPax;
	}

	public void setNumberOfPax(ConfigurationValue numberOfPax) {
		this.numberOfPax = numberOfPax;
	}

	public ConfigurationValue getReferById() {
		return referById;
	}

	public void setReferById(ConfigurationValue referById) {
		this.referById = referById;
	}

	public ConfigurationValue getDailyCommuterId() {
		return dailyCommuterId;
	}

	public void setDailyCommuterId(ConfigurationValue dailyCommuterId) {
		this.dailyCommuterId = dailyCommuterId;
	}

	public ConfigurationValue getGst() {
		return gst;
	}

	public void setGst(ConfigurationValue gst) {
		this.gst = gst;
	}

	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	public String getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(String balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public String getAdvPaymentAmount() {
		return advPaymentAmount;
	}

	public void setAdvPaymentAmount(String advPaymentAmount) {
		this.advPaymentAmount = advPaymentAmount;
	}

	public DocumentDetail getAdvPayRecpDocumentId() {
		return advPayRecpDocumentId;
	}

	public void setAdvPayRecpDocumentId(DocumentDetail advPayRecpDocumentId) {
		this.advPayRecpDocumentId = advPayRecpDocumentId;
	}

	public DocumentDetail getFullPayRecpDocumentId() {
		return fullPayRecpDocumentId;
	}

	public void setFullPayRecpDocumentId(DocumentDetail fullPayRecpDocumentId) {
		this.fullPayRecpDocumentId = fullPayRecpDocumentId;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getReminderRequired() {
		return reminderRequired;
	}

	public void setReminderRequired(String reminderRequired) {
		this.reminderRequired = reminderRequired;
	}

	public LocalDate getReminderDate() {
		return reminderDate;
	}

	public void setReminderDate(LocalDate reminderDate) {
		this.reminderDate = reminderDate;
	}

}