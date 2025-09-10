package SS7_ex06;

public class Category {

    // attribute
    String id;
    String name;
    String description;

    // default Constructor
    public Category() {
    }

    // method
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void displayInfo() {
        System.out.printf("ID: %s, Tên: %s, Mô tả: %s\n", id, name, description);
    }
}
