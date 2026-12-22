package ma.projet.student;

import java.util.Objects;

public class GradeService {
    public double average(Student student) {
        Objects.requireNonNull(student, "L'étudiant est obligatoire");
        return student.grades().stream().mapToDouble(Double::doubleValue).average().orElseThrow();
    }

    public boolean isAdmitted(Student student) {
        return average(student) >= 10;
    }

    public String mention(Student student) {
        double average = average(student);
        if (average >= 16) {
            return "Très bien";
        }
        if (average >= 14) {
            return "Bien";
        }
        if (average >= 12) {
            return "Assez bien";
        }
        if (average >= 10) {
            return "Passable";
        }
        return "Non admis";
    }
}
