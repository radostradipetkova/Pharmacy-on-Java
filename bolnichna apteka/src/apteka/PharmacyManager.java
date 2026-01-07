package apteka;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator; // <--- ДОБАВЕНА КОМАНДА: За да работи Comparator
import java.util.stream.Collectors; // <--- ДОБАВЕНА КОМАНДА: Често нужен при stream

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class PharmacyManager {
    private List<Medicine> medicines;
    private List<Patient> patients;
    private List<Doctor> doctors;
    private List<Pharmacist> pharmacists;

    private static final String DATA_FILE = "pharmacy_data.json";

    public PharmacyManager() {
        loadData();
    }


    /*zarejda danni
     */
    private void loadData() {
        File file = new File(DATA_FILE);
        if (file.exists() && file.length() > 0) {
            try {
                String jsonContent = new String(Files.readAllBytes(Paths.get(DATA_FILE)));
                Gson gson = new Gson();

                DataStore store = gson.fromJson(jsonContent, DataStore.class);

                this.medicines = store.medicines != null ? store.medicines : new ArrayList<>();
                this.patients = store.patients != null ? store.patients : new ArrayList<>();
                this.doctors = store.doctors != null ? store.doctors : new ArrayList<>();
                this.pharmacists = store.pharmacists != null ? store.pharmacists : new ArrayList<>();

                System.out.println("Данните са успешно заредени от " + DATA_FILE);
                return;
            } catch (IOException e) {
                System.err.println("Грешка при четене на данни от файл: " + e.getMessage());
            }
        }
        System.out.println("Няма намерени запазени данни или файлът е празен. Стартиране с празни списъци.");

        this.medicines = new ArrayList<>();
        this.patients = new ArrayList<>();
        this.doctors = new ArrayList<>();
        this.pharmacists = new ArrayList<>();
    }

    public void saveData() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        DataStore store = new DataStore(medicines, patients, doctors, pharmacists);
        String json = gson.toJson(store);

        try (FileWriter writer = new FileWriter(DATA_FILE)) {
            writer.write(json);
            System.out.println("\nДанните са успешно запазени в " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Грешка при запис на данни във файл: " + e.getMessage());
        }
    }

    private static class DataStore {
        List<Medicine> medicines;
        List<Patient> patients;
        List<Doctor> doctors;
        List<Pharmacist> pharmacists;

        public DataStore(List<Medicine> medicines, List<Patient> patients,
                         List<Doctor> doctors, List<Pharmacist> pharmacists) {
            this.medicines = medicines;
            this.patients = patients;
            this.doctors = doctors;
            this.pharmacists = pharmacists;
        }
    }


    public void addMedicine(Medicine m) { this.medicines.add(m); }
    public void addPatient(Patient p) { this.patients.add(p); }
    public void addDoctor(Doctor d) { this.doctors.add(d); }
    public void addPharmacist(Pharmacist ph) { this.pharmacists.add(ph); }

    public List<Medicine> getMedicines() { return medicines; }
    public List<Patient> getPatients() { return patients; }
    public List<Doctor> getDoctors() { return doctors; }
    public List<Pharmacist> getPharmacists() { return pharmacists; }

    /**lekrstwo po id */
    public Medicine findMedicineById(int id) {
        return medicines.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    /**paciont po id*/
    public Patient findPatientById(int id) {
        return patients.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    /**doktor po id     */
    public Doctor findDoctorById(int id) {
        return doctors.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
    }

    /**Сортиране на лекарствата по цена (за покриване на т.2 от заданието)*/
    public void sortMedicinesByPrice() {
        // Използваме Comparator, който вече е импортиран
        this.medicines.sort(Comparator.comparingDouble(Medicine::getPrice));
    }
}