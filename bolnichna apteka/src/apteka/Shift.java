package apteka;

import java.time.LocalDate;
import java.time.LocalTime;

public class Shift {
    private int id;
    private Pharmacist pharmacist;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime; // Може да е null преди приключване

    public Shift(int id, Pharmacist pharmacist, LocalDate date) {
        this.id = id;
        this.pharmacist = pharmacist;
        this.date = date;
    }

    public void start() {
        this.startTime = LocalTime.now().withNano(0);
        System.out.printf("\nСмяната (ID %d) на фармацевт %s започна в %s на дата %s.\n",
                id, pharmacist.getName(), startTime, date);
    }

    public void end() {
        this.endTime = LocalTime.now().withNano(0);
        System.out.printf("Смяната (ID %d) на фармацевт %s приключи в %s.\n",
                id, pharmacist.getName(), endTime);
    }

    public int getId() { return id; }
    public Pharmacist getPharmacist() { return pharmacist; }
    public LocalDate getDate() { return date; }
}