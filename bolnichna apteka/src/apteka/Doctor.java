package apteka;

import java.util.List;

public class Doctor {
    private int id;
    private String name;
    private String specialty;

    public Doctor(int id, String name, String specialty) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
    }

    /*recepta*/
    public Prescription createPrescription(Patient p, List<Medicine> medicines) {

        int newId = (int) (Math.random() * 900000) + 100000;

        Prescription newPrescription = new Prescription(newId, p, this, medicines);
        p.addPrescription(newPrescription);
        System.out.printf("Доктор %s създаде нова рецепта (ID %d) за пациент %s.\n", name, newId, p.getName());
        return newPrescription;
    }


    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
}
