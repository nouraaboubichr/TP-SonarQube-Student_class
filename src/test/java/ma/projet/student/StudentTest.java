package ma.projet.student;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    @Test
    void createsValidStudent() {
        var student = new Student("Sara", List.of(12.0, 15.0, 17.0));
        assertEquals("Sara", student.name());
        assertEquals(3, student.grades().size());
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Student(" ", List.of(10.0)));
    }

    @Test
    void rejectsEmptyGrades() {
        assertThrows(IllegalArgumentException.class, () -> new Student("Sara", List.of()));
    }

    @Test
    void rejectsInvalidGrades() {
        for (double grade : new double[] {-1, 21, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> new Student("Sara", List.of(grade)));
        }
    }

    @Test
    void copiesGradesToPreventExternalMutation() {
        var grades = new ArrayList<>(List.of(12.0));
        var student = new Student("Sara", grades);
        grades.set(0, 1.0);
        assertEquals(List.of(12.0), student.grades());
        assertThrows(UnsupportedOperationException.class, () -> student.grades().add(15.0));
    }
}
