package ma.projet.student;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GradeServiceTest {
    private final GradeService service = new GradeService();

    @Test
    void computesAverage() {
        assertEquals(14.0, service.average(new Student("Sara", List.of(10.0, 14.0, 18.0))), 0.001);
    }

    @Test
    void acceptsAtThreshold() {
        assertTrue(service.isAdmitted(new Student("Sara", List.of(10.0))));
    }

    @Test
    void rejectsBelowThreshold() {
        assertFalse(service.isAdmitted(new Student("Sara", List.of(9.9))));
    }

    @ParameterizedTest
    @CsvSource({"16,Très bien", "14,Bien", "12,Assez bien", "10,Passable", "9,Non admis"})
    void determinesMention(double grade, String expected) {
        assertEquals(expected, service.mention(new Student("Sara", List.of(grade))));
    }
}
