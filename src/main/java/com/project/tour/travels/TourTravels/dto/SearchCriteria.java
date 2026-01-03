package com.project.tour.travels.TourTravels.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.format.annotation.DateTimeFormat.ISO;

public class SearchCriteria extends AbstractDTO {

	private static final long serialVersionUID = 943823566537912791L;

	private Long status;

	private String value;

	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate fromDate;
	@DateTimeFormat(iso = ISO.DATE)
	private LocalDate toDate;
	private String userId;

	public SearchCriteria() {
		super();
	}

	public SearchCriteria(Long status, String value) {
		super();
		this.status = status;
		this.value = value;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getValueExpression() {
		String valueExpression = this.value;
		if (valueExpression != null) {
			// if (LIKE.equals(this.operation)) {
			valueExpression = "%" + this.value + "%";
			// }
		}
		return valueExpression;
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

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

}