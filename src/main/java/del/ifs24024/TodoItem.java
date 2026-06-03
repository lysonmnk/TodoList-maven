package del.ifs24024;

/**
 * Represents a single TODO item with a title, description, and completion status.
 */
public class TodoItem {
  private String title;
  private String description;
  private boolean completed;

  /**
   * Constructor for TodoItem.
   *
   * @param title The title of the TODO item
   * @param description The description of the TODO item
   */
  public TodoItem(String title, String description) {
    this.title = title;
    this.description = description;
    this.completed = false;
  }

  /**
   * Gets the title of the TODO item.
   *
   * @return The title
   */
  public String getTitle() {
    return title;
  }

  /**
   * Sets the title of the TODO item.
   *
   * @param title The new title
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * Gets the description of the TODO item.
   *
   * @return The description
   */
  public String getDescription() {
    return description;
  }

  /**
   * Sets the description of the TODO item.
   *
   * @param description The new description
   */
  public void setDescription(String description) {
    this.description = description;
  }

  /**
   * Checks if the TODO item is completed.
   *
   * @return True if completed, false otherwise
   */
  public boolean isCompleted() {
    return completed;
  }

  /**
   * Marks the TODO item as completed or not completed.
   *
   * @param completed The completion status
   */
  public void setCompleted(boolean completed) {
    this.completed = completed;
  }

  /**
   * Returns a string representation of the TODO item.
   *
   * @return A formatted string of the item
   */
  @Override
  public String toString() {
    String status = completed ? "[✓]" : "[ ]";
    return status + " " + title + " - " + description;
  }
}
