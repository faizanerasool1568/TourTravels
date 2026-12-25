package com.project.tour.travels.TourTravels.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "INF_HOLIDAY_PACKAGE_ENQUIRY")
//@SequenceGenerator(initialValue = 1, allocationSize = 1, name = "holidaygen", sequenceName = "INF_HOLIDAY_PACKAGE_ENQUIRY_SEQ")
//@Cache(region = "baseDomainCache", usage = CacheConcurrencyStrategy.READ_ONLY)
public class HolidayPackageEnquiry extends EnquiryCommonEntity {

	private static final long serialVersionUID = -2600136362917470259L;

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
	@JoinColumn(name = "HOLIDAY_PACKAGE_ID")
	private ConfigurationValue holidayPackageId;

	@OneToOne
	@JoinColumn(name = "DESTINATION_ID")
	private ConfigurationValue destinationId;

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

	public String getFromLocation() {
		return fromLocation;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	public ConfigurationValue getHolidayPackageId() {
		return holidayPackageId;
	}

	public void setHolidayPackageId(ConfigurationValue holidayPackageId) {
		this.holidayPackageId = holidayPackageId;
	}

	public ConfigurationValue getDestinationId() {
		return destinationId;
	}

	public void setDestinationId(ConfigurationValue destinationId) {
		this.destinationId = destinationId;
	}

}