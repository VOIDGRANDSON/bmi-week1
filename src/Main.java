import java.util.Scanner;

class BMICalculator {

    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    public static String getCategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 24.9) return "Normal weight";
        else if (bmi < 29.9) return "Overweight";
        else return "Obese";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter weight (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Enter height (meters): ");
        double height = scanner.nextDouble();

        double bmi = calculateBMI(weight, height);
        String category = getCategory(bmi);

        System.out.println("Your BMI is: " + bmi);
        System.out.println("Category: " + category);

        scanner.close();
    }
}