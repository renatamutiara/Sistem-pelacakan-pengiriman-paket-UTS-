# 📦 Shipment Tracking System — Data Structure Design

Sistem tracking shipment ini dirancang untuk menangani proses pelacakan paket secara **real-time**, mendukung **rollback status**, mempercepat **pencarian nomor resi**, serta menyimpan **riwayat perubahan status** secara lengkap.

---

# 🚚 1. Pemrosesan Shipment Berdasarkan Urutan Kedatangan

## ✅ Struktur Data: `Queue<Shipment>`

Untuk kebutuhan pemrosesan shipment berdasarkan urutan kedatangan, digunakan struktur data **Queue** dengan implementasi `LinkedList` di Java.

```java
Queue<Shipment> shipmentQueue = new LinkedList<>();
```

## 📌 Alasan Pemilihan

Queue menggunakan konsep:

> **FIFO (First In First Out)**
> Paket yang datang lebih dulu → diproses lebih dulu

Konsep ini sangat cocok untuk sistem logistik karena alur shipment harus berjalan sesuai urutan kedatangan paket.

---

## ⚙️ Operasi Utama

| Operasi     | Fungsi                          | Complexity |
| ----------- | ------------------------------- | ---------- |
| `enqueue()` | Menambahkan shipment ke antrean | O(1)       |
| `dequeue()` | Memproses shipment terdepan     | O(1)       |

---

## 🎯 Keunggulan

* Efisien untuk aliran shipment real-time
* Menjaga urutan proses tetap konsisten
* Sangat cepat untuk insert & remove

---

# 🔄 2. Rollback Perubahan Status Terakhir

## ✅ Struktur Data: `Stack<String>`

Untuk mendukung fitur rollback status, digunakan struktur data **Stack**.

```java
Stack<String> statusHistory = new Stack<>();
```

atau alternatif modern:

```java
Deque<String> statusHistory = new ArrayDeque<>();
```

---

## 📌 Alasan Pemilihan

Stack menggunakan konsep:

> **LIFO (Last In First Out)**
> Status terakhir masuk → status pertama keluar

Sangat cocok untuk rollback karena sistem hanya perlu mengembalikan perubahan status paling terakhir.

---

## ⚙️ Operasi Utama

| Operasi  | Fungsi                      | Complexity |
| -------- | --------------------------- | ---------- |
| `push()` | Menyimpan status sebelumnya | O(1)       |
| `pop()`  | Mengambil status terakhir   | O(1)       |

---

## 🎯 Keunggulan

* Rollback lebih cepat
* Implementasi sederhana
* Efisien untuk undo operation

---

# 🔍 3. Pencarian Shipment Berdasarkan Nomor Resi

## ✅ Struktur Data: `HashMap<Integer, Shipment>`

Untuk pencarian shipment berdasarkan nomor resi digunakan **HashMap**.

```java
HashMap<Integer, Shipment> shipmentMap = new HashMap<>();
```

---

## 📌 Alasan Pemilihan

Pada struktur ini:

| Key             | Value          |
| --------------- | -------------- |
| Nomor Resi / ID | Objek Shipment |

HashMap menggunakan mekanisme **hashing** sehingga sistem dapat langsung menuju lokasi data tanpa melakukan iterasi satu per satu.

---

## ⚙️ Kompleksitas Operasi

| Operasi | Complexity |
| ------- | ---------- |
| Search  | O(1)       |
| Insert  | O(1)       |
| Delete  | O(1)       |

---

## 🎯 Keunggulan

* Pencarian super cepat
* Cocok untuk jutaan shipment
* Efisien untuk sistem real-time

---

# 📜 4. Penyimpanan Histori Perubahan Status

## ✅ Struktur Data: `List<String>`

Untuk menyimpan riwayat perubahan status digunakan:

```java
List<String> history = new ArrayList<>();
```

atau

```java
List<String> history = new LinkedList<>();
```

---

## 📌 Alasan Pemilihan

Setiap kali status berubah, status baru akan ditambahkan ke akhir list sehingga urutan perubahan tetap tersimpan secara kronologis.

Contoh histori status:

```text
CREATED
→ PICKED_UP
→ IN_TRANSIT
→ ARRIVED_AT_HUB
→ OUT_FOR_DELIVERY
→ DELIVERED
```

---

## 🎯 Keunggulan

* Menyimpan audit trail lengkap
* Mudah ditampilkan kembali
* Riwayat status tersusun otomatis berdasarkan waktu

---

# 🧠 Kesimpulan

| Kebutuhan Sistem    | Struktur Data | Alasan                        |
| ------------------- | ------------- | ----------------------------- |
| Pemrosesan shipment | Queue         | FIFO sesuai urutan kedatangan |
| Rollback status     | Stack         | LIFO cocok untuk undo         |
| Search nomor resi   | HashMap       | Pencarian sangat cepat        |
| Histori status      | List          | Menyimpan urutan perubahan    |

---

# ⚡ Final Notes

Dengan kombinasi struktur data tersebut, sistem shipment tracking menjadi:

* ✅ Cepat
* ✅ Scalable
* ✅ Mudah di-maintain
* ✅ Mendukung real-time processing
* ✅ Efisien untuk jutaan shipment
