package MasteringArray.ArrayList;

import java.util.ArrayList;

public class PhoneContactPractice {
    static void main(String[] args) {
        //create new contact
        Contact reiy = Contact.createContact("reiy404", "010544911");
        Contact mean = Contact.createContact("Kimmean", "010544911");
        Contact nana = Contact.createContact("Bun SoKunRatana", "010544911");
        //
        Contact leang = Contact.createContact("Phea Kimleang", "010544911");
        //instantiates MobilePhone
        MobilePhone myPhone = new MobilePhone("010544911");
        //add new Contact
        System.out.println("Add New Contact: " + myPhone.addNewContact(reiy));
        System.out.println("Add New Contact: " + myPhone.addNewContact(mean));
        System.out.println("Add New Contact: " + myPhone.addNewContact(nana));
        //update Contact old to new
        System.out.println("Update Contact: " + myPhone.updateContact(reiy, leang));
        //find contact index by contact variable
        System.out.println("Find Contact: Index " + myPhone.findContact(nana));
        //find contact index by name
        System.out.println("Find Contact: Index " + myPhone.findContact("Bun SoKunRatana"));
        //query contact
        Contact found = myPhone.queryContact("Kimmean");
        System.out.println("Query Contact Of Kimmean: " + (found != null ? found.getPhone() : "not found -null- "));
        System.out.println("Query Contact: " + myPhone.queryContact("haha"));

        System.out.println("-".repeat(30));
        myPhone.printContact();
    }
    public static class Contact{
        private String name;
        private String phone;
        public Contact(String name, String phone){
            this.name = name;
            this.phone = phone;
        }
        public static Contact createContact(String name, String phone){
            return new Contact(name, phone);
        }

        public String getName(){
            return name;
        }

        public String getPhone(){
            return phone;
        }
    }
    public static class MobilePhone{
        public String myNumber;
        public ArrayList<Contact> myContact;
        public MobilePhone(String myNumber){
            this.myNumber = myNumber;
            this.myContact = new ArrayList<>();
        }
        public boolean addNewContact(Contact contact){
            if (findContact(contact.getName()) < 0){
                myContact.add(contact);
                return true;
            }
            return false;
        }
        public boolean updateContact(Contact oldContact, Contact newContact){
            int index = findContact(oldContact);
            if (index >= 0){
                myContact.set(index, newContact);
                return true;
            }
            return false;
        }
        public Contact queryContact(String contact){
            int index = findContact(contact);
            if (index >= 0){
                return myContact.get(index);
            }
            return null;
        }
        public int findContact(Contact contact){
            return findContact(contact.getName());
        }
        public int findContact(String contact){
            for (int i = 0; i < myContact.size(); i++){
                if (myContact.get(i).getName().equals(contact)){
                    return i;
                }
            }
                return -1;
        }
        public void printContact(){
            for (int i = 0; i < myContact.size();i++){
                System.out.println(i + 1 + ". " +
                        myContact.get(i).getName() +
                        " -> " +
                        myContact.get(i).getPhone());
            }
        }
    }
}