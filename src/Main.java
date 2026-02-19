import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        StudentService service = new StudentService();
        String command;

        System.out.println("Bienvenue dans Student List Manager !");
        printHelp();

        while (true) {
            System.out.print("> ");
            command = sc.nextLine().trim();

            if (command.equalsIgnoreCase("list")) {
                service.printList(students);
            } else if (command.equalsIgnoreCase("add")) {
                System.out.print("ID: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Nom: ");
                String name = sc.nextLine();
                System.out.print("Âge: ");
                int age = Integer.parseInt(sc.nextLine());
                service.addStudent(students, new Student(id, name, age));
            } else if (command.equalsIgnoreCase("remove")) {
                System.out.print("ID à supprimer: ");
                int id = Integer.parseInt(sc.nextLine());
                service.removeStudent(students, id);
            } else if (command.equalsIgnoreCase("help")) {
                printHelp();
            } else if (command.equalsIgnoreCase("quit")) {
                System.out.println("Au revoir !");
                break;
            } else {
                System.out.println("Commande inconnue !");
            }
        }
    }

    private static void printHelp() {
        System.out.println("Commandes disponibles :");
        System.out.println("list   - Afficher tous les étudiants");
        System.out.println("add    - Ajouter un étudiant");
        System.out.println("remove - Supprimer un étudiant par ID");
        System.out.println("help   - Afficher l'aide");
        System.out.println("quit   - Quitter le programme");
    }
}
