package com.htc.bms.util;

import java.io.ByteArrayOutputStream;

import java.io.IOException;

import java.time.LocalDateTime;

import java.util.List;

import org.apache.poi.ss.usermodel.Cell;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.poi.ss.usermodel.Row;

import org.apache.poi.ss.usermodel.Sheet;

import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.htc.bms.dto.response.StatementResponseDTO;

public class StatementExcelGenerator {
	private static final Logger logger = LoggerFactory.getLogger(StatementExcelGenerator.class);
	private StatementExcelGenerator() {
	}

	public static byte[] generateExcel(Long accountId, String accountHolder, String accountNumber,
			LocalDateTime fromDate, LocalDateTime toDate, List<StatementResponseDTO> statements) {

		try (Workbook workbook = new XSSFWorkbook(); 
				ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

			Sheet sheet = workbook.createSheet("Bank Statement");

			// TITLE STYLE

			CellStyle titleStyle = workbook.createCellStyle();
			 
			Font titleFont = workbook.createFont();

			titleFont.setBold(true);

			titleFont.setFontHeightInPoints((short) 16);

			titleStyle.setFont(titleFont);

			titleStyle.setAlignment(HorizontalAlignment.CENTER);

			// TITLE ROW

			Row titleRow = sheet.createRow(0);

			Cell titleCell = titleRow.createCell(0);

			titleCell.setCellValue("SPRING BANK STATEMENT");

			titleCell.setCellStyle(titleStyle);

			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 6));

			// ACCOUNT INFO
			Row infoRow1 = sheet.createRow(2);
			infoRow1.createCell(0).setCellValue("Account Holder");
			infoRow1.createCell(1).setCellValue(accountHolder);

			Row infoRow2 = sheet.createRow(3);
			infoRow2.createCell(0).setCellValue("Account Number");
			infoRow2.createCell(1).setCellValue(accountNumber);

			Row infoRow3 = sheet.createRow(4);
			infoRow3.createCell(0).setCellValue("Statement Period");
			infoRow3.createCell(1).setCellValue(fromDate.toLocalDate() + " to " + toDate.toLocalDate());

			// HEADER STYLE
			CellStyle headerStyle = workbook.createCellStyle();

			Font headerFont = workbook.createFont();
			headerFont.setBold(true);
			headerStyle.setFont(headerFont);
			headerStyle.setAlignment(HorizontalAlignment.CENTER);

			// HEADER ROW
			Row headerRow = sheet.createRow(6);

			String[] headers = { "Transaction ID","Transaction Time", "Type", 
								 "Amount","Remaining Balance" ,
								 "Status", "Source Account","Destination Account" };

			for (int i = 0; i < headers.length; i++) {
				Cell cell = headerRow.createCell(i);
				cell.setCellValue(headers[i]);
				cell.setCellStyle(headerStyle);
			}

			// Data ROWS
			int rowNum = 7;
			for (StatementResponseDTO dto : statements) {
				Row row = sheet.createRow(rowNum++);
				row.createCell(0).setCellValue(dto.getTransactionId());
				row.createCell(1).setCellValue(String.valueOf(dto.getCreatedAt()));
				row.createCell(2).setCellValue(String.valueOf(dto.getTransactionType()));
				row.createCell(3).setCellValue(dto.getAmount());
				row.createCell(4).setCellValue(dto.getBalanceAfterTransaction());
				row.createCell(5).setCellValue(String.valueOf(dto.getTransactionStatus()));
				row.createCell(6).setCellValue(dto.getSourceAccountNo() != null ? dto.getSourceAccountNo() : "-");
				row.createCell(7).setCellValue(dto.getDestinationAccountNo() != null ? dto.getDestinationAccountNo() : "-");
			}

			// AUTO SIZE
			for (int i = 0; i < headers.length; i++)
				sheet.autoSizeColumn(i);

			workbook.write(outputStream);
			return outputStream.toByteArray();

		} catch (IOException e) {
			throw new RuntimeException("Error generating Excel statement");
		}
	}
}