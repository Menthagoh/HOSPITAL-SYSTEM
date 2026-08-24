package prog.hospitalsystem;

 
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

 
 
 
enum PatientCategory {
    INPATIENT, OUTPATIENT, EMERGENCY
}

 
 
 
class Patient {
    
    private String patientId;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category;

    
    public Patient(String patientId, String firstName, String lastName, int age,
                   String gender, String medicalCondition, PatientCategory category) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.category = category;
    }

     
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getMedicalCondition() { return medicalCondition; }
    public void setMedicalCondition(String medicalCondition) { this.medicalCondition = medicalCondition; }

    public PatientCategory getCategory() { return category; }
    public void setCategory(PatientCategory category) { this.category = category; }

     
    public void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Condition: " + medicalCondition);
        System.out.println("Category: " + category);
    }
}

 
class Inpatient extends Patient {
    private int wardNumber;
    private String bedNumber;

    // Constructor using super()
    public Inpatient(String patientId, String firstName, String lastName, int age,
                     String gender, String medicalCondition, int wardNumber, String bedNumber) {
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.INPATIENT);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    // Getters and setters for ward and bed
    public int getWardNumber() { return wardNumber; }
    public void setWardNumber(int wardNumber) { this.wardNumber = wardNumber; }

    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }

    // Override displayDetails to include ward and bed
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Ward: " + wardNumber);
        System.out.println("Bed: " + bedNumber);
    }
}

 
class HospitalWard {
    
    private String[][] bedLayout;
    
    private boolean[][] bedOccupied;
     
    private String[][] bedPatientId;

    public HospitalWard() {
        bedLayout = new String[4][5];
        bedOccupied = new boolean[4][5];
        bedPatientId = new String[4][5];

        
        int counter = 1;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                bedLayout[i][j] = "B" + String.format("%02d", counter);
                counter++;
                bedOccupied[i][j] = false;
                bedPatientId[i][j] = null;
            }
        }
    }

    
    public void displayWardLayout() {
        System.out.println("\n===== WARD LAYOUT =====");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                String status = bedOccupied[i][j] ? "[OCC]" : "[AVAIL]";
                System.out.print(bedLayout[i][j] + " " + status + "  ");
            }
            System.out.println();
        }
        System.out.println();
    }

    
    public void displayAvailableBeds() {
        System.out.println("\n===== AVAILABLE BEDS =====");
        boolean found = false;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (!bedOccupied[i][j]) {
                    System.out.print(bedLayout[i][j] + "  ");
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No available beds.");
        } else {
            System.out.println();
        }
    }

     
    public void displayOccupiedBeds() {
        System.out.println("\n===== OCCUPIED BEDS =====");
        boolean found = false;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (bedOccupied[i][j]) {
                    System.out.println(bedLayout[i][j] + " - Patient: " + bedPatientId[i][j]);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No occupied beds.");
        }
    }

     
    public int getOccupiedBedCount() {
        int count = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (bedOccupied[i][j]) {
                    count++;
                }
            }
        }
        return count;
    }

    
    public boolean allocateBed(String patientId, String bedNumber) {
        
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (bedLayout[i][j].equalsIgnoreCase(bedNumber)) {
                    if (bedOccupied[i][j]) {
                        System.out.println("Error: Bed is already occupied.");
                        return false;
                    } else {
                        bedOccupied[i][j] = true;
                        bedPatientId[i][j] = patientId;
                        System.out.println("Bed " + bedNumber + " allocated to patient " + patientId);
                        return true;
                    }
                }
            }
        }
        System.out.println("Error: Invalid bed number.");
        return false;
    }

    // THIS WILL Release a bed
    public boolean releaseBed(String bedNumber) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (bedLayout[i][j].equalsIgnoreCase(bedNumber)) {
                    if (bedOccupied[i][j]) {
                        bedOccupied[i][j] = false;
                        bedPatientId[i][j] = null;
                        System.out.println("Bed " + bedNumber + " has been released.");
                        return true;
                    } else {
                        System.out.println("Error: Bed is already empty.");
                        return false;
                    }
                }
            }
        }
        System.out.println("Error: Invalid bed number.");
        return false;
    }

     
    public boolean isWardFull() {
        return getOccupiedBedCount() == 20;
    }

     
    public String getBedNumberForPatient(String patientId) {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                if (bedOccupied[i][j] && bedPatientId[i][j] != null && bedPatientId[i][j].equals(patientId)) {
                    return bedLayout[i][j];
                }
            }
        }
        return null;
    }
}

 
 
 
public class HospitalSystem {
    
