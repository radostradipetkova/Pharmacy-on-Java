package apteka;

import java.util.List;

public class Order {
    private int id;
    private List<Medicine> medicines;
    private Supplier supplier;

    public Order(int id, List<Medicine> medicines, Supplier supplier) {
        this.id = id;
        this.medicines = medicines;
        this.supplier = supplier;
    }


    private boolean checkAvailability() {
        if (supplier == null) {
            System.out.println("Грешка: Поръчката няма асоцииран доставчик.");
            return false;
        }

        List<Medicine> supplierCatalog = supplier.getCatalog();

        for (Medicine requiredMed : medicines) {
            boolean found = false;

            for (Medicine catalogMed : supplierCatalog) {
                if (catalogMed.getName().equalsIgnoreCase(requiredMed.getName())) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.printf("Проверка на наличността: Лекарство '%s' не е налично при доставчик %s.\n",
                        requiredMed.getName(), supplier.getName());
                return false;
            }
        }

        System.out.printf("Проверка на наличността: Всички %d артикула са налични при доставчик %s.\n",
                medicines.size(), supplier.getName());
        return true;
    }


    public boolean placeOrder() {
        System.out.printf("\n📋 Започва обработка на поръчка ID %d.\n", id);

        if (checkAvailability()) {
            System.out.printf("🚚 Поръчката ID %d е ПРИЕТА и изпратена за доставка от %s.\n",
                    id, supplier.getName());
            return true;
        } else {
            System.out.printf("Поръчката ID %d е ОТХВЪРЛЕНА поради липса на наличност.\n", id);
            return false;
        }
    }

    public List<Medicine> getMedicines() { return medicines; }
    public Supplier getSupplier() { return supplier; }
    public int getId() { return id; }
}