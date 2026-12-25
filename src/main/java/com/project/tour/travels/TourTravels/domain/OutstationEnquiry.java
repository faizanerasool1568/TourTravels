package com.project.tour.travels.TourTravels.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "INF_OUTSTATION_ENQUIRY")
//@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "outstationenqgen", sequenceName = "INF_OUTSTATION_ENQUIRY_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class OutstationEnquiry extends EnquiryCommonEntity {

	private static final long serialVersionUID = -2600136362917470259L;

	@OneToOne
	@JoinColumn(name = "TYPE_ID", nullable = false)
	private ConfigurationValue type;

	@OneToOne
	@JoinColumn(name = "VEHICLE_TYPE_ID")
	private ConfigurationValue vehicleType;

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

	@Column(name = "RETURN_LOCATION")
	private String returnLocation;

	@Column(name = "RETURN_TO")
	private String toReturn;

	@Column(name = "RETURN_EXACT_FROM")
	private String returnExactFrom;

	@Column(name = "RETURN_EXACT_TO")
	private String returnExactTo;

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

	public String getToTime() {
		return toTime;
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

	public ConfigurationValue getType() {
		return type;
	}

	public void setType(ConfigurationValue type) {
		this.type = type;
	}

	public ConfigurationValue getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(ConfigurationValue vehicleType) {
		this.vehicleType = vehicleType;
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

	public String getReturnExactTo() {
		return returnExactTo;
	}

	public void setReturnExactTo(String returnExactTo) {
		this.returnExactTo = returnExactTo;
	}

	public String getFromLocation() {
		return fromLocation;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public void setReturnExactFrom(String returnExactFrom) {
		this.returnExactFrom = returnExactFrom;
	}

}