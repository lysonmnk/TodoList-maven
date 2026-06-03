package del.ifs24024;

import java.util.Scanner;

/**
 * TodoApp - Aplikasi TODO List berbasis console dengan interface menu interaktif.
 * Memungkinkan pengguna untuk menambah, menghapus, mengupdate, dan menandai TODO sebagai selesai.
 */
public class TodoApp {
  private static TodoManager todoManager;
  private static Scanner scanner;

  /**
   * Main method yang menjalankan aplikasi TODO List.
   *
   * @param args Command line arguments (tidak digunakan)
   */
  public static void main(String[] args) {
    todoManager = new TodoManager();
    scanner = new Scanner(System.in);

    // Menambah sample data
    addSampleTodos();

    // Loop menu utama
    boolean running = true;
    while (running) {
      displayMainMenu();
      String choice = scanner.nextLine().trim();

      switch (choice) {
        case "1":
          addNewTodo();
          break;
        case "2":
          viewAllTodos();
          break;
        case "3":
          completeTodoItem();
          break;
        case "4":
          uncompleteTodoItem();
          break;
        case "5":
          deleteTodoItem();
          break;
        case "6":
          updateTodoItem();
          break;
        case "7":
          viewCompletedTodos();
          break;
        case "8":
          viewIncompleteTodos();
          break;
        case "9":
          showStatistics();
          break;
        case "0":
          running = false;
          exitApp();
          break;
        default:
          System.out.println("Pilihan tidak valid. Silakan coba lagi.");
      }
    }
  }

  /**
   * Menampilkan menu utama aplikasi.
   */
  private static void displayMainMenu() {
    System.out.println("\n╔════════════════════════════════╗");
    System.out.println("║      APLIKASI TODO LIST        ║");
    System.out.println("╚════════════════════════════════╝");
    System.out.println("1. Tambah TODO Baru");
    System.out.println("2. Lihat Semua TODO");
    System.out.println("3. Tandai TODO Selesai");
    System.out.println("4. Tandai TODO Belum Selesai");
    System.out.println("5. Hapus TODO");
    System.out.println("6. Update TODO");
    System.out.println("7. Lihat TODO Selesai");
    System.out.println("8. Lihat TODO Belum Selesai");
    System.out.println("9. Statistik TODO");
    System.out.println("0. Keluar");
    System.out.print("\nPilih menu (0-9): ");
  }

  /**
   * Menambah TODO item baru.
   */
  private static void addNewTodo() {
    System.out.println("\n--- Tambah TODO Baru ---");
    System.out.print("Judul TODO: ");
    String title = scanner.nextLine().trim();

    if (title.isEmpty()) {
      System.out.println("Judul tidak boleh kosong!");
      return;
    }

    System.out.print("Deskripsi: ");
    String description = scanner.nextLine().trim();

    TodoItem newTodo = new TodoItem(title, description);
    todoManager.addTodo(newTodo);
    System.out.println("✓ TODO berhasil ditambahkan!");
  }

  /**
   * Menampilkan semua TODO items.
   */
  private static void viewAllTodos() {
    todoManager.displayAllTodos();
  }

  /**
   * Menandai TODO sebagai selesai.
   */
  private static void completeTodoItem() {
    if (todoManager.isEmpty()) {
      System.out.println("\nTidak ada TODO untuk ditandai selesai.");
      return;
    }

    todoManager.displayAllTodos();
    System.out.print("Masukkan nomor TODO yang ingin ditandai selesai: ");

    try {
      int index = Integer.parseInt(scanner.nextLine().trim()) - 1;

      if (index < 0 || index >= todoManager.getSize()) {
        System.out.println("Nomor TODO tidak valid!");
        return;
      }

      if (todoManager.completeTodo(index)) {
        System.out.println("✓ TODO berhasil ditandai selesai!");
      }
    } catch (NumberFormatException e) {
      System.out.println("Input tidak valid. Masukkan angka.");
    }
  }

  /**
   * Menandai TODO sebagai belum selesai.
   */
  private static void uncompleteTodoItem() {
    if (todoManager.isEmpty()) {
      System.out.println("\nTidak ada TODO untuk ditandai belum selesai.");
      return;
    }

    todoManager.displayAllTodos();
    System.out.print("Masukkan nomor TODO yang ingin ditandai belum selesai: ");

    try {
      int index = Integer.parseInt(scanner.nextLine().trim()) - 1;

      if (index < 0 || index >= todoManager.getSize()) {
        System.out.println("Nomor TODO tidak valid!");
        return;
      }

      if (todoManager.uncompleteTodo(index)) {
        System.out.println("✓ TODO berhasil ditandai belum selesai!");
      }
    } catch (NumberFormatException e) {
      System.out.println("Input tidak valid. Masukkan angka.");
    }
  }

