package apteka;

import java.util.List;

public class Prescription {
    private int id;
    private Patient patient;
    private Doctor doctor;
    private List<Medicine> medicines;

    public Prescription(int id, Patient patient, Doctor doctor, List<Medicine> medicines) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.medicines = medicines;
    }

    public boolean validate() {
        // Примерна логика за валидация
        if (medicines == null || medicines.isEmpty()) {
            System.out.println("Рецепта " + id + " не е валидна: Няма предписани лекарства.");
            return false;
        }
        System.out.println("Рецепта " + id + " е валидна.");
        return true;
    }

    // Гетери
    public int getId() { return id; }
    public List<Medicine> getMedicines() { return medicines; }
    public Patient getPatient() { return patient; }


    public double calculateTotalCost() {
        if (medicines == null) return 0.0;
        return medicines.stream().mapToDouble(Medicine::getPrice).sum();
    }
}