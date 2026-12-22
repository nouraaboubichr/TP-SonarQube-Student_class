package ma.projet.student;

import java.util.List;
import java.util.Objects;

public record Student(String name, List<Double> grades) {
    public Student {
        Objects.requireNonNull(name, "Le nom est obligatoire");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        Objects.requireNonNull(grades, "Les notes sont obligatoires");
        if (grades.isEmpty()) {
            throw new IllegalArgumentException("Au moins une note est nécessaire");
        }
        grades = List.copyOf(grades);
        for (double grade : grades) {
            if (!Double.isFinite(grade) || grade < 0 || grade > 20) {
                throw new IllegalArgumentException("Une note doit être comprise entre 0 et 20");
            }
        }
    }
}
