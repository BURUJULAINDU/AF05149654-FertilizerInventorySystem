package FertilizerInventorySystem;

import java.util.ArrayList;

public class Inventory {

    ArrayList<Fertilizer> fertilizers = new ArrayList<>();

    public void addFertilizer(Fertilizer f) {
        fertilizers.add(f);
        System.out.println("Fertilizer Added Successfully!");
    }

    public void viewFertilizers() {

        if (fertilizers.isEmpty()) {
            System.out.println("No Fertilizers Available.");
            return;
        }

        System.out.println("ID | Name | Quantity | Price");

        for (Fertilizer f : fertilizers) {
            f.display();
        }
    }

    public void deleteFertilizer(int id) {

        for (Fertilizer f : fertilizers) {
            if (f.id == id) {
                fertilizers.remove(f);
                System.out.println("Fertilizer Deleted Successfully!");
                return;
            }
        }

        System.out.println("Fertilizer Not Found!");
    }
}