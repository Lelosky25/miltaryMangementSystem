package com.damond.missionmanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// ─── Resource Model ───────────────────────────────────────────────────────────
class Resource {
    private int id;
    private String name;
    private String type;
    private int quantity;
    private String status;

    public Resource(int id, String name, String type, int quantity) {
        this.id       = id;
        this.name     = name;
        this.type     = type;
        this.quantity = quantity;
        this.status   = "Available";
    }

    public int    getId()       { return id; }
    public String getName()     { return name; }
    public String getType()     { return type; }
    public int    getQuantity() { return quantity; }
    public String getStatus()   { return status; }

    public void setName(String name)       { this.name     = name; }
    public void setType(String type)       { this.type     = type; }
    public void setQuantity(int quantity)  { this.quantity = quantity; }
    public void setStatus(String status)   { this.status   = status; }

    @Override
    public String toString() {
        return String.format("[ID: %d] %-20s | Type: %-15s | Qty: %-5d | Status: %s",
                id, name, type, quantity, status);
    }
}

// ─── Resource Store ───────────────────────────────────────────────────────────
class ResourceStore {
    private final List<Resource> resources = new ArrayList<>();
    private int nextId = 1;

    public Resource create(String name, String type, int quantity) {
        Resource r = new Resource(nextId++, name, type, quantity);
        resources.add(r);
        return r;
    }

    public boolean delete(int id) {
        return resources.removeIf(r -> r.getId() == id);
    }

    public Optional<Resource> findById(int id) {
        return resources.stream().filter(r -> r.getId() == id).findFirst();
    }

    public List<Resource> getAll() {
        return new ArrayList<>(resources);
    }

    public boolean isEmpty() {
        return resources.isEmpty();
    }
}

// ─── Resource Menu ────────────────────────────────────────────────────────────
public class resourceMenu {

    private static final ResourceStore store   = new ResourceStore();
    // Reuse a single Scanner tied to System.in — never close it here
    private static final Scanner       scanner = new Scanner(System.in);

    /** Called from MissionManagementApplication switch case 4. */
    public static void Resourcemain() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println(  "║    MISSION RESOURCE SYSTEM   ║");
        System.out.println(  "╚══════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Please enter a number 1-5.");
                continue;
            }

            switch (choice) {
                case 1: createResource(); break;
                case 2: deleteResource(); break;
                case 3: listResources();  break;
                case 4: viewResource();   break;
                case 5:
                    System.out.println("  Returning to main menu.\n");
                    running = false;
                    break;
                default:
                    System.out.println("  Invalid option. Please enter 1-5.\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println("┌──────────────────────────────┐");
        System.out.println("│  1. Create Resource          │");
        System.out.println("│  2. Delete Resource          │");
        System.out.println("│  3. List All Resources       │");
        System.out.println("│  4. View Resource by ID      │");
        System.out.println("│  5. Back to Main Menu        │");
        System.out.println("└──────────────────────────────┘");
        System.out.print("Select an option: ");
    }

    private static void createResource() {
        System.out.println("\n-- Create New Resource --");

        System.out.print("  Name     : ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("  Name cannot be empty.\n"); return; }

        System.out.print("  Type     : ");
        String type = scanner.nextLine().trim();
        if (type.isEmpty()) { System.out.println("  Type cannot be empty.\n"); return; }

        System.out.print("  Quantity : ");
        int quantity;
        try {
            quantity = Integer.parseInt(scanner.nextLine().trim());
            if (quantity < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("  Quantity must be a non-negative number.\n");
            return;
        }

        Resource created = store.create(name, type, quantity);
        System.out.println("  Resource created: " + created + "\n");
    }

    private static void deleteResource() {
        System.out.println("\n-- Delete Resource --");

        if (store.isEmpty()) { System.out.println("  (no resources stored)\n"); return; }

        System.out.print("  Enter Resource ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Invalid ID.\n");
            return;
        }

        Optional<Resource> found = store.findById(id);
        if (found.isEmpty()) { System.out.println("  No resource found with ID " + id + ".\n"); return; }

        System.out.println("  About to delete: " + found.get());
        System.out.print("  Confirm? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("y") || confirm.equals("yes")) {
            store.delete(id);
            System.out.println("  Resource deleted.\n");
        } else {
            System.out.println("  Deletion cancelled.\n");
        }
    }

    private static void listResources() {
        System.out.println("\n-- All Resources --");
        List<Resource> all = store.getAll();

        if (all.isEmpty()) { System.out.println("  (no resources stored)\n"); return; }

        for (Resource r : all) {
            System.out.println("  " + r);
        }
        System.out.printf("%n  Total: %d resource(s)%n%n", all.size());
    }

    private static void viewResource() {
        System.out.println("\n-- View Resource --");
        System.out.print("  Enter Resource ID: ");

        int id;
        try {
            id = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Invalid ID.\n");
            return;
        }

        store.findById(id).ifPresentOrElse(
                r -> {
                    System.out.println("  -- Resource Details --");
                    System.out.println("  ID       : " + r.getId());
                    System.out.println("  Name     : " + r.getName());
                    System.out.println("  Type     : " + r.getType());
                    System.out.println("  Quantity : " + r.getQuantity());
                    System.out.println("  Status   : " + r.getStatus() + "\n");
                },
                () -> System.out.println("  No resource found with ID " + id + ".\n")
        );
    }
}