  /**
   * Menghapus TODO item.
   */
  private static void deleteTodoItem() {
    if (todoManager.isEmpty()) {
      System.out.println("\nTidak ada TODO untuk dihapus.");
      return;
    }

    todoManager.displayAllTodos();
    System.out.print("Masukkan nomor TODO yang ingin dihapus: ");

    try {
      int index = Integer.parseInt(scanner.nextLine().trim()) - 1;

      if (index < 0 || index >= todoManager.getSize()) {
        System.out.println("Nomor TODO tidak valid!");
        return;
      }

      System.out.print("Apakah Anda yakin ingin menghapus? (y/n): ");
      String confirm = scanner.nextLine().trim().toLowerCase();

      if (confirm.equals("y")) {
        if (todoManager.removeTodo(index)) {
          System.out.println("✓ TODO berhasil dihapus!");
        }
      } else {
        System.out.println("Penghapusan dibatalkan.");
      }
    } catch (NumberFormatException e) {
      System.out.println("Input tidak valid. Masukkan angka.");
    }
  }

  /**
   * Update TODO item.
   */
  private static void updateTodoItem() {
    if (todoManager.isEmpty()) {
      System.out.println("\nTidak ada TODO untuk diupdate.");
      return;
    }

    todoManager.displayAllTodos();
    System.out.print("Masukkan nomor TODO yang ingin diupdate: ");

    try {
      int index = Integer.parseInt(scanner.nextLine().trim()) - 1;

      if (index < 0 || index >= todoManager.getSize()) {
        System.out.println("Nomor TODO tidak valid!");
        return;
      }

      System.out.print("Judul TODO baru: ");
      String newTitle = scanner.nextLine().trim();

      if (newTitle.isEmpty()) {
        System.out.println("Judul tidak boleh kosong!");
        return;
      }

      System.out.print("Deskripsi baru: ");
      String newDescription = scanner.nextLine().trim();

      if (todoManager.updateTodo(index, newTitle, newDescription)) {
        System.out.println("✓ TODO berhasil diupdate!");
      }
    } catch (NumberFormatException e) {
      System.out.println("Input tidak valid. Masukkan angka.");
    }
  }

  /**
   * Menampilkan TODO yang selesai.
   */
  private static void viewCompletedTodos() {
    todoManager.displayCompletedTodos();
  }

  /**
   * Menampilkan TODO yang belum selesai.
   */
  private static void viewIncompleteTodos() {
    todoManager.displayIncompleteTodos();
  }

  /**
   * Menampilkan statistik TODO.
   */
  private static void showStatistics() {
    System.out.println("\n╔════════ STATISTIK TODO ════════╗");
    System.out.println("║ Total TODO        : " + String.format("%2d", todoManager.getSize())
        + "              ║");
    System.out.println("║ Selesai           : " + String.format("%2d", todoManager.getCompletedCount())
        + "              ║");
    System.out.println("║ Belum Selesai     : "
        + String.format("%2d", todoManager.getIncompleteCount()) + "              ║");

    if (todoManager.getSize() > 0) {
      double percentage = (double) todoManager.getCompletedCount() / todoManager.getSize() * 100;
      System.out.println("║ Progress          : " + String.format("%.1f%%", percentage)
          + "            ║");
    }

    System.out.println("╚══════════════════════════════╝\n");
  }

  /**
   * Menampilkan pesan keluar aplikasi.
   */
  private static void exitApp() {
    System.out.println(
        "\n╔════════════════════════════════╗");
    System.out.println("║   Terima kasih telah menggunakan   ║");
    System.out.println("║       APLIKASI TODO LIST           ║");
    System.out.println("║      Selamat Tinggal! Sampai Jumpa!║");
    System.out.println("╚════════════════════════════════╝\n");
    scanner.close();
  }

  /**
   * Menambah sample TODO items untuk testing.
   */
  private static void addSampleTodos() {
    todoManager.addTodo(new TodoItem("Belajar Java",
        "Pelajari konsep OOP dan struktur data linked list"));
    todoManager.addTodo(new TodoItem("Mengerjakan Tugas P3",
        "Membuat aplikasi TODO List dengan DoubleLinkedList"));
    todoManager.addTodo(new TodoItem("Mengerjakan Project Akhir",
        "Implementasi algoritma pencarian dan sorting"));

    // Tandai satu item sebagai selesai
    todoManager.completeTodo(0);
  }
}
