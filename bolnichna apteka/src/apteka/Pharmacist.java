package apteka;

public class Pharmacist {
    private int id;
    private String name;

    public Pharmacist(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public boolean dispenseMedicine(Prescription p) {
        if (!p.validate()) {
            System.out.printf("Фармацевт %s: Не може да бъде изпълнена рецепта %d поради невалидност.\n", name, p.getId());
            return false;
        }

        System.out.printf("\n Фармацевт %s изпълнява рецепта %d за %s:\n", name, p.getId(), p.getPatient().getName());

        for (Medicine m : p.getMedicines()) {
            System.out.println("  - Отпуснато: " + m.getName() + " (" + m.getPrice() + " лв.)");
        }
        return true;
    }


    public int getId() { return id; }
    public String getName() { return name; }
}