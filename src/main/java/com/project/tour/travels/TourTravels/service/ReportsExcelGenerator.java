package com.project.tour.travels.TourTravels.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import com.project.tour.travels.TourTravels.config.SecurityUtils;
import com.project.tour.travels.TourTravels.config.WebAppProperties;
import com.project.tour.travels.TourTravels.dto.SearchCriteria;
import com.project.tour.travels.TourTravels.dto.Tour_Services_Constants;
import com.project.tour.travels.TourTravels.report.dto.AdminReportVo;
import com.project.tour.travels.TourTravels.report.dto.AirportEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.AirportTripReportVo;
import com.project.tour.travels.TourTravels.report.dto.BookAppointmentReportVo;
import com.project.tour.travels.TourTravels.report.dto.BusinessPartnerEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.BusinessPartnerReportVo;
import com.project.tour.travels.TourTravels.report.dto.CustomerReportVo;
import com.project.tour.travels.TourTravels.report.dto.DriverEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.DriverReportVo;
import com.project.tour.travels.TourTravels.report.dto.HajjUmrahPackageReportVo;
import com.project.tour.travels.TourTravels.report.dto.HolidayPackageReportVo;
import com.project.tour.travels.TourTravels.report.dto.OutstationEnquiryReportVo;
import com.project.tour.travels.TourTravels.report.dto.OutstationReportVo;
import com.project.tour.travels.TourTravels.report.dto.RentCarReportVo;
import com.project.tour.travels.TourTravels.report.dto.SellCarReportVo;
import com.project.tour.travels.TourTravels.report.dto.TourTravelPartnerReportVo;
import com.project.tour.travels.TourTravels.report.dto.UsedCarReportVo;
import com.project.tour.travels.TourTravels.report.dto.VehicleReportVo;
import com.project.tour.travels.TourTravels.report.dto.WeddingCarReportVo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportsExcelGenerator {

	private static final Logger LOGGER = LoggerFactory.getLogger(ReportsExcelGenerator.class);
	@Autowired
	private WebAppProperties props;
	private Integer WINDOW_SIZE = null;
	@Autowired
	private HelperService helperService;

	@SuppressWarnings({ "rawtypes", "unchecked" })
	public String generateReport(List list, List<String> headers, String reportName, SearchCriteria dto)
			throws IOException {
		LOGGER.info("ReportsExcelGenerator : generateReport : reportName  : {} ", reportName);
		LOGGER.info("ReportsExcelGenerator : generateReport : headers : {} ", headers);
		Instant startTime = Instant.now();
		Instant endTime = null;
		WINDOW_SIZE = props.getExcelRecordSize();
		Resource resource = new ClassPathResource("Report.xlsx");

		try (InputStream is = resource.getInputStream()) {
			
			LOGGER.info("Headless:  {} " +
				    java.awt.GraphicsEnvironment.isHeadless());

		
			LOGGER.info("Headless: {}" +
				    java.awt.GraphicsEnvironment.isHeadless());

			LOGGER.info("Font test started");

			LOGGER.info("test {}"+
				    java.awt.GraphicsEnvironment
				        .getLocalGraphicsEnvironment()
				        .getAvailableFontFamilyNames().length
				);

			XSSFWorkbook wb = new XSSFWorkbook(is);
			SXSSFWorkbook workbook = new SXSSFWorkbook(wb, props.getExcelRecordSize());
			workbook.setSheetName(0, reportName);
			SXSSFSheet sheet = (SXSSFSheet) workbook.getSheetAt(0);
			sheet.setDisplayGridlines(false);
			Font reportNameFont = workbook.createFont();
			reportNameFont.setFontHeightInPoints((short) 13);
			reportNameFont.setFontName("Arial");
			reportNameFont.setBold(true);
			reportNameFont.setColor(IndexedColors.BLACK.getIndex());
			CellStyle reportNameStyle = workbook.createCellStyle();
			reportNameStyle.setFont(reportNameFont);
			Row row2 = sheet.createRow(4);
			Cell reportNameCell = row2.createCell(4);
			if (null != reportNameCell) {
				reportNameCell.setCellStyle(reportNameStyle);
				reportNameCell.setCellValue("                                                " + reportName);
			}

			Row row3 = sheet.createRow(5);
			row3.setHeightInPoints((2 * sheet.getDefaultRowHeightInPoints()));

			int row = 5;
			if (null != dto.getFromDate() && null != dto.getToDate()) {
				Font fromAndToDateFont = workbook.createFont();
				fromAndToDateFont.setFontHeightInPoints((short) 11);
				fromAndToDateFont.setFontName("Arial");
				fromAndToDateFont.setBold(true);
				CellStyle fromAndToDateStyle = workbook.createCellStyle();
				fromAndToDateStyle.setFont(fromAndToDateFont);
				Row row4 = sheet.createRow(row);
				row4.setHeightInPoints((2 * sheet.getDefaultRowHeightInPoints()));
				Cell fromDateCell = row4.createCell(1);
				fromDateCell.setCellStyle(fromAndToDateStyle);
				fromDateCell.setCellValue("From Date");
				Cell fromDateValueCell = row4.createCell(2);
				fromDateValueCell.setCellStyle(fromAndToDateStyle);
				fromDateValueCell.setCellValue(": " + helperService.convertDateToString(dto.getFromDate()));

				row++;
				Row row5 = sheet.createRow(row);
				row5.setHeightInPoints((2 * sheet.getDefaultRowHeightInPoints()));
				Cell toDateCell = row5.createCell(1);
				toDateCell.setCellStyle(fromAndToDateStyle);
				toDateCell.setCellValue("To Date");

				Cell toDateValueCell = row5.createCell(2);
				toDateValueCell.setCellStyle(fromAndToDateStyle);
				toDateValueCell.setCellValue(": " + helperService.convertDateToString(dto.getToDate()));
				row++;
			}
			row++;
			Font headerFont = workbook.createFont();
			headerFont.setFontHeightInPoints((short) 10);
			headerFont.setFontName("Arial");
			headerFont.setColor(IndexedColors.WHITE.getIndex());
			headerFont.setBold(true);

			CellStyle headerStyle = workbook.createCellStyle();
			headerStyle.setFont(headerFont);
			headerStyle.setBorderLeft(BorderStyle.THIN);
			headerStyle.setLeftBorderColor(IndexedColors.WHITE.getIndex());
			headerStyle.setBorderBottom(BorderStyle.THIN);
			headerStyle.setBottomBorderColor(IndexedColors.WHITE.getIndex());
			headerStyle.setBorderRight(BorderStyle.THIN);
			headerStyle.setRightBorderColor(IndexedColors.WHITE.getIndex());
			headerStyle.setBorderTop(BorderStyle.THICK);
			headerStyle.setTopBorderColor(IndexedColors.WHITE.getIndex());
			headerStyle.setAlignment(HorizontalAlignment.CENTER);
			headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			headerStyle.setFillForegroundColor(IndexedColors.ROYAL_BLUE.index);
			// and solid fill pattern produces solid grey cell fill
			headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			Row row6 = sheet.createRow(row);
			row6.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			for (int i = 1; i <= headers.size(); i++) {
				Cell headerCell = row6.createCell(i);
				headerCell.setCellStyle(headerStyle);
				headerCell.setCellValue(headers.get(i - 1));
			}
			row++;
			LOGGER.debug("ReportsExcelGenerator : generateReport : Header :Done ");
			switch (dto.getReportName()) {
			case Tour_Services_Constants.CREATE_ADMIN_USER:
				row = setAdminReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.CREATE_CUSTOMER_USER:
				row = setCustomerReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.CREATE_DRIVER_USER:
				row = setDriverReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.CREATE_TOUR_PARTNER_USER:
				row = setTourPartnerReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.CREATE_BUSINESS_PARTNER_USER:
				row = setBusinessPartnerReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.VEHICLE_REGISTRATION:
				row = setVehicleReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.CREATE_OUTSTATION:
				row = setOutstationReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.CREATE_AIRPORT_PICK_DROP:
				row = setAirportTripReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.AIRPORT_ENQUIRY:
				row = setAirportEnquiryReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.HOLIDAY_PACKAGE_ENQUIRY:
				row = setHolidayPackageReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.HAJJ_UMRAH_PACKAGE_ENQUIRY:
				row = setHajjUmrahPackageReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.OUTSTATION_ENQUIRY:
				row = setOutstationEnquiryReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.RENT_CAR_ENQUIRY:
				row = setRentCarReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.BUSINESS_PARTNER_ENQUIRY:
				row = setBusinessPartnerEnquiryReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.DRIVER_ENQUIRY:
				row = setDriverEnquiryReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.WEDDING_CAR_ENQUIRY:
				row = setWeddingCarReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.BUY_USED_CAR:
				row = setBuyUsedCarReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.SELL_USED_CAR:
				row = setSellCarReportSummary(workbook, sheet, list, row);
				break;
			case Tour_Services_Constants.BOOK_APPOINTMENT:
				row = setBookAppointmentReportSummary(workbook, sheet, list, row);
				break;
			default:
				break;
			}

			LOGGER.debug("ReportsExcelGenerator : generateReport : Body :Done ");
			row = row + 2;
			Row generatedOn = sheet.createRow(row);
			Cell generatedOnCell = generatedOn.createCell(1);
			CellStyle generatedOnCellStyle = workbook.createCellStyle();
			Font generatedOnCellFont = workbook.createFont();
			generatedOnCellFont.setFontHeightInPoints((short) 11);
			generatedOnCellFont.setFontName("Arial");// Generated on : 13/09/2020 00:15:50
			generatedOnCellFont.setBold(true);
			generatedOnCellStyle.setFont(generatedOnCellFont);
			generatedOnCell.setCellStyle(generatedOnCellStyle);
			String fileName = reportName + "_" + helperService.getCurrentDate() + ".xlsx";
			String reportFile = props.getDownloadedFilePath() + File.separator
					+ SecurityUtils.getCurrentUserLoginProfileId() + File.separator + fileName;
			File file = new File(reportFile);
			file.getParentFile().mkdirs();
			try (FileOutputStream fos = new FileOutputStream(file)) {
				workbook.write(fos);
			}
			workbook.close();
			workbook.dispose();
			endTime = Instant.now();
			LOGGER.info("Excel Report Start time --> " + startTime);
			LOGGER.info("Excel Report End time --> " + endTime);
			LOGGER.info("No of Records per Iteration --> " + props.getExcelRecordSize());
			LOGGER.info("ReportFileExcelWrite : initiate: " + Duration.between(startTime, endTime).toMillis()
					+ " milliseconds");
			return FilenameUtils.getName(fileName);
		} catch (Exception e) {
			LOGGER.info("GOT ERROR : ", e);
		}
		LOGGER.debug("ReportsExcelGenerator : generateReport : Has Errors");
		return "error";
	}

	private int setAdminReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<AdminReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setAdminReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			AdminReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getUserId());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFullName());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setAdminReportSummary : End");
		return rowNum;
	}

	public CellStyle getCellStyle(Workbook workbook) {
		Font font = workbook.createFont();
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");

		CellStyle cellStyle = workbook.createCellStyle();
		cellStyle.setBorderLeft(BorderStyle.THIN);
		cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderBottom(BorderStyle.THIN);
		cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderRight(BorderStyle.THIN);
		cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderTop(BorderStyle.THIN);
		cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setFont(font);
		cellStyle.setAlignment(HorizontalAlignment.CENTER);
		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
		return cellStyle;
	}

	private int setCustomerReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<CustomerReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setCustomerReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			CustomerReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getUserId());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setCustomerReportSummary : End");
		return rowNum;
	}

	private int setDriverReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<DriverReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setDriverReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			DriverReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getUserId());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getJoiningDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getExperience()) ? vo.getExperience() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getSalary());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setDriverReportSummary : End");
		return rowNum;
	}

	private int setTourPartnerReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<TourTravelPartnerReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setTourPartnerReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			TourTravelPartnerReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getUserId());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getExperience()) ? vo.getExperience() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setTourPartnerReportSummary : End");
		return rowNum;
	}

	private int setBusinessPartnerReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<BusinessPartnerReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setBusinessPartnerReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			BusinessPartnerReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getUserId());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getExperience()) ? vo.getExperience() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setBusinessPartnerReportSummary : End");
		return rowNum;
	}

	private int setVehicleReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<VehicleReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setVehicleReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			VehicleReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getBrandType()) ? vo.getBrandType() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleRegistrationType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getModelNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getChesisNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMonthValue() + "-" + vo.getYearValue());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationDate());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getNumberOfOwner()) ? vo.getNumberOfOwner() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getOwnership()) ? vo.getOwnership() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getInsuranceProvider()) ? vo.getInsuranceProvider() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getInsuranceStartDate() != null
							? helperService.convertDateToStringFormat(vo.getInsuranceStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getInsuranceEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPucStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPucStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPucEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getRoadTaxStartDate() != null
							? helperService.convertDateToStringFormat(vo.getRoadTaxStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getRoadTaxEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getFitnessStartDate() != null
							? helperService.convertDateToStringFormat(vo.getFitnessStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getFitnessEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getCngKitStartDate() != null
							? helperService.convertDateToStringFormat(vo.getCngKitStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getCngKitEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPermitStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPermitStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPermitEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setVehicleReportSummary : End");
		return rowNum;
	}

	private int setOutstationReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<OutstationReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setOutstationReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			OutstationReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getFromDate()) + " " + vo.getFromTime());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getToDate()) + " " + vo.getToTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFromLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getToLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReturnLocation()) ? vo.getReturnLocation() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getToReturn()) ? vo.getToReturn() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getAmount());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getAdvPaymentAmount());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getBalanceAmount());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setOutstationReportSummary : End");
		return rowNum;
	}

	private int setAirportTripReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<AirportTripReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setAirportTripReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			AirportTripReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getFromDate()) + " " + vo.getFromTime());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getToDate()) + " " + vo.getToTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFromLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getToLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReturnLocation()) ? vo.getReturnLocation() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getToReturn()) ? vo.getToReturn() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setAirportTripReportSummary : End");
		return rowNum;
	}

	private int setAirportEnquiryReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<AirportEnquiryReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setAirportEnquiryReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			AirportEnquiryReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getFromDate()) + " " + vo.getFromTime());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getToDate()) + " " + vo.getToTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFromLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getToLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReturnLocation()) ? vo.getReturnLocation() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getToReturn()) ? vo.getToReturn() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setAirportEnquiryReportSummary : End");
		return rowNum;
	}

	private int setHolidayPackageReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<HolidayPackageReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setHolidayPackageReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			HolidayPackageReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getFromDate()) + " " + vo.getFromTime());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getToDate()) + " " + vo.getToTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFromLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getToLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getHolidayPackage()) ? vo.getHolidayPackage() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDestination()) ? vo.getDestination() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setHolidayPackageReportSummary : End");
		return rowNum;
	}

	private int setHajjUmrahPackageReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<HajjUmrahPackageReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setHajjUmrahPackageReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			HajjUmrahPackageReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getFromDate()) + " " + vo.getFromTime());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getToDate()) + " " + vo.getToTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getState());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCity());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getPackageType()) ? vo.getPackageType() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getSpecialAssistance()) ? vo.getSpecialAssistance() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getPassportStatus()) ? vo.getPassportStatus() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setHajjUmrahPackageReportSummary : End");
		return rowNum;
	}

	private int setOutstationEnquiryReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<OutstationEnquiryReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setOutstationEnquiryReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			OutstationEnquiryReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getFromDate()) + " " + vo.getFromTime());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getToDate()) + " " + vo.getToTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFromLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getToLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReturnLocation()) ? vo.getReturnLocation() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getToReturn()) ? vo.getToReturn() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setOutstationEnquiryReportSummary : End");
		return rowNum;
	}

	private int setRentCarReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<RentCarReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setRentCarReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			RentCarReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getFromDate()) + " " + vo.getFromTime());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getToDate()) + " " + vo.getToTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFromLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getToLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getTypeOfCar()) ? vo.getTypeOfCar() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getWithDriver()) ? vo.getWithDriver() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setRentCarReportSummary : End");
		return rowNum;
	}

	private int setBusinessPartnerEnquiryReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<BusinessPartnerEnquiryReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setBusinessPartnerEnquiryReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			BusinessPartnerEnquiryReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getState());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCity());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getIndustryExperience()) ? vo.getIndustryExperience() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getNumberOfYear()) ? vo.getNumberOfYear() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setBusinessPartnerEnquiryReportSummary : End");
		return rowNum;
	}

	private int setDriverEnquiryReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<DriverEnquiryReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setDriverEnquiryReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			DriverEnquiryReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getState());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCity());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getIndustryExperience()) ? vo.getIndustryExperience() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getNumberOfYears()) ? vo.getNumberOfYears() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getTrLicense()) ? vo.getTrLicense() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getMumbaiExperience()) ? vo.getMumbaiExperience() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter()
					: (StringUtils.isNotBlank(vo.getPoliceVerification()) ? vo.getPoliceVerification() : "-"));
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setDriverEnquiryReportSummary : End");
		return rowNum;
	}

	private int setWeddingCarReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<WeddingCarReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setWeddingCarReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			WeddingCarReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());
			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getWhatsAppNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEnquiryType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getEventDate()) + " " + vo.getEventTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFromLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getToLocation());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getTypeOfCar()) ? vo.getTypeOfCar() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getNumberOfSeater()) ? vo.getNumberOfSeater() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getReferredBy()) ? vo.getReferredBy() : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setWeddingCarReportSummary : End");
		return rowNum;
	}

	private int setBuyUsedCarReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<UsedCarReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setBuyUsedCarReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			UsedCarReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleType());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleManufacturer());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getBodyType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getSeats());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleName());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getColor());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMonthYearOfManufacture());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFuelType());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationType());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getKmDriven().toPlainString());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getPurchasedDate());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehiclePrice().toPlainString());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getAskingPrice().toPlainString());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFinalBuyPrice().toPlainString());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFullAddress());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getState());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCity());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getInsurance());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRoadTax());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getPermit());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFitness());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getChallan());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getServiceStatus());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleNumber());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getModelNumber());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getChesisNumber());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationDate());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getOwnership());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getInsuranceStartDate() != null
							? helperService.convertDateToStringFormat(vo.getInsuranceStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getInsuranceEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPucStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPucStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPucEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getRoadTaxStartDate() != null
							? helperService.convertDateToStringFormat(vo.getRoadTaxStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getRoadTaxEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getFitnessStartDate() != null
							? helperService.convertDateToStringFormat(vo.getFitnessStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getFitnessEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPtStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPtStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPtEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPermitStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPermitStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPermitEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getServiceStartDate() != null
							? helperService.convertDateToStringFormat(vo.getServiceStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getServiceEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setBuyUsedCarReportSummary : End");
		return rowNum;
	}

	private int setSellCarReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet, List<SellCarReportVo> list,
			int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setSellCarReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			SellCarReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(StringUtils.isNotBlank(vo.getLastName()) ? vo.getFirstName() + " " + vo.getLastName()
					: vo.getFirstName());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleType());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleManufacturer());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getBodyType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getSeats());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleName());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getColor());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMonthYearOfManufacture());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFuelType());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationType());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getKmDriven().toPlainString());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getPurchasedDate());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehiclePrice().toPlainString());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFinalSellPrice().toPlainString());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFullAddress());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getState());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCity());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getInsurance());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRoadTax());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getPermit());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFitness());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getChallan());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getServiceStatus());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleNumber());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getModelNumber());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getChesisNumber());
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationDate());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getOwnership());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getInsuranceStartDate() != null
							? helperService.convertDateToStringFormat(vo.getInsuranceStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getInsuranceEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPucStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPucStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPucEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getRoadTaxStartDate() != null
							? helperService.convertDateToStringFormat(vo.getRoadTaxStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getRoadTaxEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getFitnessStartDate() != null
							? helperService.convertDateToStringFormat(vo.getFitnessStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getFitnessEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPtStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPtStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPtEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getPermitStartDate() != null
							? helperService.convertDateToStringFormat(vo.getPermitStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getPermitEndDate())
							: "-");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getServiceStartDate() != null
							? helperService.convertDateToStringFormat(vo.getServiceStartDate()) + "-"
									+ helperService.convertDateToStringFormat(vo.getServiceEndDate())
							: "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setSellCarReportSummary : End");
		return rowNum;
	}

	private int setBookAppointmentReportSummary(SXSSFWorkbook workbook, SXSSFSheet sheet,
			List<BookAppointmentReportVo> list, int rowNum) {
		LOGGER.debug("ReportsExcelGenerator : setBookAppointmentReportSummary : Enter");
		CellStyle cellStyle = getCellStyle(workbook);
		LOGGER.info("Total Records To Write In Sheet : " + list.size());

		for (int i = 0; i < list.size(); i++) {
			BookAppointmentReportVo vo = list.get(i);
			Row row = sheet.createRow(rowNum);
			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
			int columnCount = 1;

			Cell cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getFullName());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleNumber());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleType());

			columnCount++;
			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getRegistrationType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getVehicleManufacturer());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getEmail());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getMobileNumber());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getAppointmentType());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getAppointmentMode());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToStringFormat(vo.getAppointmentDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getAppointmentTime());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getPriorityLevel());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getProblemDescription());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue("YES".equals(vo.getReminderRequired()) ? "Yes" : "No");
			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(
					vo.getReminderDate() != null ? helperService.convertDateToString(vo.getReminderDate()) : "-");

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getStatus());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getApproverComments());

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(helperService.convertDateToString(vo.getCreatedDate()));

			columnCount++;

			cell = row.createCell(columnCount);
			cell.setCellStyle(cellStyle);
			cell.setCellValue(vo.getCreatedBy());

			if (rowNum % WINDOW_SIZE == 0) {
				try {
					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
				} catch (IOException e) {
					LOGGER.info("IOException occurred: {}", e.getMessage());

					// e.printStackTrace();
				}
			}
			// Clear the processed data from the list to free up memory
			if (i >= WINDOW_SIZE) {
				list.subList(0, Math.min(list.size(), props.getExcelRecordSize())).clear();
				i = i - props.getExcelRecordSize();
			}
			rowNum++;

		}
		LOGGER.debug("ReportsExcelGenerator : setBookAppointmentReportSummary : End");
		return rowNum;
	}

}