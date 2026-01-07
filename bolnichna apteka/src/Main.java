package apteka;



public class Main {
    public static void main(String[] args) {

        PharmacyManager manager = new PharmacyManager();

        PharmacyMenu menu = new PharmacyMenu(manager);
        menu.start();
    }
}