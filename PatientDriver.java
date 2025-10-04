import java.util.Scanner;

public class PatientDriver {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter patient first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter patient middle name: ");
        String middleName = input.nextLine();
        System.out.print("Enter patient last name: ");
        String lastName = input.nextLine();
        System.out.print("Enter patient address: ");
        String address = input.nextLine();
        System.out.print("Enter patient city: ");
        String city = input.nextLine();
        System.out.print("Enter patient state: ");
        String state = input.nextLine();
        System.out.print("Enter patient zip: ");
        String zip = input.nextLine();
        System.out.print("Enter patient phone: ");
        String phone = input.nextLine();
        System.out.print("Enter patient emergency contact name: ");
        String emergencyName = input.nextLine();
        System.out.print("Enter patient emergency contact phone: ");
        String emergencyPhone = input.nextLine();
        
        Patient patient = new Patient(firstName, middleName, lastName, address, city, state, zip, phone, emergencyName, emergencyPhone);

        Procedure proc1 = new Procedure();
        proc1.setProcedureName("X-Ray");
        proc1.setProcedureDate("06/12/2023");
        proc1.setPractitionerName("Dr. Smith");
        proc1.setProcedureCharges(-100.00);

        Procedure proc2 = new Procedure("Blood Test", "06/13/2023");
        proc2.setPractitionerName("Dr. Adams");
        proc2.setProcedureCharges(150.00);

        Procedure proc3 = new Procedure("MRI Scan", "06/14/2023", "Dr. Brown", 1200.00);

        displayPatient(patient);
        System.out.println("\nProcedures:");
        displayProcedure(proc1);
        displayProcedure(proc2);
        displayProcedure(proc3);

        double total = calculateTotalCharges(proc1, proc2, proc3);
        System.out.printf("\nTotal Charges: $%,.2f\n", total);




    }

     public static void displayPatient(Patient p) {
        System.out.println(p);
    }

    public static void displayProcedure(Procedure proc) {
        System.out.println(proc);
    }

    public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3) {
        return p1.getProcedureCharges() + p2.getProcedureCharges() + p3.getProcedureCharges();
    }
}
