package com.orvigas.kiss.abstraction.violation;

import java.util.List;

/**
 * Generates a formatted report from a title and lines of content. Implemented once, by
 * {@link PdfReportGenerator}.
 *
 * @author orvigas@gmail.com
 */
public interface ReportGenerator {

    /**
     * Renders a report.
     *
     * @param title report title
     * @param lines content lines, in order
     * @return the rendered report
     */
    String generate(String title, List<String> lines);
}
