package apteka;

import java.util.ArrayList;
import java.util.List;

public class HospitalPharmacy {
    private String name;
    private List<Medicine> stock = new ArrayList<>();

    public HospitalPharmacy(String name) {
        this.name = name;
    }

    public void addMedicine(Medicine m) {
        if (m != null) {
            this.stock.add(m);
            System.out.println("➕ " + m.getName() + " добавено към склада на аптеката.");
        }
    }

    public Medicine findMedicine(String name) {
        for (Medicine m : stock) {
            if (m.getName().equalsIgnoreCase(name)) {
                System.out.println(" Намерено лекарство: " + m.getName() + " в склада.");
                return m;
            }
        }
        System.out.println("Лекарство '" + name + "' не е налично в склада.");
        return null;
    }

    public String getName() { return name; }
    public List<Medicine> getStock() { return stock; }
}