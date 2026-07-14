package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Inventory> items = new ArrayList<>();
    private long seq = 0;

    public List<Inventory> findAll() {
        return items;
    }

    public Inventory create(String name) {
        Inventory item = new Inventory(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Inventory item) {
        System.out.println("created inventory " + item.getId());
    }
}
