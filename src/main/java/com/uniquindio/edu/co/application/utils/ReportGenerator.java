package com.uniquindio.edu.co.application.utils;

public class ReportGenerator {
    private static ReportGenerator instance;

    private ReportGenerator() {
    }

    public static ReportGenerator getInstance() {
        if (instance == null) {
            instance = new ReportGenerator();
        }
        return instance;
    }

    public String generateCSV(Object filter) {
        // Generate CSV report
        System.out.println("Generating CSV report...");
        return "report.csv";
    }

    public String generatePDF(Object filter) {
        // Generate PDF report
        System.out.println("Generating PDF report...");
        return "report.pdf";
    }
}

