// Erinn Aemery A. Pineda
// 10 - Electron
// November 16, 2025

public class RegularStudent extends Student {

    // contructor
    public RegularStudent(String name, int id) {
        super(name, id);
    }

    // override
    @Override
    public void performActivity() {
        System.out.println("Actvitiy: joins a school event");
    }
}