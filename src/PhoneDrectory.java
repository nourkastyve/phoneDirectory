import java.util.*;

public class PhoneDrectory {
    private Map<String, Contact> contacts = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public  void addContact(){
        System.out.println("Enter the name of contact");
        String name = scanner.nextLine().trim();
        System.out.println("Enter the number phone");
        String numberPhone = scanner.nextLine().trim();

        if (numberPhone.isEmpty() || name.isEmpty()) {
            System.out.println("Name is Empty or the phoneNumber");
            return;
        }
        contacts.put(name.toLowerCase(), new Contact(name, numberPhone));
        System.out.println("contact added successfully!");
    }

    public void  searchContact(){
        System.out.println("Enter the name of contact");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()){
            System.out.println("your name is empty good bye");
            return;
        }
        findContact(name).ifPresentOrElse(
                contact -> System.out.println(" "+ contact),
                () -> System.out.println(" Le contatc est non trouvé. ")
        );
    }
    public Optional<Contact> findContact(String name){
        return Optional.ofNullable(contacts.get(name.toLowerCase()));
    }
    public void listContacts(){
         if (contacts.isEmpty()){
             System.out.println("Phone Directory is empty");
             return;
         }
        for (Map.Entry<String, Contact> e:
        contacts.entrySet()){
            System.out.println(e.getKey() + " :"+ e.getValue());
        }
    }
    public  void deleteContact(){
        if (contacts.isEmpty()){
            System.out.println("Not Contact to delete");
            return;
        }
        System.out.println("Enter the Name of contact");
        String name = scanner.nextLine().trim();
        contacts.remove(name.toLowerCase());

    }
}
