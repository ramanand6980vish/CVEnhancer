package com.cv.logic;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

public class Pdf {

    public static void generatePdf(String template) throws Exception {

        System.out.println("Starting PDF generation...");

        String path = "resumes/resume.pdf";

        File dir = new File("resumes");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        System.out.println("Saving PDF to: " + new File(path).getAbsolutePath());


        template = template.replace("&", "&amp;");

        try (OutputStream os = new FileOutputStream(path)) {

            PdfRendererBuilder builder = new PdfRendererBuilder();

       
            builder.withHtmlContent(template, new File(".").toURI().toString());

            builder.toStream(os);
            builder.run();

            System.out.println("PDF generated successfully!");
        }
    }
}