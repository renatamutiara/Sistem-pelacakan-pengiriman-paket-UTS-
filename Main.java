import java.util.*;

// ===================== CLASS SHIPMENT =====================
class Shipment {
    private int id;
    private String currentStatus;
    private Stack<String> statusStack;
    private List<String> fullHistory;

    public Shipment(int id) {
        this.id = id;
        this.currentStatus = "CREATED";
        this.statusStack = new Stack<>();
        this.fullHistory = new ArrayList<>();
        statusStack.push("CREATED");
        fullHistory.add("CREATED");
    }

    public int getId() { return id; }
    public String getCurrentStatus() { return currentStatus; }
    public List<String> getFullHistory() { return fullHistory; }

    public void updateStatus(String newStatus) {
        statusStack.push(newStatus);
        fullHistory.add(newStatus);
        this.currentStatus = newStatus;
    }

    public String rollbackStatus() {
        if (statusStack.size() <= 1) {
            return "Tidak bisa rollback, shipment sudah di status awal (CREATED).";
        }
        statusStack.pop();
        this.currentStatus = statusStack.peek();
        return "Rollback berhasil. Status sekarang: " + currentStatus;
    }
}

// ===================== CLASS TRACKINGSYSTEM =====================
class TrackingEngine {
    private Queue<Shipment> processingQueue;
    private HashMap<Integer, Shipment> shipmentMap;

    public TrackingEngine() {
        this.processingQueue = new LinkedList<>();
        this.shipmentMap = new HashMap<>();
    }

    public boolean addShipment(int id) {
        if (shipmentMap.containsKey(id)) return false;
        Shipment s = new Shipment(id);
        processingQueue.offer(s);
        shipmentMap.put(id, s);
        return true;
    }

    public void processShipment() {
        if (processingQueue.isEmpty()) {
            System.out.println("  [!] Antrian kosong, tidak ada shipment yang diproses.");
            return;
        }
        Shipment next = processingQueue.poll();
        System.out.println("  [OK] Memproses shipment ID: " + next.getId()
                + " | Status: " + next.getCurrentStatus());
    }

    public void updateStatus(int id, String status) {
        Shipment s = shipmentMap.get(id);
        if (s == null) { System.out.println("  [!] Shipment ID " + id + " tidak ditemukan."); return; }
        s.updateStatus(status);
        System.out.println("  [OK] Status shipment " + id + " diperbarui ke: " + status);
    }

    public void rollbackStatus(int id) {
        Shipment s = shipmentMap.get(id);
        if (s == null) { System.out.println("  [!] Shipment ID " + id + " tidak ditemukan."); return; }
        System.out.println("  " + s.rollbackStatus());
    }

    public void searchShipment(int id) {
        Shipment s = shipmentMap.get(id);
        if (s == null) { System.out.println("  [!] Shipment ID " + id + " tidak ditemukan."); return; }
        System.out.println("  +---------------------------------+");
        System.out.println("  | ID Shipment : " + s.getId());
        System.out.println("  | Status      : " + s.getCurrentStatus());
        System.out.println("  | Histori     : " + s.getFullHistory());
        System.out.println("  +---------------------------------+");
    }

    public void showQueue() {
        if (processingQueue.isEmpty()) { System.out.println("  [!] Antrian pemrosesan kosong."); return; }
        System.out.println("  Antrian shipment (urutan kedatangan):");
        int urutan = 1;
        for (Shipment s : processingQueue) {
            System.out.println("  " + urutan++ + ". ID: " + s.getId() + " | Status: " + s.getCurrentStatus());
        }
    }

    public void showAllShipments() {
        if (shipmentMap.isEmpty()) { System.out.println("  [!] Belum ada shipment dalam sistem."); return; }
        System.out.println("  +-----------+----------------------+");
        System.out.printf("  | %-9s | %-20s |%n", "ID", "Status");
        System.out.println("  +-----------+----------------------+");
        for (Shipment s : shipmentMap.values()) {
            System.out.printf("  | %-9d | %-20s |%n", s.getId(), s.getCurrentStatus());
        }
        System.out.println("  +-----------+----------------------+");
    }
}

// ===================== MAIN / MENU =====================
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static TrackingEngine system = new TrackingEngine();

    public static void main(String[] args) {
        System.out.println("==============================");
        System.out.println("   SHIPMENT TRACKING ENGINE    ");
        System.out.println("==============================");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("  Pilih menu: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1": menuTambahShipment(); break;
                case "2": menuUpdateStatus(); break;
                case "3": menuRollback(); break;
                case "4": system.processShipment(); break;
                case "5": menuCariShipment(); break;
                case "6": system.showQueue(); break;
                case "7": system.showAllShipments(); break;
                case "0":
                    System.out.println("\n  Terima kasih. Sistem ditutup.");
                    running = false;
                    break;
                default:
                    System.out.println("  [!] Pilihan tidak valid. Coba lagi.");
            }
            System.out.println();
        }
    }

    static void printMenu() {
        System.out.println("-------------------------------------------");
        System.out.println("  [1] Tambah Shipment Baru");
        System.out.println("  [2] Update Status Shipment");
        System.out.println("  [3] Rollback Status Terakhir");
        System.out.println("  [4] Proses Shipment Berikutnya (Queue)");
        System.out.println("  [5] Cari Shipment by ID");
        System.out.println("  [6] Lihat Antrian Pemrosesan");
        System.out.println("  [7] Lihat Semua Shipment");
        System.out.println("  [0] Keluar");
        System.out.println("-------------------------------------------");
    }

    static void menuTambahShipment() {
        System.out.print("  Masukkan ID Shipment (angka): ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean berhasil = system.addShipment(id);
            if (berhasil) System.out.println("  [OK] Shipment ID " + id + " berhasil ditambahkan (status: CREATED).");
            else System.out.println("  [!] ID " + id + " sudah ada dalam sistem.");
        } catch (NumberFormatException e) {
            System.out.println("  [!] ID harus berupa angka.");
        }
    }

    static void menuUpdateStatus() {
        System.out.print("  Masukkan ID Shipment: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            System.out.println("  Pilih status baru:");
            System.out.println("    [1] PICKED_UP");
            System.out.println("    [2] IN_TRANSIT");
            System.out.println("    [3] ARRIVED_AT_HUB");
            System.out.println("    [4] OUT_FOR_DELIVERY");
            System.out.println("    [5] DELIVERED");
            System.out.print("  Pilih: ");
            String[] statusList = {"PICKED_UP", "IN_TRANSIT", "ARRIVED_AT_HUB", "OUT_FOR_DELIVERY", "DELIVERED"};
            int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (idx < 0 || idx >= statusList.length) { System.out.println("  [!] Pilihan tidak valid."); return; }
            system.updateStatus(id, statusList[idx]);
        } catch (NumberFormatException e) {
            System.out.println("  [!] Input tidak valid.");
        }
    }

    static void menuRollback() {
        System.out.print("  Masukkan ID Shipment yang akan di-rollback: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            system.rollbackStatus(id);
        } catch (NumberFormatException e) {
            System.out.println("  [!] ID harus berupa angka.");
        }
    }

    static void menuCariShipment() {
        System.out.print("  Masukkan ID Shipment yang dicari: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            system.searchShipment(id);
        } catch (NumberFormatException e) {
            System.out.println("  [!] ID harus berupa angka.");
        }
    }
}