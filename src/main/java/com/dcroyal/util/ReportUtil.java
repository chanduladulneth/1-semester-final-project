package com.dcroyal.util;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.util.Collection;
import java.util.Map;

/**
 * ReportUtil.java
 * Utility class for compiling, previewing and printing JasperReports.
 * Usage:
 *   ReportUtil.generateReport("/com/dcroyal/report/MyReport.jrxml", params, dataList);
 */
public class ReportUtil {

    /**
     * Compiles a .jrxml from resources, fills it with parameters + bean data, and shows the preview.
     *
     * @param jrxmlPath resource path e.g. "/com/dcroyal/report/OrderBillReceipt.jrxml"
     * @param params    map of parameter names → values
     * @param data      collection of beans for the detail band (pass null or empty for parameter-only reports)
     */
    public static void generateReport(String jrxmlPath, Map<String, Object> params, Collection<?> data) {
        try {
            // 1. Load the .jrxml from classpath
            InputStream stream = ReportUtil.class.getResourceAsStream(jrxmlPath);
            if (stream == null) {
                throw new RuntimeException("Report template not found: " + jrxmlPath);
            }

            // 2. Compile
            JasperReport jasperReport = JasperCompileManager.compileReport(stream);

            // 3. Build data source
            JRDataSource dataSource;
            if (data != null && !data.isEmpty()) {
                dataSource = new JRBeanCollectionDataSource(data);
            } else {
                dataSource = new JREmptyDataSource();
            }

            // 4. Fill
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, dataSource);

            // 5. Show preview (with built-in print button)
            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setTitle("DC Royal Printing — Report Preview");
            viewer.setVisible(true);

        } catch (JRException e) {
            System.out.println("JasperReport Error: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to generate report: " + e.getMessage(), e);
        }
    }
}