    private static ArrayList<Patient> patientList = new ArrayList<>();
    private static HospitalWard ward = new HospitalWard();
    private static Scanner scanner = new Scanner(System.in);

    // Utility method to find patient by ID
    private static Patient findPatientById(String id) {
        for (Patient p : patientList) {
            if (p.getPatientId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    
     
     
    private static void registerPatient() {
        System.out.println("\n===== REGISTER PATIENT =====");

        // Check for duplicate ID
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        if (findPatientById(id) != null) {
            System.out.println("Error: Patient ID already exists.");
            return;
        }

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();  
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine();

        
        System.out.println("Select Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        PatientCategory category = null;
        switch (choice) {
            case 1:
                category = PatientCategory.INPATIENT;
                break;
            case 2:
                category = PatientCategory.OUTPATIENT;
                break;
            case 3:
                category = PatientCategory.EMERGENCY;
                break;
            default:
                System.out.println("Invalid choice. Defaulting to Outpatient.");
                category = PatientCategory.OUTPATIENT;
        }

         
        if (category == PatientCategory.INPATIENT) {
            if (ward.isWardFull()) {
                System.out.println("Error: No beds available. Cannot register inpatient.");
                return;
            }

            ward.displayAvailableBeds();
            System.out.print("Enter Bed Number to allocate: ");
            String bedNum = scanner.nextLine();

             
            Patient newPatient = new Inpatient(id, firstName, lastName, age, gender, condition, 1, bedNum);
            patientList.add(newPatient);

            boolean allocated = ward.allocateBed(id, bedNum);
            if (allocated) {
                System.out.println("Inpatient registered and bed allocated.");
            } else {
                
                patientList.remove(newPatient);
                System.out.println("Registration failed. Bed allocation unsuccessful.");
            }
        } else {
            // Outpatient or Emergency - use base Patient class
            Patient newPatient = new Patient(id, firstName, lastName, age, gender, condition, category);
            patientList.add(newPatient);
            System.out.println("Patient registered successfully.");
        }
    }

    private static void searchPatient() {
        System.out.println("\n===== SEARCH PATIENT =====");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();

        Patient p = findPatientById(id);
        if (p == null) {
            System.out.println("Patient not found.");
        } else {
            System.out.println("\n--- Patient Details ---");
            p.displayDetails();
        }
    }

    private static void updatePatient() {
        System.out.println("\n===== UPDATE PATIENT =====");
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine();

        Patient p = findPatientById(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Leave blank to keep current value.");
        System.out.print("First Name (" + p.getFirstName() + "): ");
        String input = scanner.nextLine();
        if (!input.isEmpty()) p.setFirstName(input);

        System.out.print("Last Name (" + p.getLastName() + "): ");
        input = scanner.nextLine();
        if (!input.isEmpty()) p.setLastName(input);

        System.out.print("Age (" + p.getAge() + "): ");
        input = scanner.nextLine();
        if (!input.isEmpty()) p.setAge(Integer.parseInt(input));

        System.out.print("Gender (" + p.getGender() + "): ");
        input = scanner.nextLine();
        if (!input.isEmpty()) p.setGender(input);

        System.out.print("Medical Condition (" + p.getMedicalCondition() + "): ");
        input = scanner.nextLine();
        if (!input.isEmpty()) p.setMedicalCondition(input);

        System.out.println("Patient details updated.");
    }

    private static void deletePatient() {
        System.out.println("\n===== DELETE PATIENT =====");
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine();

        Patient p = findPatientById(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        
        if (p.getCategory() == PatientCategory.INPATIENT) {
            String bedNum = ward.getBedNumberForPatient(id);
            if (bedNum != null) {
                ward.releaseBed(bedNum);
            }
        }

        patientList.remove(p);
        System.out.println("Patient deleted.");
    }

    private static void displayAllPatients() {
        System.out.println("\n===== ALL PATIENTS =====");
        if (patientList.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        // Sort patients by last name 
        patientList.sort(Comparator.comparing(Patient::getLastName));

        int count = 1;
        for (Patient p : patientList) {
            System.out.println("\n--- Patient " + count + " ---");
            p.displayDetails();
            count++;
        }
    }

     
    
    
    private static void allocateBedForExistingPatient() {
        System.out.println("\n===== ALLOCATE BED =====");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();

        Patient p = findPatientById(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        if (p.getCategory() != PatientCategory.INPATIENT) {
            System.out.println("Only inpatients can be allocated a bed.");
            return;
        }

        if (ward.isWardFull()) {
            System.out.println("Error: No beds available.");
            return;
        }

        // Check if patient already has a bed
        String existingBed = ward.getBedNumberForPatient(id);
        if (existingBed != null) {
            System.out.println("Patient already has bed " + existingBed);
            return;
        }

        ward.displayAvailableBeds();
        System.out.print("Enter Bed Number to allocate: ");
        String bedNum = scanner.nextLine();

        
        if (p instanceof Inpatient) {
            ((Inpatient) p).setBedNumber(bedNum);
        }

        boolean allocated = ward.allocateBed(id, bedNum);
        if (allocated) {
            System.out.println("Bed allocated successfully.");
        }
    }

    private static void releaseBed() {
        System.out.println("\n===== RELEASE BED =====");
        System.out.print("Enter Bed Number to release: ");
        String bedNum = scanner.nextLine();

        // Find which patient is in this bed
        String patientId = null;
        for (Patient p : patientList) {
            if (p.getCategory() == PatientCategory.INPATIENT) {
                String bed = ward.getBedNumberForPatient(p.getPatientId());
                if (bed != null && bed.equalsIgnoreCase(bedNum)) {
                    patientId = p.getPatientId();
                    break;
                }
            }
        }

        if (patientId != null) {
             
            Patient p = findPatientById(patientId);
            if (p instanceof Inpatient) {
                ((Inpatient) p).setBedNumber(null);
            }
        }

        ward.releaseBed(bedNum);
    }

     
    
     
    private static void generateReports() {
        System.out.println("\n===== HOSPITAL REPORTS =====");

         
        displayAllPatients();

         
        ward.displayAvailableBeds();

         
        ward.displayOccupiedBeds();

         
        System.out.println("\nTotal Registered Patients: " + patientList.size());

         
        int occupied = ward.getOccupiedBedCount();
        System.out.println("Total Occupied Beds: " + occupied);

         
        double percentage = (occupied / 20.0) * 100;
        System.out.println("Ward Occupancy: " + String.format("%.1f", percentage) + "%");
    }

     
     
     
    private static void sortPatients() {
        System.out.println("\n===== SORT PATIENTS =====");
        System.out.println("1. Sort by Patient ID");
        System.out.println("2. Sort by Last Name");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            patientList.sort(Comparator.comparing(Patient::getPatientId));
            System.out.println("Sorted by Patient ID.");
        } else if (choice == 2) {
            patientList.sort(Comparator.comparing(Patient::getLastName));
            System.out.println("Sorted by Last Name.");
        } else {
            System.out.println("Invalid choice.");
        }
        displayAllPatients();
    }

     
    // MAIN MENU
     
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   MEDICARE HOSPITAL SYSTEM");
        System.out.println("=================================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Patient Management");
            System.out.println("2. Bed Management");
            System.out.println("3. Reports");
            System.out.println("4. Sort Patients");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    patientManagementMenu();
                    break;
                case 2:
                    bedManagementMenu();
                    break;
                case 3:
                    generateReports();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

     
    private static void patientManagementMenu() {
        while (true) {
            System.out.println("\n--- Patient Management ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    registerPatient();
                    break;
                case 2:
                    searchPatient();
                    break;
                case 3:
                    updatePatient();
                    break;
                case 4:
                    deletePatient();
                    break;
                case 5:
                    displayAllPatients();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

     
    private static void bedManagementMenu() {
        while (true) {
            System.out.println("\n--- Bed Management ---");
            System.out.println("1. Allocate Bed");
            System.out.println("2. Release Bed");
            System.out.println("3. Display Ward Layout");
            System.out.println("4. Display Available Beds");
            System.out.println("5. Display Occupied Beds");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    allocateBedForExistingPatient();
                    break;
                case 2:
                    releaseBed();
                    break;
                case 3:
                    ward.displayWardLayout();
                    break;
                case 4:
                    ward.displayAvailableBeds();
                    break;
                case 5:
                    ward.displayOccupiedBeds();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}