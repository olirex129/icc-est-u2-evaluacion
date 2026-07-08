import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import contollers.InventoryController;
import models.LabSupply;

public class App {
    public static void main(String[] args) throws Exception {

        List<LabSupply> supplies = new ArrayList<>();

        LabSupply p1 = new LabSupply("IN-205-106", "Juan Torres", 20);
        LabSupply p2 = new LabSupply("IN-205-106", "Juan Torres", 47);
        LabSupply p3 = new LabSupply("IN-205-103", "Luisa Martinez", 32);
        LabSupply p4 = new LabSupply("IN-205-103", "Luisa Martinez", 65);
        LabSupply p5 = new LabSupply("IN-205-108", "Alfonso Quitana", 78);
        LabSupply p6 = new LabSupply("IN-205-104", "Pedro Montez", 19);

        supplies.add(p1);
        supplies.add(p2);
        supplies.add(p3);
        supplies.add(p4);
        supplies.add(p5);
        supplies.add(p6);

        InventoryController controller = new InventoryController();

        Set<LabSupply> ordenado = controller.filterAndSortSupplies(supplies, 20);

        for (LabSupply labSupply : ordenado) {
            System.out.println(labSupply.getCode() + " " + labSupply.getManager() + " " + labSupply.getStock());
        }
        
        Map<String, Set<LabSupply>> grupos = controller.groupCodesByStock(supplies);


         

    }
}
