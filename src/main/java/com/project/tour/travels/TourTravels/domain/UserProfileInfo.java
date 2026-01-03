package com.project.tour.travels.TourTravels.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "CUSTOMER_PROFILE_INFO")
@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "idgen", sequenceName = "CUSTOMER_PROFILE_INFO_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class UserProfileInfo extends AbstractEntity {

	@Column(name = "MOBILE_NUMBER", nullable = false)
	private String mobileNumber;

	@Column(name = "EMAIL_ADDRESS", nullable = false)
	private String emailAddress;

	@Column(name = "ADDRESS")
	private String address;

	@Column(name = "DISTRICT_ID")
	private Long districtId;

	@Column(name = "CONTRACT_START_DATE")
	private LocalDate validityStartDate;

	@Column(name = "CONTRACT_END_DATE")
	private LocalDate validityEndDate;

	@OneToOne
	@JoinColumn(name = "AADHAR_ID")
	private DocumentDetail aadharId;

	@OneToOne
	@JoinColumn(name = "PAN_ID")
	private DocumentDetail panId;

	@OneToOne
	@JoinColumn(name = "DL_ID")
	private DocumentDetail dlId;

	@OneToOne
	@JoinColumn(name = "BILL_ID")
	private DocumentDetail billId;

	@OneToOne
	@JoinColumn(name = "OTHER_FILE_ID")
	private DocumentDetail otherFileId;

	@OneToOne
	@JoinColumn(name = "GHUMASTA_ID")
	private DocumentDetail ghumastaId;

	@OneToOne
	@JoinColumn(name = "ADVANCE_AMT_FILE_ID")
	private DocumentDetail advAmtFileId;

	@OneToOne
	@JoinColumn(name = "FULL_AMT_FILE_ID")
	private DocumentDetail fullAmtFileId;

	@Column(name = "WHATSAPP_NUMBER")
	private String whatsappNumber;

	@OneToOne
	@JoinColumn(name = "GENDER_ID")
	private ConfigurationValue genderId;

	@Column(name = "ROOM_NUMBER")
	private String roomNumber;

	@Column(name = "NAGAR")
	private String nagar;

	@Column(name = "PIN_CODE")
	private String pinCode;

	@Column(name = "STREET")
	private String street;

	@Column(name = "NEAR_BY")
	private String nearBy;

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getEmailAddress() {
		return emailAddress;
	}

	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Long getDistrictId() {
		return districtId;
	}

	public void setDistrictId(Long districtId) {
		this.districtId = districtId;
	}

	public LocalDate getValidityStartDate() {
		return validityStartDate;
	}

	public void setValidityStartDate(LocalDate validityStartDate) {
		this.validityStartDate = validityStartDate;
	}

	public LocalDate getValidityEndDate() {
		return validityEndDate;
	}

	public void setValidityEndDate(LocalDate validityEndDate) {
		this.validityEndDate = validityEndDate;
	}

	public DocumentDetail getAadharId() {
		return aadharId;
	}

	public void setAadharId(DocumentDetail aadharId) {
		this.aadharId = aadharId;
	}

	public DocumentDetail getPanId() {
		return panId;
	}

	public void setPanId(DocumentDetail panId) {
		this.panId = panId;
	}

	public DocumentDetail getDlId() {
		return dlId;
	}

	public void setDlId(DocumentDetail dlId) {
		this.dlId = dlId;
	}

	public DocumentDetail getBillId() {
		return billId;
	}

	public void setBillId(DocumentDetail billId) {
		this.billId = billId;
	}

	public DocumentDetail getOtherFileId() {
		return otherFileId;
	}

	public void setOtherFileId(DocumentDetail otherFileId) {
		this.otherFileId = otherFileId;
	}

	public DocumentDetail getGhumastaId() {
		return ghumastaId;
	}

	public void setGhumastaId(DocumentDetail ghumastaId) {
		this.ghumastaId = ghumastaId;
	}

	public DocumentDetail getAdvAmtFileId() {
		return advAmtFileId;
	}

	public void setAdvAmtFileId(DocumentDetail advAmtFileId) {
		this.advAmtFileId = advAmtFileId;
	}

	public DocumentDetail getFullAmtFileId() {
		return fullAmtFileId;
	}

	public void setFullAmtFileId(DocumentDetail fullAmtFileId) {
		this.fullAmtFileId = fullAmtFileId;
	}

	public String getWhatsappNumber() {
		return whatsappNumber;
	}

	public void setWhatsappNumber(String whatsappNumber) {
		this.whatsappNumber = whatsappNumber;
	}

	public ConfigurationValue getGenderId() {
		return genderId;
	}

	public void setGenderId(ConfigurationValue genderId) {
		this.genderId = genderId;
	}

	public String getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}

	public String getNagar() {
		return nagar;
	}

	public void setNagar(String nagar) {
		this.nagar = nagar;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getNearBy() {
		return nearBy;
	}

	public void setNearBy(String nearBy) {
		this.nearBy = nearBy;
	}
}