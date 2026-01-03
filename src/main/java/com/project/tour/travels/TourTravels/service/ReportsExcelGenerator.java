//package com.project.tour.travels.TourTravels.service;
//
//import java.io.File;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.math.BigDecimal;
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.time.Duration;
//import java.time.Instant;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Locale;
//import java.util.Objects;
//import java.util.Optional;
//
//import org.apache.commons.io.FilenameUtils;
//import org.apache.commons.lang3.time.DateUtils;
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.ss.util.CellRangeAddress;
//import org.apache.poi.xssf.streaming.SXSSFSheet;
//import org.apache.poi.xssf.streaming.SXSSFWorkbook;
//import org.apache.poi.xssf.usermodel.XSSFColor;
//import org.apache.poi.xssf.usermodel.XSSFFont;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.MessageSource;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.core.io.Resource;
//import org.springframework.stereotype.Service;
//import org.springframework.util.StringUtils;
//
//import com.project.tour.travels.TourTravels.config.SecurityUtils;
//import com.project.tour.travels.TourTravels.dto.SearchCriteria;
//import com.project.tour.travels.TourTravels.mapper.ReportMapper;
//import com.querydsl.core.group.Group;
//import com.vayana.boot.base.mapper.common.CommonMapper;
//import com.vayana.boot.base.repository.GroupRepository;
//import com.vayana.boot.base.repository.LookupValueRepository;
//import com.vayana.boot.common.dto.CommonDTO;
//import com.vayana.boot.common.types.YesNoEnum;
//import com.vayana.boot.common.util.CurrencyConverterUtils;
//import com.vayana.boot.common.util.MessageWrapperUtil;
//import com.vayana.boot.infra.config.AppProperties;
//import com.vayana.corporate.common.utils.DateConverterUtils;
//import com.vayana.corporate.customer.enums.FolderEnum;
//import com.vayana.corporate.dto.report.*;
//
//import groovyjarjarpicocli.CommandLine.Help.TextTable.Cell;
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class ReportsExcelGenerator {
//
//	private static final Logger LOGGER = LoggerFactory.getLogger(ReportsExcelGenerator.class);
//	private @Autowired AppProperties appProperties;
//	private @Autowired MessageSource messageSource;
//	private @Autowired ReportMapper reportMapper;
//	private @Autowired GroupRepository groupRepository;
//	private @Autowired CommonMapper commonMapMapper;
//	private final LookupValueRepository lookupValueRepository;
//	private Integer WINDOW_SIZE = null;
//
//	@SuppressWarnings({ "rawtypes", "unchecked" })
//	public String generateReport(List list, List<String> headers, String reportName, SearchCriteria dto)
//			throws IOException {
//		LOGGER.debug("ReportsExcelGenerator : generateReport : reportName  : {} ", reportName);
//		LOGGER.debug("ReportsExcelGenerator : generateReport : headers : {} ", headers);
//		Instant startTime = Instant.now();
//		Instant endTime = null;
//		WINDOW_SIZE = appProperties.getExcelRecordWriteSize();
//		Resource resource = new ClassPathResource("Report.xlsx");
//		// InputStream is = resource.getInputStream();
//		Workbook workbook1 = null;
//		try (InputStream is = resource.getInputStream()) {
//			XSSFWorkbook wb = new XSSFWorkbook(is);
//			SXSSFWorkbook workbook = new SXSSFWorkbook(wb, appProperties.getExcelRecordWriteSize());
//			workbook.setSheetName(0, reportName);
//			Sheet sheet = workbook.getSheetAt(0);
//			sheet.setDisplayGridlines(false);
//			Font reportNameFont = workbook.createFont();
//			reportNameFont.setFontHeightInPoints((short) 13);
//			reportNameFont.setFontName("Arial");
//			reportNameFont.setBold(true);
//			reportNameFont.setColor(IndexedColors.RED.getIndex());
//			CellStyle reportNameStyle = workbook.createCellStyle();
//			reportNameStyle.setFont(reportNameFont);
//			Row row2 = sheet.createRow(4);
//			Cell reportNameCell = row2.createCell(4);
//			if (null != reportNameCell) {
//				reportNameCell.setCellStyle(reportNameStyle);
//				reportNameCell.setCellValue("                                                " + reportName);
//			}
//
//			Row row3 = sheet.createRow(5);
//			row3.setHeightInPoints((2 * sheet.getDefaultRowHeightInPoints()));
//
//			int row = 5;
//			if (null != dto.getFromDate() && null != dto.getToDate()) {
//				Font fromAndToDateFont = workbook.createFont();
//				fromAndToDateFont.setFontHeightInPoints((short) 11);
//				fromAndToDateFont.setFontName("Arial");
//				fromAndToDateFont.setBold(true);
//				CellStyle fromAndToDateStyle = workbook.createCellStyle();
//				fromAndToDateStyle.setFont(fromAndToDateFont);
//				Row row4 = sheet.createRow(row);
//				row4.setHeightInPoints((2 * sheet.getDefaultRowHeightInPoints()));
//				Cell fromDateCell = row4.createCell(1);
//				fromDateCell.setCellStyle(fromAndToDateStyle);
//				if (SecurityUtils.isAuthenticated()) {
//					fromDateCell.setCellValue(messageSource.getMessage("ESAL.REPORTS.FROMDATE", null,
//							SecurityUtils.getCurrentUser().getLocale()));
//				} else {
//					fromDateCell.setCellValue(messageSource.getMessage("ESAL.REPORTS.FROMDATE", null, dto.getLocale()));
//				}
//
//				Cell fromDateValueCell = row4.createCell(2);
//				fromDateValueCell.setCellStyle(fromAndToDateStyle);
//				fromDateValueCell.setCellValue(": " + DateConverterUtils.convertDateToString(dto.getFromDate()));
//
//				row++;
//				Row row5 = sheet.createRow(row);
//				row5.setHeightInPoints((2 * sheet.getDefaultRowHeightInPoints()));
//				Cell toDateCell = row5.createCell(1);
//				toDateCell.setCellStyle(fromAndToDateStyle);
//				if (SecurityUtils.isAuthenticated()) {
//					toDateCell.setCellValue(messageSource.getMessage("ESAL.REPORTS.TODATE", null,
//							SecurityUtils.getCurrentUser().getLocale()));
//				} else {
//					toDateCell.setCellValue(messageSource.getMessage("ESAL.REPORTS.TODATE", null, dto.getLocale()));
//				}
//
//				Cell toDateValueCell = row5.createCell(2);
//				toDateValueCell.setCellStyle(fromAndToDateStyle);
//				toDateValueCell.setCellValue(": " + DateConverterUtils.convertDateToString(dto.getToDate()));
//				row++;
//			}
//			row++;
//			Font headerFont = workbook.createFont();
//			headerFont.setFontHeightInPoints((short) 10);
//			headerFont.setFontName("Arial");
//			headerFont.setColor(IndexedColors.WHITE.getIndex());
//			headerFont.setBold(true);
//
//			CellStyle headerStyle = workbook.createCellStyle();
//			headerStyle.setFont(headerFont);
//			headerStyle.setBorderLeft(BorderStyle.THICK);
//			headerStyle.setLeftBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//			headerStyle.setBorderBottom(BorderStyle.THICK);
//			headerStyle.setBottomBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//			headerStyle.setBorderRight(BorderStyle.THICK);
//			headerStyle.setRightBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//			headerStyle.setBorderTop(BorderStyle.THICK);
//			headerStyle.setTopBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//			headerStyle.setAlignment(HorizontalAlignment.CENTER);
//			headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
//			headerStyle.setFillForegroundColor(IndexedColors.RED.index);
//			// and solid fill pattern produces solid grey cell fill
//			headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//			Row row6 = sheet.createRow(row);
//			if (AdminReportBusinessFunction.CUST_RPT_MOI_REPORT.equals(dto.getSearchTerm())) {
//				sheet.addMergedRegion(new CellRangeAddress(row, row, 25, 28));
//			}
//			row6.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			for (int i = 1; i <= headers.size(); i++) {
//				Cell headerCell = row6.createCell(i);
//				headerCell.setCellStyle(headerStyle);
//				headerCell.setCellValue(headers.get(i - 1));
//			}
//			row++;
//			LOGGER.debug("ReportsExcelGenerator : generateReport : Header :Done ");
//			switch (dto.getSearchTerm()) {
//			/*
//			 * case AUDITREPORT: getAuditReports(dto, statementMap); break;
//			 */
//			case AdminReportBusinessFunction.CUST_RPT_USAGE_REPORT:
//				row = setUsageReportSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_USER_STATUS:
//				row = setUserStatustSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_PAYMENTS_REPORT:
//				row = setPaymentReportSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale(),
//						true);
//				break;
//			// sprint3 - report enhancement - karthi
//			case AdminReportBusinessFunction.CUST_RPT_USER_ENTITLEMENT_REPORT:
//				if (dto.getUserType().equalsIgnoreCase("BANK")) {
//					row = setEntitleBankReportSummary(workbook, sheet, list, row);
//				} else {
//					row = setEntitleCustReportSummary(workbook, sheet, list, row);
//				}
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_TRAFFIC_REPORT:
//				row = setTrafficSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_SERVICE_REQUEST_REPORT:
//				row = setServiceRequestSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_USER_ACTIVITY_REPORT:
//				row = setActivityReportSummary(workbook, (SXSSFSheet) sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_SECURITY_BREACH_REPORT:
//				row = setSecurityBreachSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_LIMIT_ACCEPTANCE:
//				row = setLimitAcceptanceReportSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_SADAD_REPORT:
//				row = setSadadPaymentsSummary(workbook, (SXSSFSheet) sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_MOI_REPORT:
//				row = setMoiPaymentSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_GUARANTEES_TRANSACTION:
//				row = setGtrfTransactionSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_ESAL_REPORT:
//				row = setEsalReportSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_ACCOUNT_PROXY:
//				row = setAliasSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_NOTIFICATION:
//				row = setNotificationSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_MANAGE_QTL:
//				row = setManageQTLSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_BENEFICIARY_REPORT:
//				row = setBeneficiaryReportSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_PAY_SYNC_EXP_REPORT:
//				row = setPaymentExceptionReportSummary(workbook, sheet, list, row, dto.getExceptionReportEOD());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_STANDING_INSTRUCTION_REPORT:
//				row = setSIReportSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_RECEIVED_REQUEST_REPORT:
//				row = setReceivedRequestSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_EFM_STATUS_REPORT:
//				row = setEFMReportSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_INACTIVE_USER_EXCEPTION_REPORT:
//				row = downloadInactiveUserException(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_CUST_FEEDBACK_REPORT:
//				row = setCustFeedBackReportSummary(workbook, sheet, list, row, dto.getMaxQuestionCount());
//				break;
//
//			case AdminReportBusinessFunction.CUST_RPT_YAKEEN_UTILIZATION_REPORT:
//				row = setYakeenSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_SADAD_AGGREGATOR_REPORT:
//				row = setSadadAggregatorPaymentsSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_WPS_REPORT:
//				row = setWPSReportSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_UPDATE_INFORMATION_REPORT:
//				row = setUpdateInfomationSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_RPT_UPDATE_COMPANY_INFORMATION_REPORT:
//				row = setCompanyUpdateInfomationSummary(workbook, sheet, list, row,
//						SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : dto.getLocale());
//				break;
//			case AdminReportBusinessFunction.CUST_MANAGE_FINANCE_REPORT:
//				row = setManageFinanceReportSummary(workbook, sheet, list, row);
//				break;
//			case AdminReportBusinessFunction.CUST_ACCT_MANAGE_DEBIT_CARD_REPORT:
//				row = setDebitCardReportSummary(workbook, sheet, list, row);
//				break;
//			default:
//				break;
//			}
//
//			LOGGER.debug("ReportsExcelGenerator : generateReport : Body :Done ");
//			row = row + 2;
//			Row generatedOn = sheet.createRow(row);
//			Cell generatedOnCell = generatedOn.createCell(1);
//			CellStyle generatedOnCellStyle = workbook.createCellStyle();
//			Font generatedOnCellFont = workbook.createFont();
//			generatedOnCellFont.setFontHeightInPoints((short) 11);
//			generatedOnCellFont.setBold(true);
//			generatedOnCellFont.setFontName("Arial");// Generated on : 13/09/2020 00:15:50
//			generatedOnCellStyle.setFont(generatedOnCellFont);
//			generatedOnCell.setCellStyle(generatedOnCellStyle);
//			DateTimeFormatter formatter = null;
//			if (dto.getExceptionReportEOD())
//				formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
//			else
//				formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy" + " " + "HH:mm:ss");
//			Locale locale = SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale()
//					: dto.getLocale();
//			if (Objects.nonNull(locale)) {
//				if ("ar".equals(locale.getLanguage())) {
//					formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy" + " " + "HH:mm:ss", new Locale("ar"));
//				} else {
//					formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy" + " " + "HH:mm:ss");
//				}
//			} else {
//				// Default to en_US if locale is null
//				locale = Locale.US;
//				formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", locale);
//
//			}
//			LocalDateTime localDate = LocalDateTime.parse(LocalDateTime.now().toString());
//			generatedOnCell.setCellValue(messageSource.getMessage("GENERIC.EXCEL.GENERATED.ON", null, locale) + " "
//					+ localDate.format(formatter));
//
//			if (dto.getSearchTerm().equals("CUST_RPT_USER_ENTITLEMENT_REPORT")
//					&& dto.getUserType().equals("CUSTOMER")) {
//				row = row + 4;
//				Row infoMessageRow = sheet.createRow(row);
//				Cell infoMessageCell = infoMessageRow.createCell(1);
//				CellStyle infoMessageCellStyle = workbook.createCellStyle();
//				Font infoMessageCellFont = workbook.createFont();
//				infoMessageCellFont.setColor(IndexedColors.RED.getIndex());
//				infoMessageCellFont.setFontHeightInPoints((short) 11);
//				infoMessageCellFont.setBold(true);
//				infoMessageCellFont.setFontName("Arial");
//				infoMessageCellStyle.setFont(infoMessageCellFont);
//				infoMessageCell.setCellStyle(infoMessageCellStyle);
//				infoMessageCell
//						.setCellValue(lookupValueRepository.findDescriptionByCode("DEBIT_CARD_BUSINESS_FUNCTION_NOTE"));
//
//			}
//
//			reportName = (dto.isMobile() && !"email".equals(dto.getDownloadFormat())) ? reportName.replace(" ", "")
//					: reportName; // For Mobile Reports removing space in report name
//			String fileName = reportName + "_" + DateUtils.getCurrentDate() + ".xlsx";
//
//			String reportFile = null;
//			if (dto.getExceptionReportEOD())
//				reportFile = appProperties.getCibTempFolderPath() + FolderEnum.DOWNLOAD.toString() + File.separator
//						+ fileName;
//			else {
//				if (dto.getUserLoginId() == null) {
//					reportFile = appProperties.getCibTempFolderPath() + FolderEnum.REPORT.toString() + File.separator
//							+ SecurityUtils.getCurrentUserLoginProfileId() + File.separator + fileName;
//				} else {
//					reportFile = appProperties.getCibTempFolderPath() + FolderEnum.REPORT.toString() + File.separator
//							+ dto.getUserLoginId() + File.separator + fileName;
//				}
//			}
//			/*
//			 * String reportFile = appProperties.getCibTempFolderPath() +
//			 * FolderEnum.DOWNLOAD.toString() + File.separator+ fileName;
//			 */
//			File file = new File(reportFile);
//			file.getParentFile().mkdirs();
//			try (FileOutputStream fos = new FileOutputStream(file)) {
//				workbook.write(fos);
//			}
//			workbook.close();
//			workbook.dispose();
//			endTime = Instant.now();
//			LOGGER.info("Excel Report Start time --> " + startTime);
//			LOGGER.info("Excel Report End time --> " + endTime);
//			LOGGER.info("No of Records per Iteration --> " + appProperties.getExcelRecordWriteSize());
//			LOGGER.info("ReportFileExcelWrite : initiate: " + Duration.between(startTime, endTime).toMillis()
//					+ " milliseconds");
//			return FilenameUtils.getName(fileName);
//		} catch (Exception e) {
//			LOGGER.info("GOT ERROR : ", e);
//		}
//		LOGGER.debug("ReportsExcelGenerator : generateReport : Has Errors");
//		return "error";
//	}
//
//	private int setDebitCardReportSummary(Workbook workbook, Sheet sheet, List list, int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			DebitCardReportDTO debitCardReportDTO = (DebitCardReportDTO) list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getReferenceNumber()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getGroupId()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getCorporateName()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrap(messageSource,
//					"LABEL.DEBIT.CARD.REQUEST.TYPE." + debitCardReportDTO.getRequestType(), Locale.US));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getAccountNumber()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getMaskedDebitCardNumber()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getRequestStatus()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getFailureReason()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getChannel()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getInitiatorUserId()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getInitiatorDateTimeAsString()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			if (!"APPLY_NEW_DEBIT_CARD".equals(debitCardReportDTO.getRequestSubType())) {
//				cell.setCellValue(
//						MessageWrapperUtil.wrap(messageSource, debitCardReportDTO.getRequestSubType(), Locale.US));
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			if ("ACTIVATE_DEBIT_CARD".equals(debitCardReportDTO.getRequestSubType())) {
//				cell.setCellValue(
//						MessageWrapperUtil.wrap(messageSource, debitCardReportDTO.getCardTypeCode(), Locale.US));
//			} else {
//				cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getCardType()).orElse("-"));
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (Objects.nonNull(debitCardReportDTO.getVatAmount())
//					&& !StringUtils.isEmpty(debitCardReportDTO.getVatAmount().toString())) {
//				String vatAmount = CurrencyConverterUtils.convertCurrency("SAR",
//						Optional.ofNullable(debitCardReportDTO.getVatAmount()).orElse(BigDecimal.ZERO));
//				cell.setCellValue(vatAmount + " SAR");
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getCardDelivery()).orElse("-"));
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (Objects.nonNull(debitCardReportDTO.getPosLimitAmount())
//					&& !StringUtils.isEmpty(debitCardReportDTO.getPosLimitAmount().toString())) {
//				String posLimitAmount = CurrencyConverterUtils.convertCurrency("SAR",
//						Optional.ofNullable(debitCardReportDTO.getPosLimitAmount()).orElse(BigDecimal.ZERO));
//				cell.setCellValue(posLimitAmount + " SAR");
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (Objects.nonNull(debitCardReportDTO.getPosLimitAmount())
//					&& !StringUtils.isEmpty(debitCardReportDTO.getPosLimitAmount().toString())) {
//				String ecommerceLimitAmount = CurrencyConverterUtils.convertCurrency("SAR",
//						Optional.ofNullable(debitCardReportDTO.getEcommerceLimitAmount()).orElse(BigDecimal.ZERO));
//
//				cell.setCellValue(ecommerceLimitAmount + " SAR");
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!StringUtils.isEmpty(debitCardReportDTO.getEcommerceLimit())) {
//				if ("true".equals(debitCardReportDTO.getEcommerceLimit())) {
//					cell.setCellValue(
//							MessageWrapperUtil.wrap(messageSource, "LABEL.MANAGE.DEBIT.CARD.LIMITS.ENABLE", Locale.US));
//				} else {
//					cell.setCellValue(MessageWrapperUtil.wrap(messageSource, "LABEL.MANAGE.DEBIT.CARD.LIMITS.DISABLE",
//							Locale.US));
//				}
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("ACTIVATE_DEBIT_CARD".equals(debitCardReportDTO.getRequestSubType())) {
//				if ("Success".equals(debitCardReportDTO.getRequestStatus())) {
//					cell.setCellValue(
//							MessageWrapperUtil.wrap(messageSource, "LABEL.ACCOUNTS.DEBITCARDS.ACTIVE", Locale.US));
//				} else if ("Failed".equals(debitCardReportDTO.getRequestStatus())) {
//					cell.setCellValue(
//							MessageWrapperUtil.wrap(messageSource, "LABEL.ACCOUNTS.DEBITCARDS.INACTIVE", Locale.US));
//				}
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getStopReason()).orElse("-"));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getCardReplacementRequired()).orElse("-"));
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(Optional.ofNullable(debitCardReportDTO.getNewMaskedDebitCardNumber()).orElse("-"));
//			rowNum++;
//
//		}
//
//		return rowNum;
//	}
//
//	private int setManageFinanceReportSummary(Workbook workbook, Sheet sheet, List list, int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			ManageFinanceReportDTO manageFinanceReportDTO = (ManageFinanceReportDTO) list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			if (manageFinanceReportDTO.getGroupName() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getGroupName());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getCorporateName() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getCorporateName());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getUserName() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getUserName());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getRequestType() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getRequestType());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getFinanceAccountNumber() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getFinanceAccountNumber());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getOutstandingFinanceAmount() != null) {
//				cell.setCellValue("SAR" + " " + manageFinanceReportDTO.getOutstandingFinanceAmount());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getDebitAccountSelected() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getDebitAccountSelected());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getRequestStatus() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getRequestStatus());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getMakerID() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getMakerID());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getMakerDateTime() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getMakerDateTime());
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (manageFinanceReportDTO.getReasonMessage() != null) {
//				cell.setCellValue(manageFinanceReportDTO.getReasonMessage());
//			} else {
//				cell.setCellValue("-");
//			}
//			rowNum++;
//
//		}
//		return rowNum;
//
//	}
//
//	private int setWPSReportSummary(Workbook workbook, Sheet sheet, List list, int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			WPSReportDTO wpsReportDTO = (WPSReportDTO) list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getFileReferenceNumber() != null) {
//				cell.setCellValue(wpsReportDTO.getFileReferenceNumber());
//			} else {
//				cell.setCellValue("-");
//
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(wpsReportDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getCorporateId() != null)
//				cell.setCellValue(wpsReportDTO.getCorporateId());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getMolId() != null)
//				cell.setCellValue(wpsReportDTO.getMolId());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getDebitAccountNumber() != null)
//				cell.setCellValue(wpsReportDTO.getDebitAccountNumber());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getPurpose() != null)
//				cell.setCellValue(wpsReportDTO.getPurpose());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getValueDate() != null)
//				cell.setCellValue(wpsReportDTO.getValueDateAsString());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getPayrollMonth() != null)
//				cell.setCellValue(wpsReportDTO.getPayrollMonth());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getFileDescription() != null)
//				cell.setCellValue(wpsReportDTO.getFileDescription());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getFileName() != null)
//				cell.setCellValue(wpsReportDTO.getFileName());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getBankReferenceNumber() != null)
//				cell.setCellValue(wpsReportDTO.getBankReferenceNumber());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getAutoUploadToMudad() != null) {
//				if (wpsReportDTO.getAutoUploadToMudad().equals("Y"))
//					cell.setCellValue("Yes");
//				else {
//					cell.setCellValue("No");
//
//				}
//			} else {
//				cell.setCellValue("No");
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getMudadRequestStatus() != null) {
//				if (wpsReportDTO.getMudadRequestStatus().equals("Success")) {
//					cell.setCellValue("Processed");
//				} else if (wpsReportDTO.getMudadRequestStatus().equals("Bank Reject")) {
//					cell.setCellValue("Rejected By Bank");
//				} else {
//					cell.setCellValue(wpsReportDTO.getMudadRequestStatus());
//				}
//			} else {
//				cell.setCellValue("-");
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getMudadUploadStatus() != null) {
//				if (wpsReportDTO.getMudadUploadStatus().equals("Processed")) {
//					cell.setCellValue("Successful");
//				} else if (wpsReportDTO.getMudadUploadStatus().equals("Fail")) {
//					cell.setCellValue("Failed");
//				} else if (wpsReportDTO.getMudadUploadStatus().equals("Under Process")) {
//					cell.setCellValue("Under Processing");
//				} else {
//					cell.setCellValue(wpsReportDTO.getMudadUploadStatus());
//				}
//			} else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getMudadUploadDateAndTime() != null)
//				cell.setCellValue(wpsReportDTO.getMudadUploadDateAndTimeAsString());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getTotalTransactionUploaded() != null)
//				cell.setCellValue(wpsReportDTO.getTotalTransactionUploaded());
//			else {
//				cell.setCellValue("0");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getTotalTransactionProceessed() != null)
//				cell.setCellValue(wpsReportDTO.getTotalTransactionProceessed());
//			else {
//				cell.setCellValue("0");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getCurrency() != null)
//				cell.setCellValue(wpsReportDTO.getCurrency());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getTotalValueTransactionUploaded() != null)
//				cell.setCellValue(wpsReportDTO.getTotalValueTransactionUploaded());
//			else {
//				cell.setCellValue("0");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getTotalValueTransactionProceessed() != null)
//				cell.setCellValue(wpsReportDTO.getTotalValueTransactionProceessed());
//			else {
//				cell.setCellValue("0");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getInitiationDateTime() != null)
//				cell.setCellValue(wpsReportDTO.getInitiationDateTimeAsString());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getInitiatorUserId() != null)
//				cell.setCellValue(wpsReportDTO.getInitiatorUserId());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getInitiatorChannel() != null)
//				cell.setCellValue(wpsReportDTO.getInitiatorChannel());
//			else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getApproverUserIds() != null && !wpsReportDTO.getApproverUserIds().isEmpty()) {
//				String approverIds = String.join(",", wpsReportDTO.getApproverUserIds());
//				cell.setCellValue(approverIds);
//			} else {
//				cell.setCellValue("-");
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (wpsReportDTO.getFinalApproverChannel() != null)
//				cell.setCellValue(wpsReportDTO.getFinalApproverChannel());
//			else {
//				cell.setCellValue("-");
//
//			}
//			rowNum++;
//		}
//		return rowNum;
//	}
//
//	public CellStyle getCellStyle(Workbook workbook) {
//		Font font = workbook.createFont();
//		font.setFontHeightInPoints((short) 10);
//		font.setFontName("Arial");
//
//		CellStyle cellStyle = workbook.createCellStyle();
//		cellStyle.setBorderLeft(BorderStyle.THICK);
//		cellStyle.setLeftBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setBorderBottom(BorderStyle.THICK);
//		cellStyle.setBottomBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setBorderRight(BorderStyle.THICK);
//		cellStyle.setRightBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setBorderTop(BorderStyle.THICK);
//		cellStyle.setTopBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setFont(font);
//		cellStyle.setAlignment(HorizontalAlignment.CENTER);
//		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
//		return cellStyle;
//	}
//
//	public int setPaymentReportSummary(Workbook workbook, Sheet sheet, List<PaymentReportDTO> list, Integer rowNum,
//			Locale locale, Boolean isAdmin) {
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			PaymentReportDTO paymentReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//			Cell cell = row.createCell(columnCount);
//			if (isAdmin) {
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(paymentReportDTO.getGroupID());
//				columnCount++;
//				cell = row.createCell(columnCount);
//			}
//
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getCorpID());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getInitiationDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isNoCheckUserInfo())
//				cell.setCellValue(paymentReportDTO.getInitiationDateTimeAsString());
//			else
//				cell.setCellValue(paymentReportDTO.getAppovedDateString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getValueDateString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getExecutionateString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"apps.payment.report." + paymentReportDTO.getTransactionTypeCode(), null,
//					paymentReportDTO.getTransactionTypeCode(), locale));
//			// cell.setCellValue(paymentReportDTO.getTransactionType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isLocalPayment())
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"report.reports." + paymentReportDTO.getTransactionSubType(), null,
//						paymentReportDTO.getTransactionSubType(), locale));
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"report.reports." + paymentReportDTO.getTransactionMode(), null,
//					paymentReportDTO.getTransactionMode(), locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"LABEL.TRANSACTION.MODE." + paymentReportDTO.getTransactionMode2(), null,
//					paymentReportDTO.getTransactionMode2(), locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getPayeeName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isLocalPayment())
//				cell.setCellValue(paymentReportDTO.getProxyType());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getBeneficiaryAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isOwnAccountTransferPayment() || paymentReportDTO.isOtherSabbTransferPayment()
//					|| paymentReportDTO.isWps()) {
//				cell.setCellValue(
//						MessageWrapperUtil.wrap(messageSource, "reports.reports.sabb.beneficiary.bank.name", locale));
//			} else {
//				if ("en".equals(locale.getLanguage())) {
//					cell.setCellValue(paymentReportDTO.getBeneficiaryBankName() + ", "
//							+ MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//									"label.payment.country." + paymentReportDTO.getCountryCode(), null,
//									paymentReportDTO.getCountryCode(), locale));
//				} else if ("ar".equals(locale.getLanguage())) {
//					cell.setCellValue(paymentReportDTO.getBeneficiaryBankNameAr() + ", "
//							+ MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//									"label.payment.country." + paymentReportDTO.getCountryCode(), null,
//									paymentReportDTO.getCountryCode(), locale));
//				}
//			}
//
//			// cell.setCellValue(paymentReportDTO.getBeneficiaryBankNameAndCode());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isOverseasPayment())
//				cell.setCellValue(paymentReportDTO.getLocalBankOrIfsc());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFromAccountNo());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!paymentReportDTO.isDebitShow()) {
//				String debitAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getDebitCurrency(),
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getDebitAmount()).orElse("0")));
//				cell.setCellValue(paymentReportDTO.getDebitCurrency() + " " + debitAmount);
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			String transferAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getTransferCurrency(),
//					new BigDecimal(Optional.ofNullable(paymentReportDTO.getTransferAmount()).orElse("0")));
//			cell.setCellValue(paymentReportDTO.getCurrencyCode() + " " + transferAmount);
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!paymentReportDTO.isBaseShow()) {
//				String baseAmount = CurrencyConverterUtils.convertCurrency("SAR",
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getPaymentAmountInBase()).orElse("0")));
//				cell.setCellValue("SAR" + " " + baseAmount);
//			} else
//				cell.setCellValue("-");
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getExchangeRateCal());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			/*
//			 * if (!paymentReportDTO.isIps()) { String feeAmount =
//			 * CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(), new
//			 * BigDecimal(Optional.ofNullable(paymentReportDTO.getFeesAmount()).orElse("0"))
//			 * ); cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount); }
//			 * else { BigDecimal feeVat = new
//			 * BigDecimal(Optional.ofNullable(paymentReportDTO.getFeesAmount()).orElse("0"))
//			 * .add(new
//			 * BigDecimal(Optional.ofNullable(paymentReportDTO.getVat()).orElse("0")));
//			 * String feeAmount =
//			 * CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(),
//			 * feeVat); cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " +
//			 * feeAmount); }
//			 */
//
//			if (paymentReportDTO.isIps() || !paymentReportDTO.isIps()) {
//				BigDecimal feeVat = new BigDecimal(Optional.ofNullable(paymentReportDTO.getFeesAmount()).orElse("0"))
//						.add(new BigDecimal(Optional.ofNullable(paymentReportDTO.getVat()).orElse("0")));
//				String feeAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(), feeVat);
//				if (feeAmount.equalsIgnoreCase("0.00") || StringUtils.isEmpty(feeAmount)) {
//					if (paymentReportDTO.getTransactionTypeCode().equals("OTHER_SABB_ACCOUNT_TRANSFER")
//							|| paymentReportDTO.getTransactionTypeCode().equals("OWN_ACCOUNT_TRF")) {
//						cell.setCellValue("-");
//					} else {
//						cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount);
//					}
//				} else {
//					cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount);
//				}
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isIps() || !paymentReportDTO.isIps()) {
//				String feeAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(),
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getFeesAmount()).orElse("0")));
//				if (feeAmount.equalsIgnoreCase("0.00") || StringUtils.isEmpty(feeAmount)) {
//					if (paymentReportDTO.getTransactionTypeCode().equals("OTHER_SABB_ACCOUNT_TRANSFER")
//							|| paymentReportDTO.getTransactionTypeCode().equals("OWN_ACCOUNT_TRF")) {
//						cell.setCellValue("-");
//					} else {
//						cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount);
//					}
//				} else {
//					cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount);
//				}
//			} else
//				cell.setCellValue("SAR 0.00");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isIps() || !paymentReportDTO.isIps()) {
//				String vat = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(),
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getVat()).orElse("0")));
//				cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + vat);
//				if (vat.equalsIgnoreCase("0.00") || StringUtils.isEmpty(vat)) {
//					if (paymentReportDTO.getTransactionTypeCode().equals("OTHER_SABB_ACCOUNT_TRANSFER")
//							|| paymentReportDTO.getTransactionTypeCode().equals("OWN_ACCOUNT_TRF")) {
//						cell.setCellValue("-");
//					} else {
//						cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + vat);
//					}
//				} else {
//					cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + vat);
//				}
//			} else
//				cell.setCellValue("SAR 0.00");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("OVERSEAS_TRANSFER".equals(paymentReportDTO.getTransactionTypeCode())
//					&& org.apache.commons.lang3.StringUtils.isNotBlank(paymentReportDTO.getChargeTypeCODE())) {
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"label.vendor.charges." + paymentReportDTO.getChargeTypeCODE(), null,
//						paymentReportDTO.getChargeTypeCODE(), locale));
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFxcontractnumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.getDuplicateAcceptanceValue())
//				cell.setCellValue(MessageWrapperUtil.wrap(messageSource, "PAYMENT.REPORT.DUPLICATE.YES", locale));
//			else
//				cell.setCellValue(MessageWrapperUtil.wrap(messageSource, "PAYMENT.REPORT.DUPLICATE.NO", locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForYourAccount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForBeneficiary());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForBeneficiary1());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForBeneficiary2());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("B".equals(paymentReportDTO.getTransactionStatusCode())
//					|| "AUTHORISED".equals(paymentReportDTO.getTransactionStatusCode()))
//				cell.setCellValue(
//						MessageWrapperUtil.wrap(messageSource, "PAYMENT.STATUS.LABEL.To_be_processed_by_Bank", locale));
//			else
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"PAYMENT.STATUS.LABEL." + paymentReportDTO.getTransactionStatusCode(), null,
//						paymentReportDTO.getTransactionStatusCode(), locale));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFileReference());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getBulkFileDescription());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFileStatus());
//			if (paymentReportDTO.isBulk()
//					&& org.apache.commons.lang3.StringUtils.isNotBlank(paymentReportDTO.getFileStatus()))
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"PAYMENT.WPS.STATUS.LABEL." + paymentReportDTO.getFileStatus(), null,
//						paymentReportDTO.getFileStatus(), locale));
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getReferenceNo());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getCoreRefNo());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getTtreference());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getLpreference());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getRtpReferenceNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("en".equals(locale.getLanguage()))
//				cell.setCellValue(paymentReportDTO.getRejectreason());
//			else
//				cell.setCellValue(paymentReportDTO.getRejectreasonar());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getInitiatorUserInfo());
//
////			columnCount++;
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			if (!StringUtils.isEmpty(paymentReportDTO.getInitiatorUserInfo())
////					&& "-".equals(paymentReportDTO.getInitiatorUserInfo())) {
////				String userID = getUserLogin(paymentReportDTO.getCreatedBy());
////				if (!"-".equals(userID))
////					cell.setCellValue(userID + "-" + paymentReportDTO.getInitiationDateTimeAsString());
////				else
////					cell.setCellValue(userID);
////
////			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			if ("-".equals(paymentReportDTO.getInitiatorUserInfo()))
//				cell.setCellValue("-");
//			else
//				cell.setCellValue(StringUtils.isEmpty(paymentReportDTO.getInitiatorChannel()) ? "-"
//						: MessageWrapperUtil.wrap(messageSource,
//								paymentReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB") ? "label.channel.MOBILE"
//										: "label.channel.WEB",
//								locale));
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cellStyle.setWrapText(true);
//			/*
//			 * if (paymentReportDTO.getApproversInfo().startsWith(","))
//			 * cell.setCellValue(paymentReportDTO.getApproversInfo().substring(1).replace(
//			 * ",", ",\n")); else
//			 * cell.setCellValue(paymentReportDTO.getApproversInfo().replace(",", ",\n"));
//			 */
//
//			if (paymentReportDTO.getFinalApproverUserID().equals("-")) {
//				cell.setCellValue("-");
//			} else
//				cell.setCellValue(paymentReportDTO.getFinalApproverUserID());
//
////			columnCount++;
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			if (!StringUtils.isEmpty(paymentReportDTO.getApproversInfo())
////					&& "-".equals(paymentReportDTO.getApproversInfo())) {
////				String userID = getUserLogin(paymentReportDTO.getCreatedBy());
////				if (!"-".equals(userID))
////					cell.setCellValue(userID + "-" + paymentReportDTO.getInitiationDateTimeAsString());
////				else
////					cell.setCellValue(userID);
////
////			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isNoCheckUserInfo()) {
//				cell.setCellValue(StringUtils.isEmpty(paymentReportDTO.getInitiatorChannel()) ? "-"
//						: MessageWrapperUtil.wrap(messageSource,
//								paymentReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB") ? "label.channel.MOBILE"
//										: "label.channel.WEB",
//								locale));
//
//			} else if ("-".equals(paymentReportDTO.getApproversInfo()))
//				cell.setCellValue("-");
//			else
//				cell.setCellValue((StringUtils.isEmpty(paymentReportDTO.getLastApproverChannel())
//						|| paymentReportDTO.getLastApproverChannel().equalsIgnoreCase("-"))
//								? ""
//								: MessageWrapperUtil.wrap(messageSource,
//										paymentReportDTO.getLastApproverChannel().equalsIgnoreCase("MOB")
//												? "label.channel.MOBILE"
//												: "label.channel.WEB",
//										locale));
//
//			rowNum++;
//
//		}
//		return rowNum;
//	}
//
//	private int setEsalReportSummary(Workbook workbook, Sheet sheet, List<EsalpaymentsReportDTO> list, int rowNum,
//			Locale locale) {
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			EsalpaymentsReportDTO esalpaymentsReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getSabbCorpReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getSadadReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getTransReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getCorporateID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getInitiatorofRequest());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getFromCompany());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getFromAccount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					messageSource.getMessage("label.esal.paymenttype." + esalpaymentsReportDTO.getPaymentType(), null,
//							SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getInvoiceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getPaymentdateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getSupplierName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getSupplierID());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getPayerID());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getPaymentAmountAsString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getDueAmountAsString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
////			cell.setCellValue(esalpaymentsReportDTO.getStatusDesc());
//			cell.setCellValue(messageSource.getMessage(
//					"label.esal.status." + esalpaymentsReportDTO.getStatusDesc().replace(" ", "."), null,
//					SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
////
//			/*
//			 * EsalpaymentsReportDTO
//			 * esalReportDTO=reportMapper.getIbMessage(esalpaymentsReportDTO.getStatusDesc()
//			 * ); if(SecurityUtils.getCurrentUser().getLocale().toString()=="en_US"){
//			 * cell.setCellValue(esalReportDTO.getCode() +":"+ esalReportDTO.getIbMessage()
//			 * ); } else { cell.setCellValue(esalReportDTO.getCode() +":"+
//			 * esalReportDTO.getIbMessage_ar() ); }
//			 */
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!"UNDER_PROC".equals(esalpaymentsReportDTO.getStatus())) {
//				if ((SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale().toString() : locale)
//						.equals("en_US")) {
//					cell.setCellValue(esalpaymentsReportDTO.getRejectReason());
//				} else {
//					cell.setCellValue(esalpaymentsReportDTO.getRejectReasoncode_ar());
//				}
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getDateofInitiationAsString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getLastAuthorizer());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(esalpaymentsReportDTO.getDateofauthorizationAsString());
//
//			rowNum++;
//
//		}
//		return rowNum;
//	}
//
//	private int setSadadPaymentsSummary(Workbook workbook, SXSSFSheet sheet, List<SadadPaymentReportDTO> list,
//			int rowNum, Locale locale) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		LOGGER.info("Total Records To Write In Sheet : " + list.size());
//		for (int i = 0; i < list.size(); i++) {
//			SadadPaymentReportDTO sadadPaymentReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getCorpID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getInitiationDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getFinalApproverDateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getPaymentdateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.isAuthenticated()) {
//				cell.setCellValue(
//						messageSource.getMessage("label.sadad.report." + sadadPaymentReportDTO.getPaymentType(), null,
//								SecurityUtils.getCurrentUser().getLocale()));
//			} else {
//				cell.setCellValue(messageSource
//						.getMessage("label.sadad.report." + sadadPaymentReportDTO.getPaymentType(), null, locale));
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getFromCompany());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.isAuthenticated()) {
//				if (SecurityUtils.getCurrentUser().getLanguage().contains("ar")) {
//					if (!StringUtils.isEmpty(sadadPaymentReportDTO.getBillerNameArb()))
//						cell.setCellValue(sadadPaymentReportDTO.getBillerNameArb());
//					else
//						cell.setCellValue(sadadPaymentReportDTO.getBillerName());
//				} else
//					cell.setCellValue(sadadPaymentReportDTO.getBillerName());
//			} else {
//				if (locale.getLanguage().contains("ar")) {
//					if (!StringUtils.isEmpty(sadadPaymentReportDTO.getBillerNameArb()))
//						cell.setCellValue(sadadPaymentReportDTO.getBillerNameArb());
//					else
//						cell.setCellValue(sadadPaymentReportDTO.getBillerName());
//				} else
//					cell.setCellValue(sadadPaymentReportDTO.getBillerName());
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getBillerId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getBillerNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.isAuthenticated()) {
//				cell.setCellValue(messageSource.getMessage(
//						"label.sadad.serviceType.report." + sadadPaymentReportDTO.getServiceType(), null,
//						SecurityUtils.getCurrentUser().getLocale()));
//			} else {
//				cell.setCellValue(messageSource.getMessage(
//						"label.sadad.serviceType.report." + sadadPaymentReportDTO.getServiceType(), null, locale));
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getNickName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getPaymentAmountAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getAccountNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.isAuthenticated()) {
//				cell.setCellValue(
//						messageSource.getMessage("PAYMENT.STATUS.LABEL." + sadadPaymentReportDTO.getTransactionStatus(),
//								null, SecurityUtils.getCurrentUser().getLocale()));
//			} else {
//				cell.setCellValue(messageSource.getMessage(
//						"PAYMENT.STATUS.LABEL." + sadadPaymentReportDTO.getTransactionStatus(), null, locale));
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.isAuthenticated()) {
//				cell.setCellValue((sadadPaymentReportDTO.getDuplicateAcceptance() != null
//						&& sadadPaymentReportDTO.getDuplicateAcceptance().equalsIgnoreCase("Y"))
//								? messageSource.getMessage("PAYMENT.REPORT.DUPLICATE.YES", null,
//										SecurityUtils.getCurrentUser().getLocale())
//								: messageSource.getMessage("PAYMENT.REPORT.DUPLICATE.NO", null,
//										SecurityUtils.getCurrentUser().getLocale()));
//			} else {
//				cell.setCellValue((sadadPaymentReportDTO.getDuplicateAcceptance() != null
//						&& sadadPaymentReportDTO.getDuplicateAcceptance().equalsIgnoreCase("Y"))
//								? messageSource.getMessage("PAYMENT.REPORT.DUPLICATE.YES", null, locale)
//								: messageSource.getMessage("PAYMENT.REPORT.DUPLICATE.NO", null, locale));
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getSadadReferenceNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getApplicationRefNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getTransactionReferenceNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.isAuthenticated()) {
//				cell.setCellValue(
//						(StringUtils.isEmpty(sadadPaymentReportDTO.getApprovalchannel())
//								|| sadadPaymentReportDTO.getApprovalchannel().equalsIgnoreCase("-"))
//										? "-"
//										: messageSource
//												.getMessage(
//														sadadPaymentReportDTO.getApprovalchannel().equalsIgnoreCase(
//																"MOB") ? "label.channel.MOBILE" : "label.channel.WEB",
//														null, SecurityUtils.getCurrentUser().getLocale()));
//			} else {
//				cell.setCellValue(
//						(StringUtils.isEmpty(sadadPaymentReportDTO.getApprovalchannel())
//								|| sadadPaymentReportDTO.getApprovalchannel().equalsIgnoreCase("-"))
//										? "-"
//										: messageSource
//												.getMessage(
//														sadadPaymentReportDTO.getApprovalchannel().equalsIgnoreCase(
//																"MOB") ? "label.channel.MOBILE" : "label.channel.WEB",
//														null, locale));
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!"UNDER_PROC".equals(sadadPaymentReportDTO.getTransactionStatus())) {
//				if (SecurityUtils.isAuthenticated()) {
//					if (SecurityUtils.getCurrentUser().getLanguage().contains("en")) {
//						cell.setCellValue(sadadPaymentReportDTO.getRejectReason());
//					} else
//						cell.setCellValue(sadadPaymentReportDTO.getRejectReasonAR());
//				} else {
//					if ("en".equals(locale.getLanguage())) {
//						cell.setCellValue(sadadPaymentReportDTO.getRejectReason());
//					} else
//						cell.setCellValue(sadadPaymentReportDTO.getRejectReasonAR());
//				}
//			} else
//				cell.setCellValue("-");
////			boolean isEnglish = SecurityUtils.getCurrentUser().isLocaleEnglish();
////			if (isEnglish == true) {
////
////			} else {
////
////			}
////			cell.setCellValue(sadadPaymentReportDTO.getRejectReason());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getInitiatorUserId());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getFinalApproverUserID());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getBulkRefNo());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getBulkFileDescription() != null
//					? sadadPaymentReportDTO.getBulkFileDescription()
//					: "-");
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			if (sadadPaymentReportDTO.getFileStatus() != null) {
//				if (SecurityUtils.isAuthenticated()) {
//					cell.setCellValue(
//							messageSource.getMessage("PAYMENT.STATUS.LABEL." + sadadPaymentReportDTO.getFileStatus(),
//									null, SecurityUtils.getCurrentUser().getLocale()));
//				} else {
//					cell.setCellValue(messageSource
//							.getMessage("PAYMENT.STATUS.LABEL." + sadadPaymentReportDTO.getFileStatus(), null, locale));
//				}
//			} else
//				cell.setCellValue("-");
//
//			if (rowNum % WINDOW_SIZE == 0) {
//				try {
//					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
//				} catch (IOException e) {
//					// e.printStackTrace();
//					LOGGER.info("IOException occurred: {}", e.getMessage());
//
//				}
//			}
//			// Clear the processed data from the list to free up memory
//			if (i >= WINDOW_SIZE) {
//				list.subList(0, Math.min(list.size(), appProperties.getExcelRecordWriteSize())).clear();
//				i = i - appProperties.getExcelRecordWriteSize();
//			}
//			rowNum++;
//
//		}
//		return rowNum;
//
//	}
//
//	private int setLimitAcceptanceReportSummary(Workbook workbook, Sheet sheet, List<LimitAcceptanceDTO> list,
//			int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			LimitAcceptanceDTO limitAcceptanceDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getUserId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getUserName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getCorpId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getCorpName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getLimitConcent());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getConcentDate());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(limitAcceptanceDTO.getMigrationDate());
//
//			rowNum++;
//
//		}
//		return rowNum;
//	}
//
//	// sprint3 - report enhancement - karthi
//	private int setEntitleBankReportSummary(Workbook workbook, Sheet sheet, List<UserEntitlementReportDTO> list,
//			int rowNum) {
//		LOGGER.debug("ReportsExcelGenerator : setEntitleBankReportSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			UserEntitlementReportDTO userEntitlementReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getUserName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getUserProfileName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getDepartment());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getUserLoginStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getRoles());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getModuleTemplateName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getModuleName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getSubModule());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getBusinessFunction());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getPrivilege());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getDtype());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getCreatorId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getCreationDateAndTime());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastModifiedId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastModifierDateAndTime());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastApprovaerId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastApprovaerDateAndTime());
//
//			rowNum++;
//		}
//		LOGGER.debug("ReportsExcelGenerator : setEntitleBankReportSummary : End");
//		return rowNum;
//
//	}
//
//	// sprint3 - report enhancement - karthi
//	private int setEntitleCustReportSummary(Workbook workbook, Sheet sheet, List<UserEntitlementReportDTO> list,
//			int rowNum) {
//		LOGGER.debug("ReportsExcelGenerator : setEntitleCustReportSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			UserEntitlementReportDTO userEntitlementReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getCorpId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getUserName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getUserLoginStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getModuleName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getSubModule());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getBusinessFunction());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getPrivilege());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getModuleTemplateName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getDtype());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getMakerLimit());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getCheckerLimit());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getNoCheckFlag());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getAuthMatrix());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getCreatorId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getCreationDateAndTime());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastModifiedId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastModifierDateAndTime());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastApprovaerId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userEntitlementReportDTO.getLastApprovaerDateAndTime());
//
//			rowNum++;
//		}
//		LOGGER.debug("ReportsExcelGenerator : setEntitleCustReportSummary : End");
//		return rowNum;
//
//	}
//
//	private int setActivityReportSummary(Workbook workbook, SXSSFSheet sheet, List<UserActivityReportDTO> list,
//			int rowNum) {
//		LOGGER.debug("ReportsExcelGenerator : setActivityReportSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//		LOGGER.info("Total Records To Write In Sheet : " + list.size());
//
//		for (int i = 0; i < list.size(); i++) {
//			UserActivityReportDTO userActivityReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getUserID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getUserType());
//
//			if ("BANK".equals(userActivityReportDTO.getUserType())) {
//				columnCount++;
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userActivityReportDTO.getDepartment());
//			}
//
//			if ("CUSTOMER".equals(userActivityReportDTO.getUserType())) {
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userActivityReportDTO.getGroupID());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userActivityReportDTO.getCorporateID());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userActivityReportDTO.getCorpName());
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getModule());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getSubModule());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getBusinessFunction());
//
////useractivity
//			if ("BANK".equals(userActivityReportDTO.getUserType())) {
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(!StringUtils.isEmpty(userActivityReportDTO.getAction())
//						? MessageWrapperUtil.wrapWithDefaultMessage(messageSource, userActivityReportDTO.getAction(),
//								null, userActivityReportDTO.getAction(), new Locale("en", "US"))
//						: "");
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userActivityReportDTO.getCorporateGroupID());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userActivityReportDTO.getCorporateUserID());
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getAccessRights());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getDeviceType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getIpAddress());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userActivityReportDTO.getTransactionRefNo());
//
//			if (rowNum % WINDOW_SIZE == 0) {
//				try {
//					sheet.flushRows(WINDOW_SIZE); // Retain only the last BATCH_SIZE rows in memory
//				} catch (IOException e) {
//					LOGGER.info("IOException occurred: {}", e.getMessage());
//
//					// e.printStackTrace();
//				}
//			}
//			// Clear the processed data from the list to free up memory
//			if (i >= WINDOW_SIZE) {
//				list.subList(0, Math.min(list.size(), appProperties.getExcelRecordWriteSize())).clear();
//				i = i - appProperties.getExcelRecordWriteSize();
//			}
//			rowNum++;
//
//		}
//		LOGGER.debug("ReportsExcelGenerator : setActivityReportSummary : End");
//		return rowNum;
//	}
//
//	private int setMoiPaymentSummary(Workbook workbook, Sheet sheet, List<MOIPaymentReportDTO> list, int rowNum,
//			Locale locale) {
//
//		LOGGER.debug("ReportsExcelGenerator : setUserStatustSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			MOIPaymentReportDTO moiPaymentReportsDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getCorpID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getTransInitiationDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getFinalApproverDateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getPaymentDateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(messageSource.getMessage("label.MOI.report." + moiPaymentReportsDTO.getPaymentType(),
//					null, moiPaymentReportsDTO.getPaymentType(),
//					SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			moiPaymentReportsDTO.setMoiServiceDesc(moiPaymentReportsDTO.getMoiServiceDesc().replace(" ", "_"));
//
//			cell.setCellValue(
//					messageSource.getMessage("label.MOIservice.report." + moiPaymentReportsDTO.getMoiServiceDesc(),
//							null, moiPaymentReportsDTO.getMoiServiceDesc(),
//							SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(messageSource.getMessage("moi.servicetype.label." + moiPaymentReportsDTO.getServiceType(),
//					null, moiPaymentReportsDTO.getServiceType(),
//					SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getBeneficiaryId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getPaymentAmountAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					messageSource.getMessage("PAYMENT.STATUS.LABEL." + moiPaymentReportsDTO.getTransactionStatus(),
//							null, moiPaymentReportsDTO.getTransactionStatus(),
//							SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue((moiPaymentReportsDTO.getDuplicateAcceptance() != null
//					&& moiPaymentReportsDTO.getDuplicateAcceptance().equalsIgnoreCase("Y")) ? messageSource.getMessage(
//							"Label.Duplicate.acceptance.yes", null,
//							SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale)
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getSadadReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getApplicationRefNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getForyouraccount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue((StringUtils.isEmpty(moiPaymentReportsDTO.getApprovalchannel())
//					|| moiPaymentReportsDTO.getApprovalchannel().equalsIgnoreCase("-"))
//							? "-"
//							: messageSource.getMessage(
//									moiPaymentReportsDTO.getApprovalchannel().equalsIgnoreCase("MOB")
//											? "label.channel.MOBILE"
//											: "label.channel.WEB",
//									null, SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale()
//											: locale));
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!"UNDER_PROC".equals(moiPaymentReportsDTO.getTransactionStatus())) {
//				boolean isEnglish = SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().isLocaleEnglish()
//						: locale.getLanguage().equalsIgnoreCase("en") ? Boolean.TRUE : Boolean.FALSE;
//				if (isEnglish == true) {
//					cell.setCellValue(moiPaymentReportsDTO.getRejectreason());
//				} else {
//					cell.setCellValue(moiPaymentReportsDTO.getRejectreasonAR());
//				}
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getTransactionReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getInitiatedBy());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getFinalApproverUserID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getFilerefnumber());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getFileDescription());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(moiPaymentReportsDTO.getFileStatus());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					moiPaymentReportsDTO.getDataField1() != null
//							&& !("null".equals(moiPaymentReportsDTO.getDataField1()))
//									? (messageSource
//											.getMessage(
//													moiPaymentReportsDTO.getDataField1().split(":")[0].replace("#", ""),
//													null,
//													SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser()
//															.getLocale() : locale)
//											+ " : "
//											+ (moiPaymentReportsDTO.getDataField1().split(":").length > 1
//													? moiPaymentReportsDTO.getDataField1().split(":")[1].contains("#")
//															? messageSource.getMessage(
//																	moiPaymentReportsDTO.getDataField1().split(":")[1]
//																			.replace("#", ""),
//																	null,
//																	SecurityUtils.isAuthenticated()
//																			? SecurityUtils.getCurrentUser().getLocale()
//																			: locale)
//															: moiPaymentReportsDTO.getDataField1().split(":")[1]
//													: "-"))
//									: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					moiPaymentReportsDTO.getDataField2() != null
//							&& !("null".equals(moiPaymentReportsDTO.getDataField2()))
//									? (messageSource
//											.getMessage(
//													moiPaymentReportsDTO.getDataField2().split(":")[0].replace("#", ""),
//													null,
//													SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser()
//															.getLocale() : locale)
//											+ " : "
//											+ (moiPaymentReportsDTO.getDataField2().split(":").length > 1
//													? moiPaymentReportsDTO.getDataField2().split(":")[1].contains("#")
//															? messageSource.getMessage(
//																	moiPaymentReportsDTO.getDataField2().split(":")[1]
//																			.replace("#", ""),
//																	null,
//																	SecurityUtils.isAuthenticated()
//																			? SecurityUtils.getCurrentUser().getLocale()
//																			: locale)
//															: moiPaymentReportsDTO.getDataField2().split(":")[1]
//													: "-"))
//									: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					moiPaymentReportsDTO.getDataField3() != null
//							&& !("null".equals(moiPaymentReportsDTO.getDataField3()))
//									? (messageSource
//											.getMessage(
//													moiPaymentReportsDTO.getDataField3().split(":")[0].replace("#", ""),
//													null,
//													SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser()
//															.getLocale() : locale)
//											+ " : "
//											+ (moiPaymentReportsDTO.getDataField3().split(":").length > 1
//													? moiPaymentReportsDTO.getDataField3().split(":")[1].contains("#")
//															? messageSource.getMessage(
//																	moiPaymentReportsDTO.getDataField3().split(":")[1]
//																			.replace("#", ""),
//																	null,
//																	SecurityUtils.isAuthenticated()
//																			? SecurityUtils.getCurrentUser().getLocale()
//																			: locale)
//															: moiPaymentReportsDTO.getDataField3().split(":")[1]
//													: "-"))
//									: "-");
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					moiPaymentReportsDTO.getDataField4() != null
//							&& !("null".equals(moiPaymentReportsDTO.getDataField4()))
//									? (messageSource
//											.getMessage(
//													moiPaymentReportsDTO.getDataField4().split(":")[0].replace("#", ""),
//													null,
//													SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser()
//															.getLocale() : locale)
//											+ " : "
//											+ (moiPaymentReportsDTO.getDataField4().split(":").length > 1
//													? moiPaymentReportsDTO.getDataField4().split(":")[1].contains("#")
//															? messageSource.getMessage(
//																	moiPaymentReportsDTO.getDataField4().split(":")[1]
//																			.replace("#", ""),
//																	null,
//																	SecurityUtils.isAuthenticated()
//																			? SecurityUtils.getCurrentUser().getLocale()
//																			: locale)
//															: moiPaymentReportsDTO.getDataField4().split(":")[1]
//													: "-"))
//									: "-");
//
//			rowNum++;
//
//		}
//		LOGGER.debug("ReportsExcelGenerator : setUserStatustSummary : End");
//		return rowNum;
//	}
//
//	private int setUserStatustSummary(Workbook workbook, Sheet sheet, List<UserStatusReportDTO> list, int rowNum) {
//
//		LOGGER.debug("ReportsExcelGenerator : setUserStatustSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			UserStatusReportDTO userStatusReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getUserID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getUserName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getUserLevel());
//
//			columnCount++;
//
//			/*
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue(userStatusReportDTO.getUserstatus());
//			 *
//			 * columnCount++;
//			 */
//
//			/*
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue(userStatusReportDTO.getStatus()); columnCount++;
//			 */
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getCommonstatus());
//
//			columnCount++;
//
//			if ("CUSTOMER".equals(userStatusReportDTO.getUserType())) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getGroupID());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getCorpID());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getCorpName());
//
//				columnCount++;
//			}
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getCorpContactNo());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getEmailId());
//
//			columnCount++;
//
//			/*
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue(userStatusReportDTO.getCustID());
//			 *
//			 * columnCount++;
//			 */
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getEmployeeNo());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getValidityStartDateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getValidityEndDateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getReportingEmployeeName());
//
//			if ("BANK".equals(userStatusReportDTO.getUserType())) {
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getDepartment());
//
//			}
//
//			if ("CUSTOMER".equals(userStatusReportDTO.getUserType())) {
//
//				columnCount++;
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				if ("A".equals(userStatusReportDTO.getIdTypeCode())
//						|| "B".equals(userStatusReportDTO.getIdTypeCode())) {
//					cell.setCellValue(userStatusReportDTO.getDateOfBirth());
//				} else {
//					String regex = "[0-9]{1,2}(/|-)[0-9]{1,2}(/|-)[0-9]{4}";
//					String result = StringUtils.isEmpty(userStatusReportDTO.getDateOfBirth()) ? ""
//							: userStatusReportDTO.getDateOfBirth().matches(regex) ? userStatusReportDTO.getDateOfBirth()
//									: DateConverterUtils.convertString(userStatusReportDTO.getDateOfBirth());
//					cell.setCellValue(result);
//				}
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getSsoAdmin());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getIdIssuedCountry());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getIdType());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getIdNumber());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getIdExpiryDateAsString());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getIdExpiryStatus());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getMigratedUser());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getCountry());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getCity());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getDesignation());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getLoginSecurity());
//
//				columnCount++;
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getTransactionSecurity());
//
//			}
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getCreatorId());
//
//			columnCount++;
//
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			cell.setCellValue(userStatusReportDTO.getLastSuccessLoginDateAndTimeAsString());
//
////			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getLastSuccessLoginDateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getLastSuccessLoginTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getLastFailedLoginDateAndTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getCreationDateAndTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getLastModifierId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getLastModifierDateAndTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getLastApprovaerId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(userStatusReportDTO.getLastApprovaerDateAndTimeAsString());
//
//			if ("CUSTOMER".equals(userStatusReportDTO.getUserType())) {
//				columnCount++;
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(userStatusReportDTO.getIdHash());
//			}
//
//			rowNum++;
//
//		}
//		LOGGER.debug("ReportsExcelGenerator : setUserStatustSummary : End");
//		return rowNum;
//
//	}
//
//	private int setSecurityBreachSummary(Workbook workbook, Sheet sheet, List<SecurityBreachReportDTO> list,
//			int rowNum) {
//		LOGGER.debug("ReportsExcelGenerator : setSecurityBreachSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			SecurityBreachReportDTO securityBreachReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getUserType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getUserID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getBreachDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getChannel());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getDeviceID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getBrowser());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getiPAddress());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(securityBreachReportDTO.getBreachPage());
//
//			rowNum++;
//
//		}
//		LOGGER.debug("ReportsExcelGenerator : setSecurityBreachSummary : End");
//		return rowNum;
//	}
//
//	private int setTrafficSummary(Workbook workbook, Sheet sheet, List<TrafficReportDTO> list, int rowNum) {
//
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			TrafficReportDTO trafficReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getUserType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getCorpID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getUserID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getSessionLoginTime());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getSessionID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getDeviceType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getDurationinMins());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(trafficReportDTO.getiPAddress());
//
//			rowNum++;
//
//		}
//
//		return rowNum;
//
//	}
//
//	private int setServiceRequestSummary(Workbook workbook, Sheet sheet, List<ServiceRequestReportDTO> list,
//			int rowNum) {
//
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			ServiceRequestReportDTO serviceRequestReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getTransactionRefNo());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getGroupId());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getCorpName());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getsRType());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getAccountNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getStatusCBS());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_CHEQUE.BOOK.REQUEST")
//					|| "MENU.SR_OPEN.NEW.ACCOUNT.REQUEST".equals(serviceRequestReportDTO.getBusinessFunction())
//					|| "MENU.SR_NEW_DEPOSIT_REQUEST_SA".equals(serviceRequestReportDTO.getBusinessFunction())) {
//				if (serviceRequestReportDTO.getStatusCBS().equals("Failed")
//						|| serviceRequestReportDTO.getStatusCBS().equals("Rejected")) {
//					if (org.apache.commons.lang.StringUtils.isNotEmpty(serviceRequestReportDTO.getReasonMessage())) {
//						cell.setCellValue(serviceRequestReportDTO.getReasonMessage());
//					} else {
//						cell.setCellValue(serviceRequestReportDTO.getRequestRemarks());
//
//					}
//
//				}
//			} else
//				cell.setCellValue(serviceRequestReportDTO.getStatusCBS().equals("Failed")
//						? serviceRequestReportDTO.getRequestRemarks()
//						: "-");
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_HISTORICAL_STATEMENT")) {
//				columnCount++;
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(YesNoEnum.Y.name().equals(serviceRequestReportDTO.getDocumentStatus()) ? "Completed"
//						: "In-Progress");
//
//			} else {
//				columnCount++;
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(serviceRequestReportDTO.getDocumentFlag());
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDocumentType());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDate());
//
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_HISTORICAL_STATEMENT")) {
//				columnCount++;
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(serviceRequestReportDTO.getAttributeValue1());
//
//			} else {
//				columnCount++;
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(serviceRequestReportDTO.getStatementPeriod());
//			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getBalanceAsOnDate());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getDepositType());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getCurrency());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getAmount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getInvestmentTerm());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getProfitRate());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getStartDate());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getMaturityOption());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getProfitTransferTo());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getSalePrice());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getPurchasePrize());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getAnnualProfitRate());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getMaturityDate());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getMaturityAmount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getProfitAmount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getAmountOfInvest());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getNewTerm());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getAddAmount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getAddfromAccount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getWithDrawAmount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getDepositField().getWithDrawToaccount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_CHEQUE.BOOK.REQUEST")) {
//				cell.setCellValue("-");
//			} else
//				cell.setCellValue(serviceRequestReportDTO.getAttributeValue3());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getChannel());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_CHEQUE.BOOK.REQUEST")) {
//				cell.setCellValue(serviceRequestReportDTO.getAttributeValue2());
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_CHEQUE.BOOK.REQUEST")) {
//				CommonDTO numberOfRequired = commonMapMapper
//						.getLabelAndDescription(serviceRequestReportDTO.getAttributeValue3());
//				cell.setCellValue(numberOfRequired.getAttribute1());
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_CHEQUE.BOOK.REQUEST")) {
//				CommonDTO region = commonMapMapper.getLabelAndDescription(serviceRequestReportDTO.getAttributeValue5());
//				cell.setCellValue(region.getAttribute1());
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_CHEQUE.BOOK.REQUEST")) {
//				CommonDTO delivermode = commonMapMapper
//						.getLabelAndDescription(serviceRequestReportDTO.getAttributeValue4());
//				cell.setCellValue(delivermode.getAttribute1());
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (serviceRequestReportDTO.getBusinessFunction().equals("MENU.SR_CHEQUE.BOOK.REQUEST")) {
//				CommonDTO branch = commonMapMapper
//						.getBranchRegionLabelAndDescription(serviceRequestReportDTO.getAttributeValue6());
////                cell.setCellValue(branch.getAttribute1());
//				if (branch != null && branch.getAttribute1() != null) {
//					cell.setCellValue(branch.getAttribute1());
//				} else {
//					cell.setCellValue("-");
//				}
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getInitiatorUserID());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getInitiationDateTimeAsString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getApproverID());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getApproveDateAsString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(serviceRequestReportDTO.getAttributeValue13());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(Objects.nonNull(serviceRequestReportDTO.getProcessRemarks())
//					? serviceRequestReportDTO.getProcessRemarks()
//					: "-");
//
//			rowNum++;
//		}
//
//		return rowNum;
//	}
//
//	private int setUsageReportSummary(Workbook workbook, Sheet sheet, List<UsageReportDTO> list, int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			UsageReportDTO usageReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(usageReportDTO.getModule());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(usageReportDTO.getBusinessFunction());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(usageReportDTO.getAddCount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(usageReportDTO.getModCount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(usageReportDTO.getViewCount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(usageReportDTO.getDelCount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(usageReportDTO.getAuthCount());
//
//			rowNum++;
//
//		}
//
//		return rowNum;
//
//	}
//
//	private int setManageQTLSummary(Workbook workbook, Sheet sheet, List<QTLReportDTO> list, int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			QTLReportDTO qtlReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(qtlReportDTO.getCorporate());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(qtlReportDTO.getMaskedAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(qtlReportDTO.getAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(qtlReportDTO.getQuickTransferLimit());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(qtlReportDTO.getBankQuickTransferLimit());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(qtlReportDTO.getStatus());
//
//			rowNum++;
//		}
//
//		return rowNum;
//	}
//
//	private int setNotificationSummary(Workbook workbook, Sheet sheet, List<NotificationReportDTO> list, int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			NotificationReportDTO notificationReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getNotificationID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getSubject());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getUserID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getDateOfActionAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getActionAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (notificationReportDTO.isKycNotification())
//				cell.setCellValue(notificationReportDTO.getSystemID());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getTemplateReference());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getUserIDType());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getUserIDNumber());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getNotificationRemark());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getCreatorID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getModifierID());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(notificationReportDTO.getApproverID());
//
//			rowNum++;
//		}
//		return rowNum;
//	}
//
//	private int setAliasSummary(Workbook workbook, Sheet sheet, List<AccountProxyManagementStatementDTO> list,
//			int rowNum, Locale locale) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			AccountProxyManagementStatementDTO accountProxyManagementStatementDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(accountProxyManagementStatementDTO.getCorporateName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(accountProxyManagementStatementDTO.getAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(accountProxyManagementStatementDTO.getAccountHolderName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
////			cell.setCellValue(accountProxyManagementStatementDTO.getProxyTypeDesciption());
//			cell.setCellValue(messageSource.getMessage(
//					"LABEL.ACCOUNTS.PROXYMANAGEMENT.PROXY.VALUE." + accountProxyManagementStatementDTO
//							.getProxyTypeDesciption().toUpperCase().replace(" ", "_"),
//					null, accountProxyManagementStatementDTO.getProxyTypeDesciption(),
//					SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(accountProxyManagementStatementDTO.getProxyValue());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
////			cell.setCellValue(accountProxyManagementStatementDTO.getStatus());
//			cell.setCellValue(messageSource.getMessage(
//					"label.esal.status." + accountProxyManagementStatementDTO.getStatus().replace(" ", "."), null,
//					accountProxyManagementStatementDTO.getStatus(),
//					SecurityUtils.isAuthenticated() ? SecurityUtils.getCurrentUser().getLocale() : locale));
//
//			rowNum++;
//		}
//
//		return rowNum;
//	}
//
//	private int setBeneficiaryReportSummary(Workbook workbook, Sheet sheet, List<BeneficiaryReportDTO> list,
//			int rowNum) {
//		// TODO Auto-generated method stub
//
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			BeneficiaryReportDTO beneficiaryReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getCorporateID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getTransferType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getBeneficiaryName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getBankName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getBankAddress());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getBankIdentifier());
//
//			columnCount++;
//
//			/*
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue(beneficiaryReportDTO.getStatus()); columnCount++;
//			 */
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getIfscCode());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getBeneficiaryBankCountry());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getBeneficiaryCurrency());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getLocalClearanceValue());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getPurposeofPayment());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getOtherPurpose());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getForYourAccount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getForBeneficiary());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getForBeneficiary2());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getForBeneficiary3());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getPayeeCode());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("Y".equals(beneficiaryReportDTO.getDialerStatus())) {
//				cell.setCellValue("Approved");
//			} else {
//				cell.setCellValue("-");
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getBankStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			String custapprovalstatus = MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"PAYMENT.STATUS.LABEL." + beneficiaryReportDTO.getCustomerApprovalStatus(), null,
//					beneficiaryReportDTO.getCustomerApprovalStatus(),
//					getLocale(SecurityUtils.getCurrentUser().getLanguage()));
//			cell.setCellValue(custapprovalstatus);
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getLastAction());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getAccountVerified());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getInitiatorID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(beneficiaryReportDTO.getApproverUserID());
//
//			rowNum++;
//		}
//
//		return rowNum;
//	}
//
//	private int setGtrfTransactionSummary(Workbook workbook, Sheet sheet, List<GTRFLGSummaryRecordDTO> list,
//			int rowNum) {
//
//		LOGGER.debug("ReportsExcelGenerator : setUserStatustSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			GTRFLGSummaryRecordDTO gtrfLGSummaryRecordDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getCorporate());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getGuaranteeReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getBeneficiaryName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getImportAccount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getGuaranteeAmountCurrency() + " "
//					+ gtrfLGSummaryRecordDTO.getGuaranteeAmount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(DateConverterUtils.convertDateToString(gtrfLGSummaryRecordDTO.getExpiryDate()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getLgStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(gtrfLGSummaryRecordDTO.getChannelStatus());
//
//			columnCount++;
//
//			/*
//			 *
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue( moiPaymentReportsDTO .getDataField3() != null ?
//			 * (messageSource.getMessage(moiPaymentReportsDTO.getDataField3().split(":")[0]
//			 * .replace("#", ""), null, SecurityUtils.getCurrentUser().getLocale()) + " : "
//			 * + (moiPaymentReportsDTO.getDataField3().split(":")[1].contains("#") ?
//			 * messageSource.getMessage( moiPaymentReportsDTO.getDataField3().split(":")[1]
//			 * .replace("#", ""), null, SecurityUtils.getCurrentUser().getLocale()) :
//			 * moiPaymentReportsDTO.getDataField3().split(":")[1])) : "-"); columnCount++;
//			 *
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue( moiPaymentReportsDTO .getDataField4() != null ?
//			 * (messageSource.getMessage(moiPaymentReportsDTO.getDataField4().split(":")[0]
//			 * .replace("#", ""), null, SecurityUtils.getCurrentUser().getLocale()) + " : "
//			 * + (moiPaymentReportsDTO.getDataField4().split(":")[1].contains("#") ?
//			 * messageSource.getMessage( moiPaymentReportsDTO.getDataField4().split(":")[1]
//			 * .replace("#", ""), null, SecurityUtils.getCurrentUser().getLocale()) :
//			 * moiPaymentReportsDTO.getDataField4().split(":")[1])) : "-");
//			 *
//			 * rowNum++;
//			 */
//
//			rowNum++;
//
//		}
//		LOGGER.debug("ReportsExcelGenerator : setUserStatustSummary : End");
//		return rowNum;
//	}
//
//	public Locale getLocale(String lang) {
//		String[] language = lang.split("_");
//		if (language.length > 1) {
//			return new Locale(language[0], language[1]);
//		} else {
//			return new Locale("en", "US");
//		}
//	}
//
//	private int setPaymentExceptionReportSummary(Workbook workbook, Sheet sheet, List<PaymentReportDTO> list,
//			int rowNum, Boolean exceptionReportEOD) {
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			PaymentReportDTO paymentReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (exceptionReportEOD)
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"PAYMENT.STATUS.EXCEPTION.TYPE." + paymentReportDTO.getExceptionType(), null,
//						paymentReportDTO.getExceptionType(), getLocale("en_US")));
//			else
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"PAYMENT.STATUS.EXCEPTION.TYPE." + paymentReportDTO.getExceptionType(), null,
//						paymentReportDTO.getExceptionType(), SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getGroupID());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getCorpID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getInitiationDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isNoCheckUserInfo())
//				cell.setCellValue(paymentReportDTO.getInitiationDateTimeAsString());
//			else
//				cell.setCellValue(paymentReportDTO.getAppovedDateString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getValueDateString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getExecutionateString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFileStatus() != null ? MessageWrapperUtil.wrapWithDefaultMessage(
//					messageSource, "PAYMENT.WPS.STATUS.LABEL." + paymentReportDTO.getFileStatus(), null,
//					paymentReportDTO.getFileStatus(), getLocale("en_US")) : "-");
//			// cell.setCellValue(paymentReportDTO.getTransactionType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isLocalPayment())
//				cell.setCellValue(paymentReportDTO.getTransactionSubType());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getTransactionModeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getTransactionMode2());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getPayeeName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isLocalPayment())
//				cell.setCellValue(paymentReportDTO.getProxyType());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isOwnAccountTransferPayment() || paymentReportDTO.isOtherSabbTransferPayment()
//					|| paymentReportDTO.isWps()) {
//				cell.setCellValue(MessageWrapperUtil.wrap(messageSource, "reports.reports.sabb.beneficiary.bank.name",
//						getLocale("en_US")));
//			} else {
//				if ("en".equals(getLocale("en_US"))) {
//					cell.setCellValue(paymentReportDTO.getBeneficiaryBankName() + ", "
//							+ MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//									"label.payment.country." + paymentReportDTO.getCountryCode(), null,
//									paymentReportDTO.getCountryCode(), getLocale("en_US")));
//				} else if ("ar".equals(getLocale("en_US"))) {
//					cell.setCellValue(paymentReportDTO.getBeneficiaryBankNameAr() + ", "
//							+ MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//									"label.payment.country." + paymentReportDTO.getCountryCode(), null,
//									paymentReportDTO.getCountryCode(), getLocale("en_US")));
//				}
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getBeneficiaryBankNameAndCode());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isOverseasPayment())
//				cell.setCellValue(paymentReportDTO.getLocalBankOrIfsc());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFromAccountNo());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!paymentReportDTO.isDebitShow()) {
//				String debitAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getDebitCurrency(),
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getDebitAmount()).orElse("0")));
//				cell.setCellValue(paymentReportDTO.getDebitCurrency() + " " + debitAmount);
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			String transferAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getTransferCurrency(),
//					new BigDecimal(Optional.ofNullable(paymentReportDTO.getTransferAmount()).orElse("0")));
//			cell.setCellValue(paymentReportDTO.getCurrencyCode() + " " + transferAmount);
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!paymentReportDTO.isBaseShow()) {
//				String baseAmount = CurrencyConverterUtils.convertCurrency("SAR",
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getPaymentAmountInBase()).orElse("0")));
//				cell.setCellValue("SAR" + " " + baseAmount);
//			} else
//				cell.setCellValue("-");
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getExchangeRateCal());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!paymentReportDTO.isIps()) {
//				String feeAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(),
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getFeesAmount()).orElse("0")));
//				cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount);
//			} else {
//				BigDecimal feeVat = new BigDecimal(Optional.ofNullable(paymentReportDTO.getFeesAmount()).orElse("0"))
//						.add(new BigDecimal(Optional.ofNullable(paymentReportDTO.getVat()).orElse("0")));
//				String feeAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(), feeVat);
//				cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount);
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isIps()) {
//				String feeAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(),
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getFeesAmount()).orElse("0")));
//				cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + feeAmount);
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isIps()) {
//				String vatAmount = CurrencyConverterUtils.convertCurrency(paymentReportDTO.getFeeCurrency(),
//						new BigDecimal(Optional.ofNullable(paymentReportDTO.getVat()).orElse("0")));
//				cell.setCellValue(paymentReportDTO.getFeeCurrency() + " " + vatAmount);
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isOverseasPayment())
//				cell.setCellValue(paymentReportDTO.getChargeType());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFxcontractnumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.getDuplicateAcceptanceValue())
//				cell.setCellValue("Yes");
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForYourAccount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForBeneficiary());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForBeneficiary1());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getForBeneficiary2());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("B".equals(paymentReportDTO.getTransactionStatusCode())
//					|| "AUTHORISED".equals(paymentReportDTO.getTransactionStatusCode()))
//				cell.setCellValue("To be processed by Bank");
//			else
//				cell.setCellValue(paymentReportDTO.getTransactionStatus());
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getFileReference());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getBulkFileDescription());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (paymentReportDTO.isBulk()
//					&& org.apache.commons.lang3.StringUtils.isNotBlank(paymentReportDTO.getFileStatus()))
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"PAYMENT.WPS.STATUS.LABEL." + paymentReportDTO.getFileStatus(), null,
//						paymentReportDTO.getFileStatus(), getLocale("en_US")));
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getReferenceNo());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getCoreRefNo());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getRejectreason());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(paymentReportDTO.getInitiatorUserInfo());
//
////			columnCount++;
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			if (!StringUtils.isEmpty(paymentReportDTO.getInitiatorUserInfo())
////					&& "-".equals(paymentReportDTO.getInitiatorUserInfo())) {
////				String userID = getUserLogin(paymentReportDTO.getCreatedBy());
////				if (!"-".equals(userID))
////					cell.setCellValue(userID + "-" + paymentReportDTO.getInitiationDateTimeAsString());
////				else
////					cell.setCellValue(userID);
////
////			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (exceptionReportEOD) {
//				if ("-".equals(paymentReportDTO.getInitiatorUserInfo()))
//					cell.setCellValue("-");
//				else
//					cell.setCellValue(StringUtils.isEmpty(paymentReportDTO.getInitiatorChannel()) ? "-"
//							: MessageWrapperUtil.wrap(messageSource,
//									paymentReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB")
//											? "label.channel.MOBILE"
//											: "label.channel.WEB",
//									getLocale("en_US")));
//
//			} else {
//				if ("-".equals(paymentReportDTO.getInitiatorUserInfo()))
//					cell.setCellValue("-");
//				else
//					cell.setCellValue(StringUtils.isEmpty(paymentReportDTO.getInitiatorChannel()) ? "-"
//							: MessageWrapperUtil.wrap(messageSource,
//									paymentReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB")
//											? "label.channel.MOBILE"
//											: "label.channel.WEB",
//									SecurityUtils.getCurrentUser().getLocale()));
//
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cellStyle.setWrapText(true);
//			if (paymentReportDTO.getApproversInfo().startsWith(","))
//				cell.setCellValue(paymentReportDTO.getApproversInfo().substring(1).replace(",", ",\n"));
//			else
//				cell.setCellValue(paymentReportDTO.getApproversInfo().replace(",", ",\n"));
//
////			columnCount++;
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			if (!StringUtils.isEmpty(paymentReportDTO.getApproversInfo())
////					&& "-".equals(paymentReportDTO.getApproversInfo())) {
////				String userID = getUserLogin(paymentReportDTO.getCreatedBy());
////				if (!"-".equals(userID))
////					cell.setCellValue(userID + "-" + paymentReportDTO.getInitiationDateTimeAsString());
////				else
////					cell.setCellValue(userID);
////
////			}
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			if (exceptionReportEOD) {
//				if (paymentReportDTO.isNoCheckUserInfo()) {
//					cell.setCellValue(StringUtils.isEmpty(paymentReportDTO.getInitiatorChannel()) ? "-"
//							: MessageWrapperUtil.wrap(messageSource,
//									paymentReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB")
//											? "label.channel.MOBILE"
//											: "label.channel.WEB",
//									getLocale("en_US")));
//				} else
//					cell.setCellValue((StringUtils.isEmpty(paymentReportDTO.getLastApproverChannel())
//							|| paymentReportDTO.getLastApproverChannel().equalsIgnoreCase("-"))
//									? "-"
//									: MessageWrapperUtil.wrap(messageSource,
//											paymentReportDTO.getLastApproverChannel().equalsIgnoreCase("MOB")
//													? "label.channel.MOBILE"
//													: "label.channel.WEB",
//											getLocale("en_US")));
//			} else {
//				if (paymentReportDTO.isNoCheckUserInfo()) {
//					cell.setCellValue(StringUtils.isEmpty(paymentReportDTO.getInitiatorChannel()) ? "-"
//							: MessageWrapperUtil.wrap(messageSource,
//									paymentReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB")
//											? "label.channel.MOBILE"
//											: "label.channel.WEB",
//									SecurityUtils.getCurrentUser().getLocale()));
//				} else if ("-".equals(paymentReportDTO.getApproversInfo()))
//					cell.setCellValue("-");
//				else
//					cell.setCellValue((StringUtils.isEmpty(paymentReportDTO.getLastApproverChannel())
//							|| paymentReportDTO.getLastApproverChannel().equalsIgnoreCase("-"))
//									? "-"
//									: MessageWrapperUtil.wrap(messageSource,
//											paymentReportDTO.getLastApproverChannel().equalsIgnoreCase("MOB")
//													? "label.channel.MOBILE"
//													: "label.channel.WEB",
//											SecurityUtils.getCurrentUser().getLocale()));
//
//			}
//
//			rowNum++;
//
//		}
//		return rowNum;
//	}
//
//	private int setSIReportSummary(Workbook workbook, Sheet sheet, List<StandingInstructionReportDTO> list,
//			int rowNum) {
//		// TODO Auto-generated method stub
//
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			StandingInstructionReportDTO siReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getCorporateID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getTransferType());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getPaymentInitiationDateTimeAsString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getTransferMode());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getFrequency());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getNumberOfTransfer());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getFromAccount());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getToAccount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getBeneficiaryName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getForYourAccount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getBankReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (siReportDTO.getFexContractNumber() != null && siReportDTO.getFexContractNumber() != "")
//				cell.setCellValue(siReportDTO.getFexContractNumber());
//			else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getBankStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			String custapprovalstatus = null;
//			if (siReportDTO.getCustomerApprovalStatus() == null || siReportDTO.getCustomerApprovalStatus() == "")
//				custapprovalstatus = "-";
//			else
//				custapprovalstatus = MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"REPORT.SI.STATUS.LABEL." + siReportDTO.getCustomerApprovalStatus(), null,
//						siReportDTO.getCustomerApprovalStatus(),
//						getLocale(SecurityUtils.getCurrentUser().getLanguage()));
//			cell.setCellValue(custapprovalstatus);
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getLastAction());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(siReportDTO.getInitiatorId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (siReportDTO.getApproverUserID().startsWith(","))
//				cell.setCellValue(siReportDTO.getApproverUserID().substring(1).replace(",", ",\n"));
//			else
//				cell.setCellValue(siReportDTO.getApproverUserID().replace(",", ",\n"));
//
//			rowNum++;
//		}
//
//		return rowNum;
//	}
//
//	private int setReceivedRequestSummary(Workbook workbook, Sheet sheet, List<RTPReceivedRequestReportDTO> list,
//			int rowNum, Locale locale) {
//		// TODO Auto-generated method stub
//
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			RTPReceivedRequestReportDTO receivedRequestReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getCorporateDesc());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getRequestInitiationDateTimeAsString());
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getReceivedRequestDateString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getExpiryDateString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getPaidDateString());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getRtpReferenceNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getRequestorName());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getRequestorAccountNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.isAuthenticated()) {
//				if (SecurityUtils.getCurrentUser().getLanguage().contains("en")) {
//					cell.setCellValue(receivedRequestReportDTO.getRequestorBankName());
//				} else
//					cell.setCellValue(receivedRequestReportDTO.getRequestorBankNameAr());
//			} else {
//				if ("en".equals(locale.getLanguage())) {
//					cell.setCellValue(receivedRequestReportDTO.getRequestorBankName());
//				} else
//					cell.setCellValue(receivedRequestReportDTO.getRequestorBankNameAr());
//			}
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getDebitAccountNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			String debitAmount = CurrencyConverterUtils.convertCurrency(receivedRequestReportDTO.getCurrency(),
//					new BigDecimal(Optional.ofNullable(receivedRequestReportDTO.getRequestAmount()).orElse("0")));
//			cell.setCellValue(receivedRequestReportDTO.getCurrency() + " " + debitAmount);
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("PAID".equals(receivedRequestReportDTO.getStatusCode())
//					|| "REJECTED".equals(receivedRequestReportDTO.getStatusCode())
//					|| "ACCEPTED".equals(receivedRequestReportDTO.getStatusCode())) {
//				BigDecimal feeVat = new BigDecimal(
//						Optional.ofNullable(receivedRequestReportDTO.getFeesAmount()).orElse("0"))
//								.add(new BigDecimal(
//										Optional.ofNullable(receivedRequestReportDTO.getVatAmount()).orElse("0")));
//				String feeVatAmount = CurrencyConverterUtils.convertCurrency("SAR", feeVat);
//				cell.setCellValue("SAR" + " " + feeVatAmount);
//			} else
//				cell.setCellValue("-");
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("PAID".equals(receivedRequestReportDTO.getStatusCode())
//					|| "REJECTED".equals(receivedRequestReportDTO.getStatusCode())
//					|| "ACCEPTED".equals(receivedRequestReportDTO.getStatusCode())) {
//				String feeAmount = CurrencyConverterUtils.convertCurrency("SAR",
//						new BigDecimal(Optional.ofNullable(receivedRequestReportDTO.getFeesAmount()).orElse("0")));
//				cell.setCellValue("SAR" + " " + feeAmount);
//			} else
//				cell.setCellValue("-");
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("PAID".equals(receivedRequestReportDTO.getStatusCode())
//					|| "REJECTED".equals(receivedRequestReportDTO.getStatusCode())
//					|| "ACCEPTED".equals(receivedRequestReportDTO.getStatusCode())) {
//				String vatAmount = CurrencyConverterUtils.convertCurrency("SAR",
//						new BigDecimal(Optional.ofNullable(receivedRequestReportDTO.getVatAmount()).orElse("0")));
//				cell.setCellValue("SAR" + " " + vatAmount);
//			} else
//				cell.setCellValue("-");
////			columnCount++;
////
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			cell.setCellValue(receivedRequestReportDTO.getForYourAccount());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getRecipientRemark());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//
//			if (SecurityUtils.isAuthenticated()) {
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"LABEL.REC." + receivedRequestReportDTO.getStatusCode(), null,
//						receivedRequestReportDTO.getStatusCode(), SecurityUtils.getCurrentUser().getLocale()));
//			} else {
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"LABEL.REC." + receivedRequestReportDTO.getStatusCode(), null,
//						receivedRequestReportDTO.getStatusCode(), locale));
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getTransactionReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getCoreReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if ("EXPIRED".equals(receivedRequestReportDTO.getStatusCode())
//					|| "REJECTED".equals(receivedRequestReportDTO.getStatusCode())
//					|| "PENDING_AUTH".equals(receivedRequestReportDTO.getStatusCode())) {
//				if (SecurityUtils.isAuthenticated()) {
//					if (SecurityUtils.getCurrentUser().getLanguage().contains("en")) {
//						cell.setCellValue(receivedRequestReportDTO.getRejectReason());
//					} else
//						cell.setCellValue(receivedRequestReportDTO.getRejectReasonAr());
//				} else {
//					if ("en".equals(locale.getLanguage())) {
//						cell.setCellValue(receivedRequestReportDTO.getRejectReason());
//					} else
//						cell.setCellValue(receivedRequestReportDTO.getRejectReasonAr());
//				}
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(receivedRequestReportDTO.getInitiatorUserInfo());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (org.apache.commons.lang3.StringUtils.isNotBlank(receivedRequestReportDTO.getInitiatorUserInfo())) {
//				if (SecurityUtils.isAuthenticated()) {
//					cell.setCellValue(StringUtils.isEmpty(receivedRequestReportDTO.getInitiatorChannel()) ? "-"
//							: MessageWrapperUtil.wrap(messageSource,
//									receivedRequestReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB")
//											? "label.channel.MOBILE"
//											: "label.channel.WEB",
//									SecurityUtils.getCurrentUser().getLocale()));
//				} else {
//					cell.setCellValue(StringUtils.isEmpty(receivedRequestReportDTO.getInitiatorChannel()) ? "-"
//							: MessageWrapperUtil.wrap(messageSource,
//									receivedRequestReportDTO.getInitiatorChannel().equalsIgnoreCase("MOB")
//											? "label.channel.MOBILE"
//											: "label.channel.WEB",
//									locale));
//				}
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!"PENDING_AUTH".equals(receivedRequestReportDTO.getStatusCode())) {
//				if (receivedRequestReportDTO.getApproverInfo().startsWith(","))
//					cell.setCellValue(receivedRequestReportDTO.getApproverInfo().substring(1).replace(",", ",\n"));
//				else
//					cell.setCellValue(receivedRequestReportDTO.getApproverInfo().replace(",", ",\n"));
//			} else
//				cell.setCellValue("-");
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (!"PENDING_AUTH".equals(receivedRequestReportDTO.getStatusCode())) {
//				if (!"-".equals(receivedRequestReportDTO.getApproverInfo())) {
//					if (SecurityUtils.isAuthenticated()) {
//						cell.setCellValue(StringUtils.isEmpty(receivedRequestReportDTO.getApproverChannel()) ? "-"
//								: MessageWrapperUtil.wrap(messageSource,
//										receivedRequestReportDTO.getApproverChannel().equalsIgnoreCase("MOB")
//												? "label.channel.MOBILE"
//												: "label.channel.WEB",
//										SecurityUtils.getCurrentUser().getLocale()));
//					} else {
//						cell.setCellValue(StringUtils.isEmpty(receivedRequestReportDTO.getApproverChannel()) ? "-"
//								: MessageWrapperUtil.wrap(messageSource,
//										receivedRequestReportDTO.getApproverChannel().equalsIgnoreCase("MOB")
//												? "label.channel.MOBILE"
//												: "label.channel.WEB",
//										locale));
//					}
//				} else
//					cell.setCellValue("-");
//			} else
//				cell.setCellValue("-");
//			rowNum++;
//		}
//
//		return rowNum;
//	}
//
//	private int setEFMReportSummary(Workbook workbook, Sheet sheet, List<EfmDetailReportDTO> list, int rowNum) {
//
//		LOGGER.debug("ReportsExcelGenerator : setEFMReportSummary : Enter");
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//			EfmDetailReportDTO efmDetailReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getEventDateTime());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getCorporateId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getUserId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getChannel());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			try {
//				cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//						"Label.efm." + efmDetailReportDTO.getEventType(), null, efmDetailReportDTO.getEventType(),
//						SecurityUtils.getCurrentUser().getLocale()));
//			} catch (Exception e) {
//
//				cell.setCellValue(efmDetailReportDTO.getEventType());
//
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(messageSource.getMessage("label.efm." + efmDetailReportDTO.getRequestType(), null,
//					SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != efmDetailReportDTO.getChannelReferenceNumber()
//					? efmDetailReportDTO.getChannelReferenceNumber()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getEfmStatus());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != efmDetailReportDTO.getRejectReason() ? efmDetailReportDTO.getRejectReason() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getDeviceIpAddress());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getSessionId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != efmDetailReportDTO.getGeoLocation() ? efmDetailReportDTO.getGeoLocation() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(efmDetailReportDTO.getDeviceId());
//
//			columnCount++;
//
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			cell.setCellValue(null!=efmDetailReportDTO.getBeforeChange()?efmDetailReportDTO.getBeforeChange():"-");
////
////			columnCount++;
////
////			cell = row.createCell(columnCount);
////			cell.setCellStyle(cellStyle);
////			cell.setCellValue(null!=efmDetailReportDTO.getAfterChange()?efmDetailReportDTO.getAfterChange():"-");
////
////			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != efmDetailReportDTO.getLimitType() ? efmDetailReportDTO.getLimitType() : "-");
//
//			columnCount++;
//
//			rowNum++;
//
//		}
//		LOGGER.debug("ReportsExcelGenerator : setEFMReportSummary : End");
//		return rowNum;
//	}
//
//	public static String formatDate(String inputDateStr, String inputPattern, String outputPattern) {
//		return Optional.ofNullable(inputDateStr).map(dateStr -> {
//			try {
//				SimpleDateFormat inputDateFormat = new SimpleDateFormat(inputPattern);
//				java.util.Date date = inputDateFormat.parse(dateStr);
//				SimpleDateFormat outputDateFormat = new SimpleDateFormat(outputPattern);
//				return outputDateFormat.format(date);
//			} catch (ParseException e) {
//				// e.printStackTrace(); // Commented out the stack trace printing
//				LOGGER.info("ParseException occurred: " + e.getMessage());
//				return null;
//			}
//
//		}).orElse("-");
//	}
//
//	private int downloadInactiveUserException(Workbook workbook, Sheet sheet, List<InactiveUserExceptionReportDTO> list,
//			int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			InactiveUserExceptionReportDTO InactiveUserExceptionReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(InactiveUserExceptionReportDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(InactiveUserExceptionReportDTO.getCompany());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(InactiveUserExceptionReportDTO.getUserID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(InactiveUserExceptionReportDTO.getGovernmentIDType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(InactiveUserExceptionReportDTO.getiDNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(InactiveUserExceptionReportDTO.getNoOfCommunications());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(formatDate(InactiveUserExceptionReportDTO.getFirstCommunicationDate().substring(0, 10),
//					"yyyy-MM-dd", "dd/MM/yyyy"));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(formatDate(InactiveUserExceptionReportDTO.getLastCommunicationDate().substring(0, 10),
//					"yyyy-MM-dd", "dd/MM/yyyy"));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			String RegistrationDate = Optional
//					.ofNullable(formatDate(InactiveUserExceptionReportDTO.getRegistrationDate(), "yyyy-MM-dd",
//							"dd/MM/yyyy"))
//					.filter(date1 -> date1.length() >= 10).map(date1 -> date1.substring(0, 10)).orElse("-");
//			cell.setCellValue(RegistrationDate);
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			String inactiveDate = Optional
//					.ofNullable(
//							formatDate(InactiveUserExceptionReportDTO.getInactiveDate(), "yyyy-MM-dd", "dd/MM/yyyy"))
//					.filter(date2 -> date2.length() >= 10).map(date2 -> date2.substring(0, 10)).orElse("-");
//			cell.setCellValue(inactiveDate);
//			columnCount++;
//
//			rowNum++;
//
//		}
//		return rowNum;
//	}
//
//	private int setSadadAggregatorPaymentsSummary(Workbook workbook, Sheet sheet, List<SadadPaymentReportDTO> list,
//			int rowNum) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		for (int i = 0; i < list.size(); i++) {
//			SadadPaymentReportDTO sadadPaymentReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getGroupID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getCorpID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getInitiationDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getFinalApproverDateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getPaymentdateAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(messageSource.getMessage("label.sadad.report." + sadadPaymentReportDTO.getPaymentType(),
//					null, SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getFromCompany());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (SecurityUtils.getCurrentUser().getLanguage().contains("ar")) {
//				if (!StringUtils.isEmpty(sadadPaymentReportDTO.getBillerNameArb()))
//					cell.setCellValue(
//							sadadPaymentReportDTO.getBillerId() + ":" + sadadPaymentReportDTO.getBillerNameArb());
//				else
//					cell.setCellValue(
//							sadadPaymentReportDTO.getBillerId() + ":" + sadadPaymentReportDTO.getBillerName());
//			} else
//				cell.setCellValue(sadadPaymentReportDTO.getBillerId() + ":" + sadadPaymentReportDTO.getBillerName());
//
//			columnCount++;
//
//			// sadadPaymentReportDTO.getBillerId()+":"+
//			/*
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue(sadadPaymentReportDTO.getBillerId());
//			 *
//			 * columnCount++;
//			 */
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getBillerNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getServiceType());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getNickName());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getPaymentAmountAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getAccountNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					messageSource.getMessage("PAYMENT.STATUS.LABEL." + sadadPaymentReportDTO.getTransactionStatus(),
//							null, SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue((sadadPaymentReportDTO.getDuplicateAcceptance() != null
//					&& sadadPaymentReportDTO.getDuplicateAcceptance().equalsIgnoreCase("Y"))
//							? messageSource.getMessage("PAYMENT.REPORT.DUPLICATE.YES", null,
//									SecurityUtils.getCurrentUser().getLocale())
//							: messageSource.getMessage("PAYMENT.REPORT.DUPLICATE.NO", null,
//									SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getSadadReferenceNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getApplicationRefNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getTransactionReferenceNumber());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					(StringUtils.isEmpty(sadadPaymentReportDTO.getApprovalchannel())
//							|| sadadPaymentReportDTO.getApprovalchannel().equalsIgnoreCase("-"))
//									? "-"
//									: messageSource.getMessage(
//											sadadPaymentReportDTO.getApprovalchannel().equalsIgnoreCase("MOB")
//													? "label.channel.MOBILE"
//													: "label.channel.WEB",
//											null, SecurityUtils.getCurrentUser().getLocale()));
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			boolean isEnglish = SecurityUtils.getCurrentUser().isLocaleEnglish();
//			if (isEnglish == true) {
//				cell.setCellValue(sadadPaymentReportDTO.getRejectReason());
//			} else {
//				cell.setCellValue(sadadPaymentReportDTO.getRejectReasonAR());
//			}
////			cell.setCellValue(sadadPaymentReportDTO.getRejectReason());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getInitiatorUserId());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(sadadPaymentReportDTO.getFinalApproverUserID());
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			// cell.setCellValue(sadadPaymentReportDTO.getBulkRefNo());
//			cell.setCellValue("NA");
//
//			columnCount++;
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			// cell.setCellValue(sadadPaymentReportDTO.getBulkFileDescription() != null
//			// ? sadadPaymentReportDTO.getBulkFileDescription()
//			// : "-");
//			cell.setCellValue("NA");
////			columnCount++;
//			/*
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue(sadadPaymentReportDTO.getFileStatus());
//			 */
//			rowNum++;
//
//		}
//		return rowNum;
//
//	}
//
//	private int setCustFeedBackReportSummary(Workbook workbook, Sheet sheet, List<CustomerFeedBackReportDTO> list,
//			int rowNum, Integer maxQuestionCount) {
//		CellStyle cellStyle = getCellStyle(workbook);
//		CellStyle starStyle = getStarCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			CustomerFeedBackReportDTO customerFeedBackReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(customerFeedBackReportDTO.getFeedbackDateTimeAsString());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(customerFeedBackReportDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (customerFeedBackReportDTO.getCorporateId() != null)
//				cell.setCellValue(customerFeedBackReportDTO.getCorporateId());
//			else {
//				cell.setCellValue("-");
//
//			}
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(customerFeedBackReportDTO.getUserId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(customerFeedBackReportDTO.getBusinessFunction());
//
//			columnCount++;
//
//			List<CustomerFeedBackReportDTO.QuestionRatingDTO> questionRatingDTOList = customerFeedBackReportDTO
//					.getQuestionRatings();
//
//			// Filter out QuestionRatingDTO objects where questionType is not "O"
//			List<CustomerFeedBackReportDTO.QuestionRatingDTO> questionRatingDTOListFiltered = new ArrayList<>();
//
//			for (CustomerFeedBackReportDTO.QuestionRatingDTO questionRating : questionRatingDTOList) {
//				if (questionRating.getQuestionType().equals("Q")) {
//					questionRatingDTOListFiltered.add(questionRating);
//				}
//			}
//
//			for (int j = 0; j < maxQuestionCount; j++) {
//				if (j >= questionRatingDTOListFiltered.size()) {
//					cell = row.createCell(columnCount++);
//					cell.setCellStyle(cellStyle);
//					cell.setCellValue("-"); // Empty value for question
//					cell = row.createCell(columnCount++);
//					cell.setCellStyle(cellStyle);
//					cell.setCellValue("-"); // Empty value for rating
//				} else {
//					CustomerFeedBackReportDTO.QuestionRatingDTO questionRating = questionRatingDTOListFiltered.get(j);
//					// Populate question and rating values based on questionType
//					cell = row.createCell(columnCount++);
//					cell.setCellStyle(cellStyle);
//					cell.setCellValue(questionRating.getQuestion()); // Question value
//
//					Integer ratingValue = Integer.parseInt(questionRating.getRatingValue());
//					String stars = null;
//					if (ratingValue != null) {
//						stars = generateStars(ratingValue);
//					}
//
//					cell = row.createCell(columnCount++);
//					cell.setCellStyle(cellStyle);
//					cell.setCellValue(ratingValue); // Rating value
//				}
//			}
//
//			// Overall rating
//			for (int k = 0; k < questionRatingDTOList.size(); k++) {
//				CustomerFeedBackReportDTO.QuestionRatingDTO questionRating = questionRatingDTOList.get(k);
//
//				if (questionRating.getQuestionType().equals("O")) {
//					Integer ratingValue = Integer.parseInt(questionRating.getRatingValue());
//					String stars = null;
//					if (ratingValue != null) {
//						stars = generateStars(ratingValue);
//					}
//					// If questionType is "O" show only rating
//					cell = row.createCell(columnCount++);
//					cell.setCellStyle(cellStyle);
//					cell.setCellValue(ratingValue); // Rating value
//				}
//			}
//
//			/*
//			 * // Create stars based on ratingValue Integer ratingValue =
//			 * customerFeedBackReportDTO.getRatingValue(); String stars=null;
//			 * if(ratingValue!=null) { stars = generateStars(ratingValue);
//			 * 
//			 * // Set stars in the cell with the custom style cell =
//			 * row.createCell(columnCount); cell.setCellValue(stars);
//			 * cell.setCellStyle(starStyle);
//			 * 
//			 * columnCount++;
//			 * 
//			 * }else { cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue("N/A"); columnCount++;
//			 * 
//			 * }
//			 */
//			// Feedback Question
//			Long count = questionRatingDTOList.stream().filter(s -> "C".equals(s.getQuestionType())).count();
//			if (count > 0) {
//				for (int l = 0; l < questionRatingDTOList.size(); l++) {
//					CustomerFeedBackReportDTO.QuestionRatingDTO questionRating = questionRatingDTOList.get(l);
//
//					if (questionRating.getQuestionType().equals("C")) {
//						if (Objects.nonNull(questionRating.getQuestion())) {
//							cell = row.createCell(columnCount++);
//							cell.setCellStyle(cellStyle);
//							cell.setCellValue(questionRating.getQuestion()); // Question value
//						} else {
//							cell = row.createCell(columnCount++);
//							cell.setCellStyle(cellStyle);
//							cell.setCellValue("-"); // Question value
//						}
//					}
//				}
//			} else {
//				cell = row.createCell(columnCount++);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-"); // Question value
//			}
//			// Feedback Answer
//			if (customerFeedBackReportDTO.getFeedback() != null && !customerFeedBackReportDTO.getFeedback().isEmpty()) {
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(customerFeedBackReportDTO.getFeedback());
//				columnCount++;
//			} else {
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//				columnCount++;
//
//			}
//			// Channel
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(customerFeedBackReportDTO.getChannel());
//
//			rowNum++;
//
//		}
//		return rowNum;
//	}
//
//	private String generateStars(Integer ratingValue) {
//		StringBuilder stars = new StringBuilder();
//
//		for (int i = 0; i < ratingValue; i++) {
//			stars.append("\u2605"); // Unicode for star character
//		}
//		return stars.toString();
//	}
//
//	private CellStyle getStarCellStyle(Workbook workbook) {
//		XSSFFont font = (XSSFFont) workbook.createFont();
//		font.setFontHeightInPoints((short) 18); // Use custom font size
//		// Define RGB values for the custom color
//		byte[] rgb = { (byte) 255, (byte) 215, 0 };
//
//		// Create a new XSSFColor object with the custom RGB values
//		XSSFColor customColor = new XSSFColor(rgb, null);
//		font.setColor(customColor); // Use predefined color
//		font.setFontName("Arial");
//
//		CellStyle cellStyle = workbook.createCellStyle();
//		cellStyle.setBorderLeft(BorderStyle.THICK);
//		cellStyle.setLeftBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setBorderBottom(BorderStyle.THICK);
//		cellStyle.setBottomBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setBorderRight(BorderStyle.THICK);
//		cellStyle.setRightBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setBorderTop(BorderStyle.THICK);
//		cellStyle.setTopBorderColor(IndexedColors.GREY_25_PERCENT.getIndex());
//		cellStyle.setFont(font);
//		cellStyle.setAlignment(HorizontalAlignment.CENTER);
//		cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
//		return cellStyle;
//	}
//
//	private int setYakeenSummary(Workbook workbook, Sheet sheet, List<YakeenUtilizationReportDTO> list, int rowNum,
//			Object object) {
//		// TODO Auto-generated method stub
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			YakeenUtilizationReportDTO yakeenUtilizationReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			// Group
//			// group=groupRepository.findOne(Long.parseLong(yakeenUtilizationReportDTO.getGroupId()));
//			Group group = null;
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			if (yakeenUtilizationReportDTO.getGroupId() != null && yakeenUtilizationReportDTO.getGroupId() != "") {
//				group = groupRepository.findOne(Long.parseLong(yakeenUtilizationReportDTO.getGroupId()));
//				cell.setCellValue(group.getCode());
//			} else
//				cell.setCellValue("-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getCorporateId() ? yakeenUtilizationReportDTO.getCorporateId()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getUserId() ? yakeenUtilizationReportDTO.getUserId() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"LABEL.yakeen." + yakeenUtilizationReportDTO.getSoucresys(), null,
//					yakeenUtilizationReportDTO.getSoucresys(), SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"LABEL.yakeen." + yakeenUtilizationReportDTO.getBusinessFunction(), null,
//					yakeenUtilizationReportDTO.getBusinessFunction(), SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(yakeenUtilizationReportDTO.getIdNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"LABEL.yakeen." + yakeenUtilizationReportDTO.getYakeenStatus(), null,
//					yakeenUtilizationReportDTO.getYakeenStatus(), SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getEnFirstName() ? yakeenUtilizationReportDTO.getEnFirstName()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getEnFamilyName() ? yakeenUtilizationReportDTO.getEnFamilyName()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getArFirstName() ? yakeenUtilizationReportDTO.getArFirstName()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getArFamilyName() ? yakeenUtilizationReportDTO.getArFamilyName()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getDateOfBirth() ? yakeenUtilizationReportDTO.getDateOfBirth()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getIdExpiryDate() ? yakeenUtilizationReportDTO.getIdExpiryDate()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != yakeenUtilizationReportDTO.getNationalityCode()
//					? yakeenUtilizationReportDTO.getNationalityCode()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getLifeStatus() ? yakeenUtilizationReportDTO.getLifeStatus()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getLegalStatus() ? yakeenUtilizationReportDTO.getLegalStatus()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getHasFinalExit() ? yakeenUtilizationReportDTO.getHasFinalExit()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != yakeenUtilizationReportDTO.getOutKsaFinalExit()
//					? yakeenUtilizationReportDTO.getOutKsaFinalExit()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getUserStatus() ? yakeenUtilizationReportDTO.getUserStatus()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"LABEL.yakeen." + yakeenUtilizationReportDTO.getHubStatus(), null,
//					yakeenUtilizationReportDTO.getHubStatus(), SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrapWithDefaultMessage(messageSource,
//					"LABEL.yakeen." + yakeenUtilizationReportDTO.getSsoStatus(), null,
//					yakeenUtilizationReportDTO.getSsoStatus(), SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != yakeenUtilizationReportDTO.getMakerID() ? yakeenUtilizationReportDTO.getMakerID() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != yakeenUtilizationReportDTO.getMakerDateTime()
//					? yakeenUtilizationReportDTO.getMakerDateTime()
//					: "-");
//
//			rowNum++;
//
//		}
//		return rowNum;
//	}
//
//	private int setUpdateInfomationSummary(Workbook workbook, Sheet sheet, List<UpdateInformationReportDTO> list,
//			int rowNum, Object object) {
//		// TODO Auto-generated method stub
//
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			UpdateInformationReportDTO updateInformationReportDTO = list.get(i);
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getCorporateId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getUserId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getReferenceNumber());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrap(messageSource,
//					"LABEL.upadateinfo." + updateInformationReportDTO.getRequestType(),
//					SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != updateInformationReportDTO.getOldEmail() ? updateInformationReportDTO.getOldEmail() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != updateInformationReportDTO.getNewEmail() ? updateInformationReportDTO.getNewEmail() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getOldMobileNumber()
//					? updateInformationReportDTO.getOldMobileNumber()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getNewMobileNumber()
//					? updateInformationReportDTO.getNewMobileNumber()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrap(messageSource,
//					"LABEL.upadateinfo." + updateInformationReportDTO.getRequestStatus(),
//					SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getReasonforReject()
//					? updateInformationReportDTO.getReasonforReject()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != updateInformationReportDTO.getChannel() ? updateInformationReportDTO.getChannel() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getMakerID());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getMakerDateTime());
//
//			rowNum++;
//
//		}
//
//		return rowNum;
//
//	}
//
//	private int setCompanyUpdateInfomationSummary(Workbook workbook, Sheet sheet,
//			List<UpdateCompanyInformationReportDTO> list, int rowNum, Object object) {
//		// TODO Auto-generated method stub
//
//		CellStyle cellStyle = getCellStyle(workbook);
//
//		for (int i = 0; i < list.size(); i++) {
//
//			UpdateCompanyInformationReportDTO updateInformationReportDTO = list.get(i);
//
//			Row row = sheet.createRow(rowNum);
//			row.setHeightInPoints((3 * sheet.getDefaultRowHeightInPoints()));
//			int columnCount = 1;
//
//			Cell cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getGroupId());
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(updateInformationReportDTO.getCorporateId());
//
//			columnCount++;
//
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_CR_EXPIRY_DATE")) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//				columnCount++;
//
//			} else {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(updateInformationReportDTO.getUserId());
//
//				columnCount++;
//
//			}
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrap(messageSource,
//					"LABEL.company.upadateinfo." + updateInformationReportDTO.getRequestType(),
//					SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != updateInformationReportDTO.getUnNumber() ? updateInformationReportDTO.getUnNumber() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != updateInformationReportDTO.getCrNumber() ? updateInformationReportDTO.getCrNumber() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getNewcrExpiryDate()
//					? updateInformationReportDTO.getNewcrExpiryDate()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getOldcrExpiryDate()
//					? updateInformationReportDTO.getOldcrExpiryDate()
//					: "-");
//
//			columnCount++;
//
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_NATIONAL_ADDRESS")) {
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(null != updateInformationReportDTO.getExistingAddress()
//						? updateInformationReportDTO.getExistingAddress()
//						: "-");
//
//				columnCount++;
//			} else {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//
//				columnCount++;
//
//			}
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_NATIONAL_ADDRESS")) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(null != updateInformationReportDTO.getExistingAddressAr()
//						? updateInformationReportDTO.getExistingAddressAr()
//						: "-");
//
//				columnCount++;
//			} else {
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//
//				columnCount++;
//
//			}
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_NATIONAL_ADDRESS")) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(
//						null != updateInformationReportDTO.getNewAddress() ? updateInformationReportDTO.getNewAddress()
//								: "-");
//
//				columnCount++;
//			} else {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//
//				columnCount++;
//
//			}
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_NATIONAL_ADDRESS")) {
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(null != updateInformationReportDTO.getNewAddressAr()
//						? updateInformationReportDTO.getNewAddressAr()
//						: "-");
//
//				columnCount++;
//			} else {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//
//				columnCount++;
//
//			}
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_MAILING_ADDRESS")) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(null != updateInformationReportDTO.getExistingAddress()
//						? updateInformationReportDTO.getExistingAddress()
//						: "-");
//
//				columnCount++;
//			} else {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//				columnCount++;
//
//			}
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_MAILING_ADDRESS")) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(null != updateInformationReportDTO.getExistingAddressAr()
//						? updateInformationReportDTO.getExistingAddressAr()
//						: "-");
//
//				columnCount++;
//			} else {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//
//				columnCount++;
//
//			}
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_MAILING_ADDRESS")) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(
//						null != updateInformationReportDTO.getNewAddress() ? updateInformationReportDTO.getNewAddress()
//								: "-");
//
//				columnCount++;
//			} else {
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//
//				columnCount++;
//
//			}
//			if (updateInformationReportDTO.getRequestType().equals("CUST_UPDATE_MAILING_ADDRESS")) {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue(null != updateInformationReportDTO.getNewAddressAr()
//						? updateInformationReportDTO.getNewAddressAr()
//						: "-");
//
//				columnCount++;
//			} else {
//
//				cell = row.createCell(columnCount);
//				cell.setCellStyle(cellStyle);
//				cell.setCellValue("-");
//
//				columnCount++;
//
//			}
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getRequestfor()
//					? updateInformationReportDTO.getRequestfor().equals("UPDATE") ? "Update Signature"
//							: updateInformationReportDTO.getRequestfor().equals("DELETE") ? "Delete Signature"
//									: updateInformationReportDTO.getRequestfor()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getAccountNumber()
//					? updateInformationReportDTO.getAccountNumber()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(MessageWrapperUtil.wrap(messageSource,
//					"label.company.requestStatus." + updateInformationReportDTO.getRequestStatus(),
//					SecurityUtils.getCurrentUser().getLocale()));
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != updateInformationReportDTO.getMakerId() ? updateInformationReportDTO.getMakerId() : "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getMakerDateTime()
//					? updateInformationReportDTO.getMakerDateTime()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(
//					null != updateInformationReportDTO.getApproverId() ? updateInformationReportDTO.getApproverId()
//							: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			cell.setCellValue(null != updateInformationReportDTO.getApproverDateTime()
//					? updateInformationReportDTO.getApproverDateTime()
//					: "-");
//
//			columnCount++;
//
//			cell = row.createCell(columnCount);
//			cell.setCellStyle(cellStyle);
//			// cell.setCellValue(null != updateInformationReportDTO.getRequestfor() ?
//			// updateInformationReportDTO.getRequestfor().equals("UPDATE")? "Attached":
//			// updateInformationReportDTO.getRequestfor():"-");
//			cell.setCellValue(updateInformationReportDTO.getSignDocument() == null ? "Not Attached" : "Attached");
//
//			columnCount++;
//			/*
//			 * if(updateInformationReportDTO.getRequestType().equals(
//			 * "CUST_UPDATE_NATIONAL_ADDRESS")) { cell = row.createCell(columnCount);
//			 * cell.setCellStyle(cellStyle); cell.setCellValue(null !=
//			 * updateInformationReportDTO.getIsPrimary() ?
//			 * updateInformationReportDTO.getIsPrimary(): "-");
//			 * 
//			 * columnCount++; }else {
//			 * 
//			 * cell = row.createCell(columnCount); cell.setCellStyle(cellStyle);
//			 * cell.setCellValue("-");
//			 * 
//			 * columnCount++;
//			 * 
//			 * }
//			 */
//			rowNum++;
//
//		}
//
//		return rowNum;
//
//	}
//
//}