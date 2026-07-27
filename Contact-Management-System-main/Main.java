import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();

        while (true) {
            System.out.println("\n--- Contact Management System ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Search by Name");
            System.out.println("3. Search by Phone");
            System.out.println("4. Delete Contact");
            System.out.println("5. View All Contacts");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    manager.addContact(new Contact(name, phone, email));
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    manager.searchByName(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Enter phone: ");
                    manager.searchByPhone(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter name to delete: ");
                    manager.deleteContact(sc.nextLine());
                    break;

                case 5:
                    manager.viewContacts();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
