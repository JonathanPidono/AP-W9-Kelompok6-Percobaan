package ooodriver;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static MedalRepository    repository;
    static ComboCatalogue     catalogue;
    static OOODriver          driver;
    static OScanner           oScanner;
    static TransformationEngine engine;
    static Scanner            inputScanner = new Scanner(System.in);

    public static void main(String[] args) {
        repository = new MedalRepository();

        // HEAD
        repository.addMedal(new CoreMedal("Taka",     CoreMedal.SlotType.HEAD));
        repository.addMedal(new CoreMedal("Kuwagata", CoreMedal.SlotType.HEAD));
        repository.addMedal(new CoreMedal("Lion",     CoreMedal.SlotType.HEAD));
        repository.addMedal(new CoreMedal("Sai",      CoreMedal.SlotType.HEAD));
        repository.addMedal(new CoreMedal("Shachi",   CoreMedal.SlotType.HEAD));
        repository.addMedal(new CoreMedal("Ptera",    CoreMedal.SlotType.HEAD));
        repository.addMedal(new CoreMedal("Cobra",    CoreMedal.SlotType.HEAD));

        // ARMS
        repository.addMedal(new CoreMedal("Tora",     CoreMedal.SlotType.ARMS));
        repository.addMedal(new CoreMedal("Kamakiri", CoreMedal.SlotType.ARMS));
        repository.addMedal(new CoreMedal("Kujaku",   CoreMedal.SlotType.ARMS));
        repository.addMedal(new CoreMedal("Gorilla",  CoreMedal.SlotType.ARMS));
        repository.addMedal(new CoreMedal("Unagi",    CoreMedal.SlotType.ARMS));
        repository.addMedal(new CoreMedal("Tricera",  CoreMedal.SlotType.ARMS));
        repository.addMedal(new CoreMedal("Kame",     CoreMedal.SlotType.ARMS));

        // LEGS
        repository.addMedal(new CoreMedal("Batta",   CoreMedal.SlotType.LEGS));
        repository.addMedal(new CoreMedal("Cheetah", CoreMedal.SlotType.LEGS));
        repository.addMedal(new CoreMedal("Condor",  CoreMedal.SlotType.LEGS));
        repository.addMedal(new CoreMedal("Zou",     CoreMedal.SlotType.LEGS));
        repository.addMedal(new CoreMedal("Tako",    CoreMedal.SlotType.LEGS));
        repository.addMedal(new CoreMedal("Tyranno", CoreMedal.SlotType.LEGS));
        repository.addMedal(new CoreMedal("Wani",    CoreMedal.SlotType.LEGS));

        // 2. Buat komponen utama
        catalogue = new ComboCatalogue();
        driver    = new OOODriver();
        oScanner  = new OScanner(catalogue);
        engine    = new TransformationEngine(driver, oScanner, catalogue);

        // 3. Jalankan UI
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = inputScanner.nextLine().trim();

            switch (choice) {
                case "1":
                    insertMedalFlow();
                    break;
                case "2":
                    ejectMedalFlow();
                    break;
                case "3":
                    engine.transform();
                    break;
                case "4":
                    engine.printScanHistory();
                    break;
                case "5":
                    showAvailableMedals();
                    break;
                case "6":
                    showCurrentLoadout();
                    break;
                case "7":
                    driver.reset();
                    oScanner.resetScanMemory();
                    System.out.println();
                    break;
                case "0":
                    System.out.println("\nThank You\n");
                    running = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.\n");
                    break;
            }
        }
        inputScanner.close();
    }

    // ── UI Methods ───────────────────────────────────────────────────────────

    static void printBanner() {
        System.out.println("OOO DRIVER TRANSFORMATION SIMULATOR");
        System.out.println();
    }

    static void printMenu() {
        System.out.println("MENU");
        System.out.println("1. Insert Medal");
        System.out.println("2. Eject Medal");
        System.out.println("3. Scan");
        System.out.println("4. Lihat History Scan");
        System.out.println("5. Lihat Semua Medal");
        System.out.println("6. Lihat Loadout Saat Ini");
        System.out.println("7. Reset Driver");
        System.out.println("0. Keluar");
        System.out.print("Pilih: ");
    }

    static void insertMedalFlow() {
        System.out.println();
        showAvailableMedals();
        System.out.print("Masukkan nama medal: ");
        String name = inputScanner.nextLine().trim();

        CoreMedal medal = repository.findByName(name);
        if (medal == null) {
            System.out.println("Invalid, medal '" + name + "' tidak ditemukan di repository.\n");
            return;
        }

        driver.insertMedal(medal);
        oScanner.resetScanMemory();
        System.out.println();
    }

    static void ejectMedalFlow() {
        System.out.println("\nLoadout saat ini:\n" + driver.getSlotStatus());
        System.out.print("Slot mana yang mau di-eject? (HEAD / ARMS / LEGS): ");
        String slotInput = inputScanner.nextLine().trim().toUpperCase();

        if (!slotInput.equals("HEAD") && !slotInput.equals("ARMS") && !slotInput.equals("LEGS")) {
            System.out.println("Invalid, slot tidak valid. Gunakan HEAD, ARMS, atau LEGS.\n");
            return;
        }

        CoreMedal.SlotType slotType = CoreMedal.SlotType.valueOf(slotInput);
        driver.ejectMedal(slotType);
        oScanner.resetScanMemory();
        System.out.println();
    }

    static void showAvailableMedals() {
        System.out.println("Semua Medal");

        ArrayList<CoreMedal> headMedals = repository.findBySlot(CoreMedal.SlotType.HEAD);
        System.out.print("  HEAD : ");
        for (int i = 0; i < headMedals.size(); i++) {
            System.out.print(headMedals.get(i).getName());
            if (i < headMedals.size() - 1) System.out.print(", ");
        }
        System.out.println();

        ArrayList<CoreMedal> armsMedals = repository.findBySlot(CoreMedal.SlotType.ARMS);
        System.out.print("  ARMS : ");
        for (int i = 0; i < armsMedals.size(); i++) {
            System.out.print(armsMedals.get(i).getName());
            if (i < armsMedals.size() - 1) System.out.print(", ");
        }
        System.out.println();

        ArrayList<CoreMedal> legsMedals = repository.findBySlot(CoreMedal.SlotType.LEGS);
        System.out.print("  LEGS : ");
        for (int i = 0; i < legsMedals.size(); i++) {
            System.out.print(legsMedals.get(i).getName());
            if (i < legsMedals.size() - 1) System.out.print(", ");
        }
        System.out.println("\n");
    }

    static void showCurrentLoadout() {
        System.out.println("\nLoadout Driver:\n" + driver.getSlotStatus());
    }
}
