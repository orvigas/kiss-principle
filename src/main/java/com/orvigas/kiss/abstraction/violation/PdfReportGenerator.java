package com.orvigas.kiss.abstraction.violation;

import java.util.List;

/**
 * Renders a report as a plain-text layout: a title line followed by the content lines,
 * each prefixed with a bullet. The only implementation of {@link ReportGenerator}.
 *
 * @author orvigas@gmail.com
 */
public class PdfReportGenerator implements ReportGenerator {

    @Override
    public String generate(String title, List<String> lines) {
        StringBuilder report = new StringBuilder(title).append(System.lineSeparator());
        for (String line : lines) {
            report.append("- ").append(line).append(System.lineSeparator());
        }
        return report.toString();
    }
}
