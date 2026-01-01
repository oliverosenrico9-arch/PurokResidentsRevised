import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class PurokResidents {
    
   
    static Purok[] puroks = new Purok[5];
    
    
    static int purokCount = 0;
    
   
    static Scanner scan = new Scanner(System.in);
    
    
    private static final Pattern NAME_PATTERN = Pattern.compile("^[A-Za-z\\s'-]+$");
    private static final Pattern CONTACT_PATTERN = Pattern.compile("^[0-9]{10,11}$");
    private static final Pattern GENDER_PATTERN = Pattern.compile("^(Male|Female|Other)$", Pattern.CASE_INSENSITIVE);
    private static final Pattern PUROK_NAME_PATTERN = Pattern.compile("^[A-Za-z0-9\\s-]+$");
    
    
    static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        Matcher matcher = NAME_PATTERN.matcher(name.trim());
        return matcher.matches();
    }
    
    static boolean isValidContact(String contact) {
        if (contact == null || contact.trim().isEmpty()) {
            return false;
        }
        Matcher matcher = CONTACT_PATTERN.matcher(contact.trim());
        return matcher.matches();
    }
    
    static boolean isValidGender(String gender) {
        if (gender == null || gender.trim().isEmpty()) {
            return false;
        }
        Matcher matcher = GENDER_PATTERN.matcher(gender.trim());
        return matcher.matches();
    }
    
    static boolean isValidPurokName(String purokName) {
        if (purokName == null || purokName.trim().isEmpty()) {
            return false;
        }
        Matcher matcher = PUROK_NAME_PATTERN.matcher(purokName.trim());
        return matcher.matches();
    }
    
    public static void main(String[] args) {
      
      
        System.out.println("   PUROK RESIDENTS DIRECTORY SYSTEM");
        System.out.println("****************************************");
        System.out.println("  This program helps manage residents.");
       
        
        
        boolean keepRunning = true;
        while (keepRunning) {
            
            showMenu();
            
            
            System.out.print("Enter your choice (1-7): ");
            String choice = scan.nextLine();
            
           
            if (choice.equals("1")) {
                addResident();
            }
            else if (choice.equals("2")) {
                searchResident();
            }
            else if (choice.equals("3")) {
                editResident();
            }
            else if (choice.equals("4")) {
                displayAllResidents();
            }
            else if (choice.equals("5")) {
                displayByPurok();
            }
            else if (choice.equals("6")) {
                countResidents();
            }
            else if (choice.equals("7")) {
                System.out.println("\nThank you! Goodbye!");
                keepRunning = false; // Stop the loop
            }
            else {
                System.out.println("\nInvalid choice! Please enter 1-7.");
            }
            
            
            if (keepRunning) {
                System.out.println("\nPress Enter to continue...");
                scan.nextLine();
            }
        }
        
        scan.close();
    }
    
    
    static void showMenu() {
        System.out.println("\n         MAIN MENU ");
        System.out.println("1. Add Resident");
        System.out.println("2. Search Resident by Name");
        System.out.println("3. Edit Resident Information");
        System.out.println("4. Display All Residents");
        System.out.println("5. Display Residents by Purok");
        System.out.println("6. Count Residents per Purok");
        System.out.println("7. Exit Program");
        
    }
    
   
    static void addResident() {
        System.out.println("\n********* ADD RESIDENT *********");
        
        
        if (purokCount == 0) {
            System.out.println("No puroks exist yet. Creating a new purok...");
            System.out.print("Enter Purok Name: ");
            String purokName = scan.nextLine().trim();
            
            if (purokName.isEmpty()) {
                System.out.println("Purok name cannot be empty!");
                return;
            }
            
            if (!isValidPurokName(purokName)) {
                System.out.println("Invalid purok name! Name should contain only letters, numbers, spaces, and hyphens.");
                return;
            }
            
            puroks[0] = new Purok(purokName);
            purokCount++;
            System.out.println("Purok '" + purokName + "' created successfully!");
        }
    
            
        
        System.out.println("\nAvailable Puroks:");
        for (int i = 0; i < purokCount; i++) {
            System.out.println((i + 1) + ". " + puroks[i].getName());
        }
        
        // Show option to create new purok if not at maximum
        if (purokCount < 5) {
            System.out.println((purokCount + 1) + ". Create New Purok");
            System.out.println("   (You can create up to " + (5 - purokCount) + " more purok(s))");
        }
        else {
            System.out.println("\nMaximum of 5 puroks reached.");
        }
        
        int maxOption = purokCount < 5 ? purokCount + 1 : purokCount;
        System.out.print("\nSelect purok (1-" + maxOption + "): ");
        String purokChoice = scan.nextLine();
        
       
        int purokNum = -1;
        try {
            purokNum = Integer.parseInt(purokChoice) - 1; 
        }
        catch (Exception e) {
            System.out.println("Invalid input! Please enter a number.");
            return;
        }
        
        // Check if user wants to create a new purok
        if (purokNum == purokCount && purokCount < 5) {
            System.out.print("Enter New Purok Name: ");
            String purokName = scan.nextLine().trim();
            
            if (purokName.isEmpty()) {
                System.out.println("Purok name cannot be empty!");
                return;
            }
            
            if (!isValidPurokName(purokName)) {
                System.out.println("Invalid purok name! Name should contain only letters, numbers, spaces, and hyphens.");
                return;
            }
            
            // Check for duplicate purok names
            for (int i = 0; i < purokCount; i++) {
                if (puroks[i].getName().equalsIgnoreCase(purokName)) {
                    System.out.println("This purok already exists!");
                    return;
                }
            }
            
            puroks[purokCount] = new Purok(purokName);
            purokNum = purokCount;
            purokCount++;
            System.out.println("Purok '" + purokName + "' created successfully!");
        }
        else if (purokNum < 0 || purokNum >= purokCount) {
            System.out.println("Invalid purok selection!");
            return;
        }
        
       
        System.out.print("Enter Full Name: ");
        String name = scan.nextLine().trim();
        if (!isValidName(name)) {
            System.out.println("Invalid name! Name should contain only letters, spaces, hyphens, and apostrophes.");
            return;
        }
        
        System.out.print("Enter Age: ");
        String ageInput = scan.nextLine().trim();
        
        System.out.print("Enter Gender (Male/Female/Other): ");
        String gender = scan.nextLine().trim();
        if (!isValidGender(gender)) {
            System.out.println("Invalid gender! Please enter Male, Female, or Other.");
            return;
        }
        gender = gender.substring(0, 1).toUpperCase() + gender.substring(1).toLowerCase();
        
        System.out.print("Enter Contact Number (10-11 digits): ");
        String contact = scan.nextLine().trim();
        if (!isValidContact(contact)) {
            System.out.println("Invalid contact number! Please enter 10-11 digits only.");
            return;
        }
        
        System.out.print("Enter Address: ");
        String address = scan.nextLine().trim();
        if (address.isEmpty()) {
            System.out.println("Address cannot be empty!");
            return;
        }
        
       
        int age = 0;
        try {
            age = Integer.parseInt(ageInput);
            if (age < 0 || age > 150) {
                System.out.println("Invalid age! Age must be between 0 and 150.");
                return;
            }
        }
        catch (Exception e) {
            System.out.println("Invalid age! Please enter a number.");
            return;
        }
        
       
        Resident newResident = new Resident(name, age, gender, contact, address);
        
      
        if (puroks[purokNum].addResident(newResident)) {
            System.out.println("\nResident added successfully!");
        }
        else {
            System.out.println("\nError: Could not add resident. Maybe purok is full or resident already exists.");
        }
    }
    
    
   
    static void searchResident() {
        if (purokCount == 0) {
            System.out.println("No puroks exist yet!");
            return;
        }
        
        System.out.println("\n*********** SEARCH RESIDENT ***********");
        System.out.print("Enter name to search: ");
        String searchName = scan.nextLine().trim();
        
        // Use regex to validate search input contains only valid characters
        if (!searchName.matches("^[A-Za-z\\s'-]*$")) {
            System.out.println("Invalid search input! Please use only letters, spaces, hyphens, and apostrophes.");
            return;
        }
        searchName = searchName.toLowerCase();
        
        boolean found = false;
        
        
        for (int i = 0; i < purokCount; i++) {
            Resident[] residents = puroks[i].getResidents();
            int count = puroks[i].getResidentCount();
            
            
            for (int j = 0; j < count; j++) {
                // Check if name matches (case doesn't matter)
                if (residents[j].getName().toLowerCase().contains(searchName)) {
                    if (!found) {
                        System.out.println("\nSearch Results:");
                        System.out.println("----------------------------------------");
                        found = true;
                    }
                    System.out.println("Purok: " + puroks[i].getName());
                    residents[j].displayInfo();
                    System.out.println("----------------------------------------");
                }
            }
        }
        
        if (!found) {
            System.out.println("\nNo residents found with name containing '" + searchName + "'");
        }
    }
    
    
    static void editResident() {
        if (purokCount == 0) {
            System.out.println("No puroks exist yet!");
            return;
        }
        
        System.out.println("\n*********** EDIT RESIDENT ***********");
        
       
        System.out.println("\nAvailable Puroks:");
        for (int i = 0; i < purokCount; i++) {
            System.out.println((i + 1) + ". " + puroks[i].getName());
        }
        
        
        System.out.print("\nSelect purok (1-" + purokCount + "): ");
        String purokChoice = scan.nextLine();
        
        int purokNum = -1;
        try {
            purokNum = Integer.parseInt(purokChoice) - 1;
        }
        catch (Exception e) {
            System.out.println("Invalid input!");
            return;
        }
        
        if (purokNum < 0 || purokNum >= purokCount) {
            System.out.println("Invalid purok selection!");
            return;
        }
        
        
        puroks[purokNum].displayResidents();
        
        
        System.out.print("\nEnter resident number to edit: ");
        String residentChoice = scan.nextLine();
        
        int residentNum = -1;
        try {
            residentNum = Integer.parseInt(residentChoice) - 1;
        }
        catch (Exception e) {
            System.out.println("Invalid input!");
            return;
        }
        
        
        Resident resident = puroks[purokNum].getResident(residentNum);
        if (resident == null) {
            System.out.println("Resident not found!");
            return;
        }
        
        
        System.out.println("\nCurrent Information:");
        resident.displayInfo();
        
        
        System.out.println("\nEnter new information (press Enter to keep current value):");
        
        System.out.print("Full Name [" + resident.getName() + "]: ");
        String name = scan.nextLine().trim();
        if (name.isEmpty()) {
            name = resident.getName();
        }
        else if (!isValidName(name)) {
            System.out.println("Invalid name! Name should contain only letters, spaces, hyphens, and apostrophes. Keeping old value.");
            name = resident.getName();
        }
        
        System.out.print("Age [" + resident.getAge() + "]: ");
        String ageInput = scan.nextLine().trim();
        int age = resident.getAge();
        if (!ageInput.isEmpty()) {
            try {
                age = Integer.parseInt(ageInput);
                if (age < 0 || age > 150) {
                    System.out.println("Invalid age! Age must be between 0 and 150. Keeping old value.");
                    age = resident.getAge();
                }
            }
            catch (Exception e) {
                System.out.println("Invalid age, keeping old value.");
            }
        }
        
        System.out.print("Gender [" + resident.getGender() + "]: ");
        String gender = scan.nextLine().trim();
        if (gender.isEmpty()) {
            gender = resident.getGender();
        }
        else if (!isValidGender(gender)) {
            System.out.println("Invalid gender! Please enter Male, Female, or Other. Keeping old value.");
            gender = resident.getGender();
        }
        else {
            gender = gender.substring(0, 1).toUpperCase() + gender.substring(1).toLowerCase();
        }
        
        System.out.print("Contact Number [" + resident.getContact() + "]: ");
        String contact = scan.nextLine().trim();
        if (contact.isEmpty()) {
            contact = resident.getContact();
        }
        else if (!isValidContact(contact)) {
            System.out.println("Invalid contact number! Please enter 10-11 digits only. Keeping old value.");
            contact = resident.getContact();
        }
        
        System.out.print("Address [" + resident.getAddress() + "]: ");
        String address = scan.nextLine().trim();
        if (address.isEmpty()) {
            address = resident.getAddress();
        }
        
        
        Resident updated = new Resident(name, age, gender, contact, address);
        
        
        if (puroks[purokNum].updateResident(residentNum, updated)) {
            System.out.println("\nResident information updated successfully!");
        }
        else {
            System.out.println("\nUpdate failed!");
        }
    }
    
  
    static void displayAllResidents() {
        if (purokCount == 0) {
            System.out.println("No puroks exist yet!");
            return;
        }
        
        System.out.println("\n*********** ALL RESIDENTS ***********");
        
        int total = 0;
        int residentNumber = 1; 
        
        
        for (int i = 0; i < purokCount; i++) {
             if (puroks[i] != null) {
               Resident[] residents = puroks[i].getResidents();
               int count = puroks[i].getResidentCount();
                 
               for(int j = 0; j < count; j++) {
                   if (residents[j] != null) {
                     Resident r = residents[j];
            System.out.println(residentNumber + "." + r.getName() + "|" + r.getAge() + "|" + r.getGender() + "|" + r.getContact() + "|" + r.getAddress());
                     residentNumber++;
                     total++;
             

              }
          }   
       }
   }
  
      
        if (total == 0) {
            System.out.println("No residents recorded yet.");
        }
        else {
            System.out.println("\nTotal residents: " + total);
        }
    }
    
    
    static void displayByPurok() {
        if (purokCount == 0) {
            System.out.println("No puroks exist yet!");
            return;
        }
        
        System.out.println("\n*********** RESIDENTS BY PUROK ***********");
        
        
        System.out.println("\nAvailable Puroks:");
        for (int i = 0; i < purokCount; i++) {
            System.out.println((i + 1) + ". " + puroks[i].getName());
        }
        
        
        System.out.print("\nSelect purok (1-" + purokCount + "): ");
        String choice = scan.nextLine();
        
        int purokNum = -1;
        try {
            purokNum = Integer.parseInt(choice) - 1;
        }
        catch (Exception e) {
            System.out.println("Invalid input!");
            return;
        }
        
        if (purokNum < 0 || purokNum >= purokCount) {
            System.out.println("Invalid purok selection!");
            return;
        }
        
       
        puroks[purokNum].displayResidents();
    }
    
    
    static void countResidents() {
        if (purokCount == 0) {
            System.out.println("No puroks exist yet!");
            return;
        }
        
        System.out.println("\n*********** RESIDENT COUNT ***********");
        
        
        System.out.println("\nAvailable Puroks:");
        for (int i = 0; i < purokCount; i++) {
            System.out.println((i + 1) + ". " + puroks[i].getName());
        }
        
        
        System.out.print("\nSelect purok (1-" + purokCount + "): ");
        String choice = scan.nextLine();
        
        int purokNum = -1;
        try {
            purokNum = Integer.parseInt(choice) - 1;
        }
        catch (Exception e) {
            System.out.println("Invalid input!");
            return;
        }
        
        if (purokNum < 0 || purokNum >= purokCount) {
            System.out.println("Invalid purok selection!");
            return;
        }
        
        
        int count = puroks[purokNum].getResidentCount();
        System.out.println("\nPurok: " + puroks[purokNum].getName());
        System.out.println("Number of residents: " + count);
    }
}


