import java.util.Scanner;
import java.util.Random;
public class HealthKiosk{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        int metricInteger = 0;
        double bmi = 0.0;
        boolean metricComputed = false;

        //Welcome message
        System.out.println("=== Welcome to Ashesi Health Kiosk ===");
        //Prompt user for service code
        System.out.print("Enter service code (P/L/T/C): ");
        //Convert to uppercase for case-sensitive comparison
        char serviceRouting = input.next().toUpperCase().charAt(0);
        //Switch statements to handle service routing
        switch (serviceRouting) {
            case 'P':
                System.out.println("Go to: Pharmacy desk");
                break;
            case 'L':
                System.out.println("Go to: Lab desk");
                break;
            case 'T':
                System.out.println("Go to: Triage desk");
                //Choosing a health metric
                System.out.println("=== Health Metric menu ===");
                System.out.println("Choose a health metric: ");
                System.out.println("1: BMI quick calculation");
                System.out.println("2: Dosage round-up");
                System.out.println("3: Simple trig helper");
                System.out.print("Enter choice (1/2/3): ");
                int choice = input.nextInt();

                if (choice == 1) {
                    // BMI calculation
                    System.out.print("Enter weight (kg): ");
                    double weight = input.nextDouble();
                    System.out.print("Enter height (m): ");
                    double height = input.nextDouble();

                    bmi = weight / Math.pow(height, 2);
                    bmi = Math.round(bmi * 10) / 10.0;
                    System.out.println("BMI: " + bmi);

                    if (bmi < 18.5) {
                        System.out.println("BMI: " + bmi + "  Category: Underweight");
                    } else if (bmi >= 18.5 && bmi <= 24.9) {
                        System.out.println("BMI: " + bmi + "  Category: Normal");
                    } else if (bmi >= 25.0 && bmi <= 30.0) {
                        System.out.println("BMI: " + bmi + "  Category: Underweight");
                    } else if (bmi >= 30.0) {
                        System.out.println("BMI: " + bmi + "  Category: Obese");
                    } else {
                        System.out.println("BMI: " + bmi + "  Category: Invalid weight");
                    }

                    metricInteger = (int) Math.round(bmi);
                    metricComputed = true;

                } else if (choice == 2) {
                    //Dosage round-up

                    System.out.println("Enter required dosage (mg): ");
                    double dosage = input.nextDouble();
                    int tablets = (int) Math.ceil(dosage / 250.0);
                    System.out.println("Number of 250mg: " + tablets);

                    metricInteger = tablets;
                    metricComputed = true;

                } else if (choice == 3) {
                    //Simple triage helper
                    System.out.print("Enter an angle in degrees: ");
                    double degrees = input.nextDouble();
                    double radians = Math.toRadians(degrees);
                    double sinValue = Math.round(Math.sin(radians) * 1000) / 1000.0;
                    double cosValue = Math.round(Math.cos(radians) * 1000) / 1000.0;
                    System.out.println("Sin of the angle: " + sinValue + '°');
                    System.out.println("Cos of the angle: " + cosValue + '°');

                    metricInteger = (int) Math.round(Math.sin(radians)* 100);
                    metricComputed = true;

                }else{
                    System.out.println("Invalid metric choice");
                }
                break;

            case 'C':
                System.out.println("Go to: Counseling desk");
                break;
            default:
                System.out.println("Invalid service code");
        }

        // ID Sanity Check
        System.out.println("\n ==== ID Sanity Check ===");
        char randomLetter = (char)('A' + rand.nextInt(26)); // A–Z
        String numbers = "" + (3 + rand.nextInt(7)) + (3 + rand.nextInt(7)) + (3 + rand.nextInt(7)) + (3 + rand.nextInt(7));
        String shortID = randomLetter + numbers;

        System.out.println("Generated ID: " + shortID);

        // Check first character is a letter
        if (!Character.isLetter(shortID.charAt(0))) {
            System.out.println("Invalid: First character must be a letter");
        }
        // Check last 4 characters are digits
        else if (!Character.isDigit(shortID.charAt(1)) || !Character.isDigit(shortID.charAt(2))
                || !Character.isDigit(shortID.charAt(3)) || !Character.isDigit(shortID.charAt(4))) {
            System.out.println("Invalid: Last must be 4 digits");
        } else {
            System.out.println("ID OK");
        }


        //Secure Display code
        input.nextLine();
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();

        char base = Character.toUpperCase(firstName.charAt(0));
        System.out.println("Base code = " + base);
        char shifted = (char) ('A' + (base - 'A' + 2) % 26);
        System.out.println("Shifted letter of base code: " + shifted);

        String lastTwo = shortID.substring(shortID.length() - 2);
        System.out.println("Last two characters for ID (task 3): " + lastTwo);

        String displayCode = shifted + lastTwo + "-" + metricInteger;
        System.out.println("Display code: " + displayCode);

        System.out.println("=== Service Summary ===");
        switch (serviceRouting) {
            case 'P':
                System.out.println("Summary: PHARMACY | ID=" + shortID + " | Code=" + displayCode);
                break;
            case 'L':
                System.out.println("Summary: LAB | ID=" + shortID + " | Code=" + displayCode);
                break;
            case 'T':
                if (metricComputed && bmi != 0.0) {
                    System.out.println("Summary: Triage | ID= " + shortID + " | BMI= " + String.format("%.1f", bmi) + "| Code= " + displayCode);
                } else {
                    System.out.println("Summary: TRIAGE | ID= " + shortID + " | Code= " + displayCode);
                }
                break;
            case 'C':
                System.out.println("Summary: COUNSELING | ID= " + shortID + " | Code= " + displayCode);
                break;
            default:
                System.out.println("Unknown service");
        }

        }































}