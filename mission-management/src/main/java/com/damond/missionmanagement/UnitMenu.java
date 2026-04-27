package com.damond.missionmanagement;

import javax.naming.Name;
import java.util.ArrayList;
import java.util.Scanner;
// unit menu option 2 code
public class UnitMenu {
     public static  ArrayList<UnitMenuStorage> units = new ArrayList<>();
    public static void MissionMenu() {
    UnitMenuStorage mmu = new UnitMenuStorage(); // class - object var to use my classs

        System.out.println("what do you want to do?  \n1.create \n2.delete \n3.Unit search");
        System.out.println();
         Scanner MissionScanner = new Scanner(System.in);
         int choice = MissionScanner.nextInt();
        MissionScanner.nextLine();

         switch (choice) {
             case 1: if (choice == 1 ) {
                 System.out.println("enter unit name");
                 String unitName = MissionScanner.nextLine();

                 System.out.println("enter unit what is the unit type");
                 String unitType = MissionScanner.nextLine();

                 System.out.println("enter unit size amount");
                 int unitSize = MissionScanner.nextInt();


                 System.out.println("enter unit cost");
                 double unitCost = MissionScanner.nextDouble();




                 // this moves info to unit class so from holding to storing
                 mmu.Name = unitName;
                 mmu.type = unitType;
                 mmu.size = unitSize;
                 mmu.cost = unitCost;
                 units.add(mmu);


             }
             case 2: if (choice == 2 ) {

                 System.out.println("enter unit name to delete");
                 String unitNameSearchDeletion = MissionScanner.nextLine();

                 boolean found = false;

                 for (int i = 0; i < units.size(); i++) {
                     if (units.get(i).Name.equals(unitNameSearchDeletion)) {
                         units.remove(i);
                         System.out.println("Unit deleted.");
                         found = true;
                         break;
                     }
                 }

                 if (!found) {
                     System.out.println("Unit not found.");
                 }

             }

             case 3: if (choice == 3 ) {
                 // will display unit information in whole view
                 System.out.println();
                 System.out.println("Enter unit name to search");
                 String searchName = MissionScanner.nextLine();

                 for (UnitMenuStorage unit : units) { // goes through every unit to find who i searched for
                     if (unit.Name.equals(searchName)) { //matches the unit name i typed
                         System.out.println("Name: " + unit.Name);
                         System.out.println("Type: " + unit.type);
                         System.out.println("Size: " + unit.size);
                         System.out.println("Cost: " + unit.cost);
                         System.out.println();
                     }
                 }

                 }


                 }
             }
         }










