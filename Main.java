public class Main {
    public static void main(String[] args) {
//        Patient Ronaldo = new Patient(7,"Cristiano" , 1975, 198, 80);
//        System.out.println(Ronaldo.getDetails(2026) + "\n");
//
//        int currentYear = 2026;
//
//        // Test valid patient
//        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
//        System.out.println(validPt.getDetails(currentYear)+ "\n");
//
//        // Test invalid patient
//        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
//        System.out.println(invalidPt.getDetails(currentYear)+ "\n");
//
//        // Test invalid currentYear
          int currentYear = 2026;
//        System.out.println(validPt.getDetails(currentYear)+ "\n");
//
//        Patient Messi = new Patient();
//        System.out.println(Messi.getDetails(2026) + "\n");

        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println(patient.getDetails(currentYear));
    }
}
