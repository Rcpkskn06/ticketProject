package com.example.ticketing_backend.util;

import com.example.ticketing_backend.entity.Ticket;
import com.google.zxing.WriterException;

import javax.swing.event.DocumentListener;
import javax.swing.event.UndoableEditListener;
import javax.swing.text.*;
import com.lowagie.text.*;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.pdf.PdfWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

public class PdfGenerator {
    public static String generateTicketPdfBase64(Ticket ticket) throws IOException, WriterException
    {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        Document document = new Document();
        PdfWriter.getInstance(document,outputStream);
        document.open();

        Font titleFont = new Font(Font.HELVETICA,20,Font.BOLD);
        Font textFont = new Font(Font.HELVETICA,14);

        Paragraph title = new Paragraph("EVENT TITLE",titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph("\n"));

        document.add(new Paragraph("TICKET CODE : " + ticket.getCode(),textFont));
        document.add(new Paragraph("ORDER ID : " + ticket.getOrderId(),textFont));
        document.add(new Paragraph("SEAT ID : " + ticket.getSeatId(),textFont));
        document.add(new Paragraph("\n\n"));

        Image qrImage = Image.getInstance(Base64.getDecoder().decode(ticket.getQrImageBase64()));
        qrImage.scaleToFit(250,250);
        qrImage.setAlignment(Element.ALIGN_CENTER);
        document.add(qrImage);

        document.close();

        return Base64.getEncoder().encodeToString(outputStream.toByteArray());
    }
}
