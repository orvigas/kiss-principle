package com.orvigas.kiss.abstraction.solution;

import java.util.List;

/**
 * Renders a report as a plain-text layout: a title line followed by the content lines,
 * each prefixed with a bullet.
 *
 * <p>Same output as
 * {@link com.orvigas.kiss.abstraction.violation.PdfReportGenerator}, used directly instead
 * of through {@code ReportGenerator} and {@code ReportGeneratorFactory}. A second format
 * isn't planned, and extracting an interface once one shows up is a small, mechanical
 * change — introducing it now buys nothing but an extra pair of files to open.
 *
 * @author orvigas@gmail.com
 */
public class PdfReportGenerator {

    /**
     * Renders a report.
     *
     * @param title report title
     * @param lines content lines, in order
     * @return the rendered report
     */
    public String generate(String title, List<String> lines) {
        StringBuilder report = new StringBuilder(title).append(System.lineSeparator());
        for (String line : lines) {
            report.append("- ").append(line).append(System.lineSeparator());
        }
        return report.toString();
    }
}
