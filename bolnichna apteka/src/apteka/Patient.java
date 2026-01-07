package apteka;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Patient {
    private int id;
    private String name;

    private transient List<Prescription> prescriptions;

    public Patient(int id, String name) {
        this.id = id;
        this.name = name;

        this.prescriptions = new ArrayList<>();
    }

    public void addPrescription(Prescription p) {
        if (this.prescriptions == null) {
            this.prescriptions = new ArrayList<>();
        }
        this.prescriptions.add(p);
    }


    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public List<Prescription> getPrescriptions() {
        if (prescriptions == null) {

            return Collections.emptyList();
        }
        return prescriptions;
    }
}