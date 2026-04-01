package users;

public class Participant extends User {
    private int totalPoints;

    public Participant(String name, String id) {
        super(name, id);
        this.totalPoints = 0;
    }

    @Override
    public void displayInfo() {
        System.out.println("Participant: " + getName() + " | Points: " + totalPoints);
    }

    @Override
    public boolean login(String username, String password) {
        // Lógica simples de login para o trabalho [cite: 21]
        return true;
    }

    public void addPoints(int points) {
        this.totalPoints += points;
    }
}