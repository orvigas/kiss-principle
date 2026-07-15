package com.orvigas.kiss.abstraction.solution;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class PdfReportGeneratorTest {

    private final PdfReportGenerator generator = new PdfReportGenerator();

    @Test
    void rendersATitleAndBulletedLines() {
        assertThat(generator.generate("Sales Report", List.of("Q1: 100", "Q2: 150")))
                .isEqualTo("Sales Report" + System.lineSeparator()
                        + "- Q1: 100" + System.lineSeparator()
                        + "- Q2: 150" + System.lineSeparator());
    }
}
