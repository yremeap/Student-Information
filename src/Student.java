// Erinn Aemery A. Pineda
// 10 - Electron
// November 16, 2025

public abstract class Student {
    // fields
    private String name;
    private int id;

    // constructor
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // abtract method
    public abstract void performActivity();

    //method
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
