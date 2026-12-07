
package com.hospital.opd.invoice;

import com.hospital.opd.billing.Bill;
import com.hospital.opd.billing.BillRepository;
import com.hospital.opd.exception.ResourceNotFoundException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Service
public class InvoicePdfService {

    private final BillRepository billRepository;

    public InvoicePdfService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public byte[] generateInvoice(Long billId) {

        Bill bill = billRepository.findById(billId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill not found with ID: " + billId));

        try (PDDocument document = new PDDocument();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            PDPage page = new PDPage();
            document.addPage(page);

            PDType1Font font = new PDType1Font(
                    Standard14Fonts.FontName.HELVETICA);

            PDType1Font boldFont = new PDType1Font(
                    Standard14Fonts.FontName.HELVETICA_BOLD);

            try (PDPageContentStream content =
                         new PDPageContentStream(document, page)) {

                content.beginText();
                content.setFont(boldFont, 20);
                content.newLineAtOffset(200, 750);
                content.showText("HOSPITAL OPD INVOICE");
                content.endText();

                content.beginText();
                content.setFont(font, 12);
                content.newLineAtOffset(70, 690);

                content.showText("Invoice Number: " + bill.getInvoiceNumber());
                content.newLineAtOffset(0, -25);

                content.showText("Patient Name: " +
                        bill.getAppointment().getPatient().getFullName());
                content.newLineAtOffset(0, -25);

                content.showText("Doctor Name: " +
                        bill.getAppointment().getDoctor().getFullName());
                content.newLineAtOffset(0, -25);

                content.showText("Department: " +
                        bill.getAppointment().getDoctor()
                                .getDepartment().getDepartmentName());
                content.newLineAtOffset(0, -25);

                content.showText("Billing Date: " + bill.getBillingDate());
                content.newLineAtOffset(0, -45);

                content.showText("----------------------------------------");
                content.newLineAtOffset(0, -30);

                content.showText("Consultation Fee: INR " +
                        bill.getConsultationFee());
                content.newLineAtOffset(0, -25);

                content.showText("Additional Charges: INR " +
                        bill.getAdditionalCharges());
                content.newLineAtOffset(0, -25);

                content.setFont(boldFont, 14);
                content.showText("Total Amount: INR " +
                        bill.getTotalAmount());
                content.newLineAtOffset(0, -35);

                content.showText("Payment Status: " +
                        bill.getPaymentStatus());

                content.newLineAtOffset(0, -60);
                content.setFont(font, 11);
                content.showText("Thank you for visiting our hospital.");

                content.endText();
            }

            document.save(outputStream);

            return outputStream.toByteArray();

        } catch (IOException exception) {
            throw new RuntimeException(
                    "Unable to generate invoice PDF", exception);
        }
    }
}
