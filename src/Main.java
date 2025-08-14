import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("=== ANNUAIRE TÉLÉPHONIQUE ===");
        PhoneDrectory phoneDrectory = new PhoneDrectory();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            displayMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> phoneDrectory.addContact();
                case "2" -> phoneDrectory.searchContact();
                case "3" -> phoneDrectory.listContacts();
                case "4" -> phoneDrectory.deleteContact();
                case "5" -> {
                    System.out.println("Fermeture de l'annuaire...");
                    return;
                }
                default -> System.out.println("Option invalide. Réessayez.");
            }
        }
    }
    private static void displayMenu() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Ajouter un contact");
        System.out.println("2. Rechercher un contact");
        System.out.println("3. Lister tous les contacts");
        System.out.println("4. Supprimer un contact");
        System.out.println("5. Quitter");
        System.out.print("Votre choix : ");
    }

}