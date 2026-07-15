package com.orvigas.kiss.abstraction.violation;

/**
 * Resolves a {@link ReportGenerator} by format name.
 *
 * <p>An interface plus a factory earns its cost once a second format shows up — until
 * then, every caller pays for an indirection that resolves to the same class every time.
 * "PDF" is the only branch that has ever existed; see
 * {@link com.orvigas.kiss.abstraction.solution.PdfReportGenerator} for the same behavior
 * used directly.
 *
 * @author orvigas@gmail.com
 */
public final class ReportGeneratorFactory {

    private ReportGeneratorFactory() {
    }

    /**
     * Resolves the generator for a report format.
     *
     * @param format report format name; only {@code "PDF"} is supported
     * @return the generator for the requested format
     * @throws IllegalArgumentException if the format is not supported
     */
    public static ReportGenerator getGenerator(String format) {
        return switch (format) {
            case "PDF" -> new PdfReportGenerator();
            default -> throw new IllegalArgumentException("Unsupported report format: " + format);
        };
    }
}
