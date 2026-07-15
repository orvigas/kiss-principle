package com.orvigas.kiss.abstraction.violation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReportGeneratorFactoryTest {

    @Test
    void resolvesThePdfGeneratorForPdfFormat() {
        ReportGenerator generator = ReportGeneratorFactory.getGenerator("PDF");

        assertThat(generator).isInstanceOf(PdfReportGenerator.class);
        assertThat(generator.generate("Sales Report", List.of("Q1: 100", "Q2: 150")))
                .isEqualTo("Sales Report" + System.lineSeparator()
                        + "- Q1: 100" + System.lineSeparator()
                        + "- Q2: 150" + System.lineSeparator());
    }

    @Test
    void rejectsAnUnsupportedFormat() {
        assertThatThrownBy(() -> ReportGeneratorFactory.getGenerator("CSV"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Unsupported report format: CSV");
    }
}
