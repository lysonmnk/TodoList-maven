# Aplikasi TODO List dengan Doubly Linked List

Aplikasi console berbasis Java yang mengimplementasikan **TODO List Manager** menggunakan struktur data **Doubly Linked List** (DLL).

## Deskripsi Aplikasi

Aplikasi TODO List ini memungkinkan pengguna untuk:
- **Menambah** TODO item baru dengan judul dan deskripsi
- **Melihat** semua TODO dalam satu layar
- **Menandai** TODO sebagai selesai atau belum selesai
- **Menghapus** TODO item yang tidak diperlukan
- **Mengupdate** TODO item dengan informasi baru
- **Melihat statistik** progress penyelesaian TODO
- **Filter** TODO berdasarkan status (selesai/belum selesai)

## Struktur Data

Aplikasi menggunakan **Doubly Linked List** (DLL) sebagai struktur data utama untuk menyimpan TODO items. Setiap node dalam DLL menyimpan:
- `TodoItem`: Data TODO (judul, deskripsi, status)
- `next`: Pointer ke node berikutnya
- `prev`: Pointer ke node sebelumnya

Keuntungan menggunakan DLL:
- Traversal dua arah (forward dan backward)
- Operasi insert/delete lebih efisien dibanding single linked list
- Memory efficient untuk list yang dinamis

## Struktur File

```
src/main/java/del/ifs24024/
├── App.java              # Demonstrasi DoubleLinkedList (legacy)
├── TodoApp.java          # Main application dengan menu CLI
├── TodoItem.java         # Model class untuk TODO item
├── TodoManager.java      # Manager menggunakan Doubly Linked List
├── LinkedList.java       # Single Linked List implementation
└── DoubleLinkedList.java # Doubly Linked List implementation
```

## Cara Menjalankan

### Prasyarat
- Java 22 atau lebih tinggi
- Apache Maven 3.6.0 atau lebih tinggi

### Kompilasi
```bash
mvn clean compile
```

### Jalankan Aplikasi
```bash
mvn exec:java "-Dexec.mainClass=del.ifs24024.TodoApp"
```

## Menu Aplikasi

```
╔════════════════════════════════╗
║      APLIKASI TODO LIST        ║
╚════════════════════════════════╝
1. Tambah TODO Baru
2. Lihat Semua TODO
3. Tandai TODO Selesai
4. Tandai TODO Belum Selesai
5. Hapus TODO
6. Update TODO
7. Lihat TODO Selesai
8. Lihat TODO Belum Selesai
9. Statistik TODO
0. Keluar
```

## Contoh Penggunaan

### 1. Menambah TODO Baru
```
Pilih menu: 1
Judul TODO: Belajar Java
Deskripsi: Pelajari konsep OOP dan linked list
✓ TODO berhasil ditambahkan!
```

### 2. Melihat Semua TODO
```
Pilih menu: 2

========== DAFTAR TODO ==========
1. [✓] Belajar Java - Pelajari konsep OOP dan linked list
2. [ ] Mengerjakan Tugas - Membuat aplikasi TODO List
3. [ ] Update CV - Tambahkan project baru
================================
```

### 3. Menandai TODO Selesai
```
Pilih menu: 3
Nomor TODO yang ingin ditandai selesai: 2
✓ TODO berhasil ditandai selesai!
```

### 4. Lihat Statistik
```
Pilih menu: 9

╔════════ STATISTIK TODO ════════╗
║ Total TODO        :  3         ║
║ Selesai           :  2         ║
║ Belum Selesai     :  1         ║
║ Progress          : 66.7%      ║
╚════════════════════════════════╝
```

## 🔧 Class Descriptions

### TodoItem.java
Model class yang merepresentasikan satu TODO item dengan:
- `title`: Judul TODO
- `description`: Deskripsi detail
- `completed`: Status penyelesaian (true/false)

**Methods:**
- Getter/Setter untuk title, description, completed
- `toString()`: Menampilkan format TODO dengan status (✓ atau ☐)

### TodoManager.java
Manager class yang mengelola kumpulan TODO menggunakan Doubly Linked List:

**Key Methods:**
- `addTodo(TodoItem item)`: Menambah TODO ke akhir list
- `removeTodo(int index)`: Menghapus TODO pada index tertentu
- `getTodo(int index)`: Mendapatkan TODO pada index tertentu
- `completeTodo(int index)`: Menandai TODO sebagai selesai
- `uncompleteTodo(int index)`: Menandai TODO sebagai belum selesai
- `updateTodo(int index, String title, String desc)`: Update TODO
- `displayAllTodos()`: Tampilkan semua TODO
- `displayCompletedTodos()`: Tampilkan hanya TODO selesai
- `displayIncompleteTodos()`: Tampilkan hanya TODO belum selesai
- `getCompletedCount()`: Hitung TODO selesai
- `getIncompleteCount()`: Hitung TODO belum selesai

### TodoApp.java
Main application class dengan CLI (Command Line Interface):

**Main Methods:**
- `main(String[] args)`: Entry point aplikasi
- `displayMainMenu()`: Tampilkan menu utama
- `addNewTodo()`: Input TODO baru dari user
- `viewAllTodos()`: Tampilkan semua TODO
- `completeTodoItem()`: Mark TODO selesai
- `deleteTodoItem()`: Hapus TODO dengan konfirmasi
- `updateTodoItem()`: Update TODO item
- `showStatistics()`: Tampilkan statistik progress
- `addSampleTodos()`: Tambah sample data awal

## Fitur-Fitur

### 1. User-Friendly Interface
- Menu navigasi yang jelas dan mudah digunakan
- Unicode box drawing untuk tampilan yang menarik
- Input validation untuk mencegah error

### 2. Status Tracking
- TODO dapat ditandai selesai (✓) atau belum (☐)
- Visualisasi status dengan simbol yang jelas
- Tracking progress dalam persen

### 3. Bidirectional Traversal
- Karena menggunakan DLL, bisa traverse dari awal atau akhir
- Optimized search pada list besar
- Support untuk operasi reverse (jika diimplementasikan)

### 4. Data Persistence Runtime
- Data tersimpan selama aplikasi berjalan
- Sample data otomatis ditambahkan saat startup

## Testing

Aplikasi telah ditest dengan:
- ✓ Menambah multiple TODO
- ✓ Menampilkan semua TODO
- ✓ Marking TODO as complete
- ✓ Viewing statistics
- ✓ Menjalankan aplikasi dari start hingga exit

## Complexity Analysis

### Time Complexity
- **Insert (append)**: O(1) - selalu append ke tail
- **Get**: O(n) worst case, O(n/2) average (bidirectional)
- **Remove**: O(n) worst case untuk mencari, O(1) untuk delete
- **Display**: O(n) - harus traverse semua node

### Space Complexity
- **Overall**: O(n) - menyimpan n TODO items
- **Each Node**: O(1) - fixed size per node

## Learning Outcomes

Dengan mengerjakan project ini, Anda dapat memahami:
1. Implementasi Doubly Linked List dari scratch
2. Praktik OOP (encapsulation, abstraction)
3. Menu-driven application dengan input validation
4. Manajemen data dinamis
5. Git & Maven project structure

## Catatan

- Aplikasi berjalan tanpa database eksternal
- Data tidak persistent setelah aplikasi ditutup
- Untuk production use, pertimbangkan menambahkan file persistence (serialization/database)



"# ToDo-List-Maven" 
