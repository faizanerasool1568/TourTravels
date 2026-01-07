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
import com.project.tour.travels.TourTravels.dto.TOUR_SERVICES_CONSTANTS;
import com.project.tour.travels.TourTravels.report.dto.AdminReportVo;
import com.project.tour.travels.TourTravels.report.dto.CustomerReportVo;
import com.project.tour.travels.TourTravels.report.dto.DriverReportVo;
import com.project.tour.travels.TourTravels.report.dto.TourTravelPartnerReportVo;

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
		LOGGER.debug("ReportsExcelGenerator : generateReport : reportName  : {} ", reportName);
		LOGGER.debug("ReportsExcelGenerator : generateReport : headers : {} ", headers);
		Instant startTime = Instant.now();
		Instant endTime = null;
		WINDOW_SIZE = props.getExcelRecordSize();
		Resource resource = new ClassPathResource("Report.xlsx");

		try (InputStream is = resource.getInputStream()) {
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
			case TOUR_SERVICES_CONSTANTS.CREATE_ADMIN_USER:
				row = setAdminReportSummary(workbook, sheet, list, row);
				break;
			case TOUR_SERVICES_CONSTANTS.CREATE_CUSTOMER_USER:
				row = setCustomerReportSummary(workbook, sheet, list, row);
				break;
			case TOUR_SERVICES_CONSTANTS.CREATE_DRIVER_USER:
				row = setDriverReportSummary(workbook, sheet, list, row);
				break;
			case TOUR_SERVICES_CONSTANTS.CREATE_TOUR_PARTNER_USER:
				row = setTourPartnerReportSummary(workbook, sheet, list, row);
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
			cell.setCellValue(vo.getEmail());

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
			cell.setCellValue(vo.getEmail());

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
			cell.setCellValue(vo.getEmail());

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
			cell.setCellValue(StringUtils.isNotBlank(vo.getDailyCommuter()) ? vo.getDailyCommuter() : "-");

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

}