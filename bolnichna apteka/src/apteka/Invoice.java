package apteka;

public class Invoice implements Payable {
    private int id;
    private Patient patient;
    private double amount;

    public Invoice(int id, Patient patient, double amount) {
        this.id = id;
        this.patient = patient;
        this.amount = amount;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public void pay() {
        System.out.printf("💸 Фактура (ID %d) за %s, на стойност %.2f лв., е платена.\n",
                id, patient.getName(), amount);
    }

    public int getId() { return id; }
    public Patient getPatient() { return patient; }
}