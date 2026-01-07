package apteka;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.List;
import java.util.Random;
import java.util.Collections;

public class PharmacyMenu {
    private PharmacyManager manager;
    private Scanner scanner;

    public PharmacyMenu(PharmacyManager manager) {
        this.manager = manager;
        this.scanner = new Scanner(System.in);


    }

    public void start() {
        int choice = -1;
        while (choice != 0) {
            displayMenu();
            choice = readInt("Въведете вашия избор: ");

            switch (choice) {
                case 1: createMedicine(); break;
                case 2: createPatient(); break;
                case 3: createDoctor(); break;
                case 4: createPharmacist(); break; // НОВА ОПЦИЯ
                case 5: listAllObjects(); break;
                case 6: processPrescriptionDemo(); break;
                case 0:
                    manager.saveData();
                    System.out.println("Иизлизане от системата. Лек ден!");
                    break;
                default:
                    System.out.println("Невалиден избор. Моля, опитайте отново.");
            }
        }
        scanner.close();
    }


    private int readInt(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                int input = scanner.nextInt();
                scanner.nextLine();
                return input;
            } catch (InputMismatchException e) {
                System.out.println("Грешен вход! Моля, въведете цяло число.");
                scanner.nextLine();
                System.out.print(prompt);
            }
        }
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                double input = scanner.nextDouble();
                scanner.nextLine();
                return input;
            } catch (InputMismatchException e) {
                System.out.println("Грешен вход! Моля, въведете дробно число (за цена).");
                scanner.nextLine();
                System.out.print(prompt);
            }
        }
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }


    private void createMedicine() {
        System.out.println("\n--- Добавяне на Лекарство ---");
        int id = readInt("ID на лекарството: ");
        String name = readString("Име: ");
        double price = readDouble("Цена: ");

        System.out.println("Изберете тип:");
        int i = 1;
        for (MedicineType type : MedicineType.values()) {
            System.out.println(i++ + ". " + type);
        }
        int typeChoice = readInt("Избор (1-" + MedicineType.values().length + "): ");

        MedicineType type = null;
        try {
            type = MedicineType.values()[typeChoice - 1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Невалиден избор за тип. Зададен по подразбиране: VITAMIN.");
            type = MedicineType.VITAMIN;
        }

        manager.addMedicine(new Medicine(id, name, price, type));
        System.out.println("Лекарство " + name + " добавено.");
    }

    private void createPatient() {
        System.out.println("\n--- Добавяне на Пациент ---");
        int id = readInt("ID на пациента: ");
        String name = readString("Име: ");
        manager.addPatient(new Patient(id, name));
        System.out.println("Пациент " + name + " добавен.");
    }

    private void createDoctor() {
        System.out.println("\n--- Добавяне на Доктор ---");
        int id = readInt("ID на доктора: ");
        String name = readString("Име: ");
        String specialty = readString("Специалност: ");
        manager.addDoctor(new Doctor(id, name, specialty));
        System.out.println("Доктор " + name + " добавен.");
    }

    private void createPharmacist() {
        System.out.println("\n--- Добавяне на Фармацевт ---");
        int id = readInt("ID на фармацевта: ");
        String name = readString("Име: ");
        manager.addPharmacist(new Pharmacist(id, name));
        System.out.println("Фармацевт " + name + " добавен.");
    }



    private void processPrescriptionDemo() {
        if (manager.getPatients().isEmpty() || manager.getDoctors().isEmpty() || manager.getMedicines().isEmpty()) {
            System.out.println("Моля, добавете поне един доктор, един пациент и едно лекарство, за да създадете рецепта.");
            return;
        }

        if (manager.getPharmacists().isEmpty()) {
            System.out.println("Моля, добавете поне един фармацевт (опция 4) преди да изпълнявате рецепти.");
            return;
        }


        System.out.println("\n--- Създаване и Изпълнение на Рецепта ---");


        int pId = readInt("Въведете ID на Пациент: ");
        Patient patient = manager.findPatientById(pId);
        if (patient == null) { System.out.println("Пациентът не е намерен."); return; }

        int dId = readInt("Въведете ID на Доктор: ");
        Doctor doctor = manager.findDoctorById(dId);
        if (doctor == null) { System.out.println("Докторът не е намерен."); return; }

        List<Medicine> allMeds = manager.getMedicines();

        if (allMeds.isEmpty()) { System.out.println("Няма налични лекарства."); return; }

        Prescription presc = doctor.createPrescription(patient, allMeds);


        Pharmacist pharmacist = manager.getPharmacists().get(0);

        if (pharmacist.dispenseMedicine(presc)) {

            double totalCost = presc.calculateTotalCost();
            Invoice inv = new Invoice(new Random().nextInt(10000), patient, totalCost);

            inv.pay();
        }
    }



    private void listAllObjects() {
        System.out.println("\n--- СПИСЪЦИ ---");
        System.out.println("--- Лекарства (" + manager.getMedicines().size() + ")");
        manager.getMedicines().forEach(m -> m.getInfo());

        System.out.println("\n--- Пациенти (" + manager.getPatients().size() + ")");
        manager.getPatients().forEach(p -> System.out.println("ID " + p.getId() + ", Име: " + p.getName() +
                " (" + p.getPrescriptions().size() + " рецепти)"));

        System.out.println("\n--- Доктори (" + manager.getDoctors().size() + ")");
        manager.getDoctors().forEach(d -> System.out.println("ID " + d.getId() + ", Име: " + d.getName() +
                ", Специалност: " + d.getSpecialty()));

        System.out.println("\n--- Фармацевти (" + manager.getPharmacists().size() + ")");
        manager.getPharmacists().forEach(ph -> System.out.println("ID " + ph.getId() + ", Име: " + ph.getName()));
        System.out.println("-----------------");

        manager.sortMedicinesByPrice(); // Добавяте тази линия
        System.out.println("--- Лекарства (" + manager.getMedicines().size() + ")");
        manager.getMedicines().forEach(m -> m.getInfo());
    }

    private void displayMenu() {
        System.out.println("\n===== СИСТЕМА БОЛНИЧНА АПТЕКА =====");
        System.out.println("1. Добави Лекарство (Medicine)");
        System.out.println("2. Добави Пациент (Patient)");
        System.out.println("3. Добави Доктор (Doctor)");
        System.out.println("4. Добави Фармацевт (Pharmacist)");
        System.out.println("5. Изведи всички обекти");
        System.out.println("6. Създай и Изпълни Рецепта и Фактура");
        System.out.println("0. Запази Данните и Излез");
        System.out.print("======================================\n");
    }
}