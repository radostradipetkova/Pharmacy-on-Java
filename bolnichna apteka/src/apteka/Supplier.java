package apteka;

import java.util.ArrayList;
import java.util.List;

public class Supplier {
    private int id;
    private String name;

    private List<Medicine> catalog = new ArrayList<>();

    public Supplier(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addToCatalog(Medicine m) {
        this.catalog.add(m);
    }


    public Medicine deliverMedicine(String medicineName) {
        for (Medicine m : catalog) {
            if (m.getName().equalsIgnoreCase(medicineName)) {
                System.out.println("Доставчик " + name + " доставя: " + m.getName() + ".");

                return m;
            }
        }
        System.out.println("Доставчик " + name + " не може да достави: " + medicineName + ".");
        return null;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Medicine> getCatalog() { return catalog; }
}