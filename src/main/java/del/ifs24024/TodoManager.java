package del.ifs24024;

/**
 * Manages a collection of TODO items using a doubly linked list structure.
 * Provides operations to add, remove, update, and display TODO items.
 */
public class TodoManager {
  private Node head;
  private Node tail;
  private int size;

  /**
   * Inner class representing a node in the TODO list.
   */
  private class Node {
    TodoItem item;
    Node next;
    Node prev;

    Node(TodoItem item) {
      this.item = item;
    }
  }

  /**
   * Constructor for TodoManager - initializes an empty TODO list.
   */
  public TodoManager() {
    this.head = null;
    this.tail = null;
    this.size = 0;
  }

  /**
   * Adds a new TODO item to the end of the list.
   *
   * @param item The TODO item to add
   */
  public void addTodo(TodoItem item) {
    Node newNode = new Node(item);
    if (size == 0) {
      head = newNode;
      tail = newNode;
    } else {
      tail.next = newNode;
      newNode.prev = tail;
      tail = newNode;
    }
    size++;
  }

  /**
   * Removes a TODO item at the specified index.
   *
   * @param index The index of the item to remove
   * @return True if removal was successful, false otherwise
   */
  public boolean removeTodo(int index) {
    if (index < 0 || index >= size) {
      return false;
    }

    Node node = getNode(index);
    if (node == null) {
      return false;
    }

    if (size == 1) {
      head = null;
      tail = null;
    } else if (node == head) {
      head = head.next;
      head.prev = null;
    } else if (node == tail) {
      tail = tail.prev;
      tail.next = null;
    } else {
      node.prev.next = node.next;
      node.next.prev = node.prev;
    }

    size--;
    return true;
  }

  /**
   * Gets the TODO item at the specified index.
   *
   * @param index The index of the item
   * @return The TODO item, or null if index is out of bounds
   */
  public TodoItem getTodo(int index) {
    Node node = getNode(index);
    return node != null ? node.item : null;
  }

  /**
   * Gets a node at the specified index (helper method).
   *
   * @param index The index of the node
   * @return The node, or null if index is out of bounds
   */
  private Node getNode(int index) {
    if (index < 0 || index >= size) {
      return null;
    }

    Node temp;
    if (index < size / 2) {
      temp = head;
      for (int i = 0; i < index; i++) {
        temp = temp.next;
      }
    } else {
      temp = tail;
      for (int i = size - 1; i > index; i--) {
        temp = temp.prev;
      }
    }
    return temp;
  }

  /**
   * Marks a TODO item as completed at the specified index.
   *
   * @param index The index of the item
   * @return True if successful, false otherwise
   */
  public boolean completeTodo(int index) {
    TodoItem item = getTodo(index);
    if (item != null) {
      item.setCompleted(true);
      return true;
    }
    return false;
  }

  /**
   * Marks a TODO item as incomplete at the specified index.
   *
   * @param index The index of the item
   * @return True if successful, false otherwise
   */
  public boolean uncompleteTodo(int index) {
    TodoItem item = getTodo(index);
    if (item != null) {
      item.setCompleted(false);
      return true;
    }
    return false;
  }

  /**
   * Updates the title and description of a TODO item.
   *
   * @param index The index of the item
   * @param newTitle The new title
   * @param newDescription The new description
   * @return True if successful, false otherwise
   */
  public boolean updateTodo(int index, String newTitle, String newDescription) {
    TodoItem item = getTodo(index);
    if (item != null) {
      item.setTitle(newTitle);
      item.setDescription(newDescription);
      return true;
    }
    return false;
  }

  /**
   * Gets the total number of TODO items.
   *
   * @return The size of the list
   */
  public int getSize() {
    return size;
  }

  /**
   * Checks if the TODO list is empty.
   *
   * @return True if empty, false otherwise
   */
  public boolean isEmpty() {
    return size == 0;
  }

  /**
   * Displays all TODO items with their index numbers.
   */
  public void displayAllTodos() {
    if (isEmpty()) {
      System.out.println("\nTidak ada TODO items. Daftar kosong!");
      return;
    }

    System.out.println("\n========== DAFTAR TODO ==========");
    Node temp = head;
    int index = 1;
    while (temp != null) {
      System.out.println(index + ". " + temp.item);
      temp = temp.next;
      index++;
    }
    System.out.println("================================\n");
  }

  /**
   * Displays only completed TODO items.
   */
  public void displayCompletedTodos() {
    System.out.println("\n===== TODO YANG SELESAI =====");
    Node temp = head;
    int index = 1;
    boolean found = false;
    while (temp != null) {
      if (temp.item.isCompleted()) {
        System.out.println(index + ". " + temp.item);
        found = true;
      }
      temp = temp.next;
      index++;
    }
    if (!found) {
      System.out.println("Tidak ada TODO yang selesai.");
    }
    System.out.println("=============================\n");
  }

  /**
   * Displays only incomplete TODO items.
   */
  public void displayIncompleteTodos() {
    System.out.println("\n===== TODO YANG BELUM SELESAI =====");
    Node temp = head;
    int index = 1;
    boolean found = false;
    while (temp != null) {
      if (!temp.item.isCompleted()) {
        System.out.println(index + ". " + temp.item);
        found = true;
      }
      temp = temp.next;
      index++;
    }
    if (!found) {
      System.out.println("Semua TODO sudah selesai!");
    }
    System.out.println("==================================\n");
  }

  /**
   * Gets count of completed TODO items.
   *
   * @return The number of completed items
   */
  public int getCompletedCount() {
    int count = 0;
    Node temp = head;
    while (temp != null) {
      if (temp.item.isCompleted()) {
        count++;
      }
      temp = temp.next;
    }
    return count;
  }

  /**
   * Gets count of incomplete TODO items.
   *
   * @return The number of incomplete items
   */
  public int getIncompleteCount() {
    return size - getCompletedCount();
  }
}
