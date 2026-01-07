package apteka;

public class Medicine {
    private int id;
    private String name;
    private double price;
    private MedicineType type;

    public Medicine(int id, String name, double price, MedicineType type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public void getInfo() {
        System.out.printf("Лекарство: ID %d, Име: %s, Цена: %.2f лв., Тип: %s\n",
                id, name, price, type);
    }

    // Гетери
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public MedicineType getType() { return type; }
}