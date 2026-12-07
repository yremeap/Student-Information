// Erinn Aemery A. Pineda
// 10 - Electron
// November 16, 2025

public class StudentLeader extends Student implements ClubMember {
    private String clubName;

    // constructor
    public StudentLeader(String name, int id, String clubName) {
        super(name, id);
        this.clubName = clubName;
    }

    @Override
    public void performActivity() {
        System.out.println("Activity: organizes a school event");
    }
    
    // OpenAI (November 15, 2025). Code assistance by ChatGPT. Prompt: 'in java, how do you implement in a subclass'.
    // implementation 
    @Override
    public void joinClub(String clubName) {
        System.out.println("Club Name: " + clubName);
    }
    
    public String getClubName() {
        return clubName;
    }
}