package com.damond.missionmanagement;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Missionasn {

    private static final List<Mission> missions = new ArrayList<>();
    private static final Scanner scasn = new Scanner(System.in);
    private static int nextId = 1;

    public static void MissionMenuasn() {
        boolean running = true;

        while (running) {
            System.out.println("\n╔══════════════════════════════╗");
            System.out.println(  "║      MISSION ASSIGNMENT      ║");
            System.out.println(  "╚══════════════════════════════╝");
            System.out.println("  1. Create Mission");
            System.out.println("  2. Delete Mission");
            System.out.println("  3. View Mission");
            System.out.println("  4. List All Missions");
            System.out.println("  5. Back to Main Menu");
            System.out.print("Select an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scasn.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Please enter a number 1-5.");
                continue;
            }

            switch (choice) {
                case 1: createMission(); break;
                case 2: deleteMission(); break;
                case 3: viewMission();   break;
                case 4: listMissions();  break;
                case 5:
                    System.out.println("  Returning to main menu.\n");
                    running = false;
                    break;
                default:
                    System.out.println("  Invalid option. Please enter 1-5.");
            }
        }
    }

    // ── Create ────────────────────────────────────────────────────────────────
    private static void createMission() {
        System.out.println("\n-- Create New Mission --");

        System.out.print("  Mission Name        : ");
        String name = scasn.nextLine().trim();
        if (name.isEmpty()) { System.out.println("  Name cannot be empty.\n"); return; }

        System.out.print("  Mission Description : ");
        String description = scasn.nextLine().trim();
        if (description.isEmpty()) { System.out.println("  Description cannot be empty.\n"); return; }

        System.out.print("  Location            : ");
        String location = scasn.nextLine().trim();
        if (location.isEmpty()) { System.out.println("  Location cannot be empty.\n"); return; }

        System.out.print("  Time                : ");
        String time = scasn.nextLine().trim();
        if (time.isEmpty()) { System.out.println("  Time cannot be empty.\n"); return; }

        Mission m = new Mission(nextId++, name, description, location, time);
        missions.add(m);
        System.out.println("  Mission created: " + m + "\n");
    }

    // ── Delete ────────────────────────────────────────────────────────────────
    private static void deleteMission() {
        System.out.println("\n-- Delete Mission --");

        if (missions.isEmpty()) { System.out.println("  (no missions stored)\n"); return; }

        System.out.print("  Enter Mission ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scasn.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Invalid ID.\n");
            return;
        }

        Mission found = findById(id);
        if (found == null) { System.out.println("  No mission found with ID " + id + ".\n"); return; }

        System.out.println("  About to delete: " + found);
        System.out.print("  Confirm? (y/n): ");
        String confirm = scasn.nextLine().trim().toLowerCase();

        if (confirm.equals("y") || confirm.equals("yes")) {
            missions.remove(found);
            System.out.println("  Mission deleted.\n");
        } else {
            System.out.println("  Deletion cancelled.\n");
        }
    }

    // ── View by ID ────────────────────────────────────────────────────────────
    private static void viewMission() {
        System.out.println("\n-- View Mission --");
        System.out.print("  Enter Mission ID: ");

        int id;
        try {
            id = Integer.parseInt(scasn.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Invalid ID.\n");
            return;
        }

        Mission m = findById(id);
        if (m == null) {
            System.out.println("  No mission found with ID " + id + ".\n");
            return;
        }

        System.out.println("  -- Mission Details --");
        System.out.println("  ID          : " + m.getId());
        System.out.println("  Name        : " + m.getName());
        System.out.println("  Description : " + m.getDescription());
        System.out.println("  Location    : " + m.getLocation());
        System.out.println("  Time        : " + m.getTime());
        System.out.println("  Status      : " + m.getStatus() + "\n");
    }

    // ── List All ──────────────────────────────────────────────────────────────
    private static void listMissions() {
        System.out.println("\n-- All Missions --");

        if (missions.isEmpty()) { System.out.println("  (no missions stored)\n"); return; }

        for (Mission m : missions) {
            System.out.println("  " + m);
        }
        System.out.printf("%n  Total: %d mission(s)%n%n", missions.size());
    }

    // ── Helper ────────────────────────────────────────────────────────────────
    private static Mission findById(int id) {
        for (Mission m : missions) {
            if (m.getId() == id) return m;
        }
        return null;
    }
}