class Resident {
    
    String name;
    int age;
    String gender;
    String contact;
    String address;
    
    
    public Resident(String name, int age, String gender, String contact, String address) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contact = contact;
        this.address = address;
    }
    
    
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getGender() {
        return gender;
    }
    
    public String getContact() {
        return contact;
    }
    
    public String getAddress() {
        return address;
    }
    
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
   
    public void displayInfo() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Contact: " + contact);
        System.out.println("Address: " + address);

    }
    
    
    public boolean equals(Resident other) {
        if (other == null) {
            return false;
        }
        
        return this.name.equalsIgnoreCase(other.name);
    }
}


class Purok {
    
    String name;
    Resident[] residents; 
    int residentCount; 
    
    public Purok(String name) {
        this.name = name;
        this.residents = new Resident[50]; 
        this.residentCount = 0; 
    }
    
        public String getName() {
        return name;
    }
    
    public int getResidentCount() {
        return residentCount;
    }
    
        public Resident[] getResidents() {
        return residents;
    }
    
       public Resident getResident(int index) {
               if (index >= 0 && index < residentCount) {
            return residents[index];
        }
        return null;     }
    
      public boolean addResident(Resident resident) {
                if (residentCount >= 50) {
            return false;        }
        
              for (int i = 0; i < residentCount; i++) {
            if (residents[i].equals(resident)) {
                return false;             }
        }
        
              residents[residentCount] = resident;
        residentCount++;         return true;    }
    
        public boolean updateResident(int index, Resident updatedResident) {
                if (index < 0 || index >= residentCount) {
            return false;
        }
        
               residents[index] = updatedResident;
        return true;
    }
    
       public void displayResidents() {
        if (residentCount == 0) {
            System.out.println("No residents in this purok.");
            return;
        }
        
                for (int i = 0; i < residentCount; i++) {
            System.out.println("\nResident #" + (i + 1));
            System.out.println("----------------------------------------");
            residents[i].displayInfo();
            System.out.println("----------------------------------------");
        }
        
        System.out.println("\nTotal: " + residentCount + " resident(s)");
    }
}
