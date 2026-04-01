package users;

// Herança Simples: Admin estende a classe abstrata User [cite: 57, 59]
public class Admin extends User {

    public Admin(String name, String id) {
        super(name, id); // Construtor que inicializa a superclasse
    }

    @Override
    public void displayInfo() {
        // Polimorfismo: Comportamento diferente para exibir dados do Admin
        System.out.println("Administrator: " + getName() + " (System Access Level: High)");
    }

    @Override
    public boolean login(String username, String password) {
        // Implementação da interface Authenticatable
        return true;
    }

    // Regra de Negócio: Método exclusivo para o Admin registrar o resultado real
    public void registerFinalScore(String matchInfo, int scoreA, int scoreB) {
        System.out.println("Official result for " + matchInfo + " set to: " + scoreA + " x " + scoreB);
    }
}