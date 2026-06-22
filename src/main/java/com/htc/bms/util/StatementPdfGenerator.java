package com.htc.bms.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.time.LocalDateTime;
import java.util.List;

import com.htc.bms.dto.response.StatementResponseDTO;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class StatementPdfGenerator {

	public static byte[] generatePdf(Long accountId, String accountHolder, String accountNumber, LocalDateTime fromDate,
			LocalDateTime toDate, List<StatementResponseDTO> statements) {

		try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

			Document document = new Document();

			PdfWriter.getInstance(document, outputStream);

			document.open();

			Image logo = Image.getInstance("src/main/resources/static/htc_global_services_logo.jpg");
			logo.scaleToFit(100, 100);
			document.add(logo);

			// Title
			Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
			Paragraph title = new Paragraph("HTC BANK STATEMENT", titleFont);
			title.setAlignment(Element.ALIGN_CENTER);
			document.add(title);
			document.add(new Paragraph(" "));

			// Account info
			document.add(new Paragraph("Account Holder : " + accountHolder));
			document.add(new Paragraph("Account No : " + accountNumber));
			document.add(new Paragraph("Statement Period : " + fromDate.toLocalDate() + " to " + toDate.toLocalDate()));
			document.add(new Paragraph(" "));

			// Table
			PdfPTable table = new PdfPTable(7);
			table.setWidthPercentage(100);
			table.setSpacingBefore(10f);
			Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
			table.addCell(createHeaderCell("Txn ID", headerFont));

			table.addCell(createHeaderCell("Type", headerFont));

			table.addCell(createHeaderCell("Amount", headerFont));

			table.addCell(createHeaderCell("Remaining Balance", headerFont));

			table.addCell(createHeaderCell("Status", headerFont));

			table.addCell(createHeaderCell("Source", headerFont));

			table.addCell(createHeaderCell("Destination", headerFont));

			// Data rows
			for (StatementResponseDTO dto : statements) {
				table.addCell(String.valueOf(dto.getTransactionId()));
				table.addCell(String.valueOf(dto.getTransactionType()));
				table.addCell(String.valueOf(dto.getAmount()));
				table.addCell(String.valueOf(dto.getBalanceAfterTransaction()));
				table.addCell(String.valueOf(dto.getTransactionStatus()));
				table.addCell(String.valueOf(dto.getSourceAccountNo() != null ? dto.getSourceAccountNo() : "-"));
				table.addCell(String.valueOf(dto.getDestinationAccountNo() != null ? dto.getSourceAccountNo() : "-"));
			}
			document.add(table);
			document.close();
			return outputStream.toByteArray();

		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw new RuntimeException("Error generating PDF statement");
		}
		throw new RuntimeException("Error generating PDF statement");
	}

	// PDF first row header
	private static PdfPCell createHeaderCell(String text, Font font) {
		PdfPCell cell = new PdfPCell(new Phrase(text, font));

		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
		cell.setPadding(8);

		return cell;
	}
}
