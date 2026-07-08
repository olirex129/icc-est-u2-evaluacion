package contollers;

import java.lang.reflect.Member;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map;

import models.LabSupply;

public class InventoryController {
  public Set<LabSupply> filterAndSortSupplies(List<LabSupply> supplies, int minimunStock) {
    Set<LabSupply> supplies2 = new TreeSet<>((t1, t2) -> {
      int m1 = Integer.compare(t2.getStock(), t1.getStock());
      if (m1 != 0)
        return m1;
      int m2 = t1.getCode().split("-")[1].compareToIgnoreCase(t2.getCode().split("-")[1]);
      if (m2 != 0)
        return m2;
      return 0;
    });

    for (LabSupply labSupply : supplies) {
      if (labSupply.getStock() >= minimunStock) {
        supplies2.add(labSupply);
      }
    }

    return supplies2;
  }

  public Map<String, Set<LabSupply>> groupCodesByStock(List<LabSupply> supplies) {

    Map<String, Set<LabSupply>> map = new TreeMap<>();

    Set<LabSupply> HIGH = new LinkedHashSet<>();
    Set<LabSupply> MEDIUM = new LinkedHashSet<>();
    Set<LabSupply> LOW = new LinkedHashSet<>();

    map.put("HIGH", HIGH);
    map.put("MEDIUM", MEDIUM);
    map.put("LOW", LOW);

    for (LabSupply labSupply : supplies) {
      String code = labSupply.getCode().split("-")[2];
      if (labSupply.getStock() >= 50) {
        HIGH.add(labSupply);
      }
      if (labSupply.getStock() >= 20)
        MEDIUM.add(labSupply);
      else
        LOW.add(labSupply);
    }

    return map;

  }
}
