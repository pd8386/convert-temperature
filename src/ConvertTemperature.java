import java.util.Scanner;

public class ConvertTemperature {

	public static double cTof(double c) {
		double f = (9.0 / 5) * c + 32;
		return f;
	}

	public static double fToc(double f) {
		double c = (5.0 / 9) * (f - 32);
		return c;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double f;
		double c;
		int choice;

		do {
			System.out.println("Menu.");
			System.out.println("1. Fahrenheit to Celsius");
			System.out.println("2. Celsius to Fahrenheit");
			System.out.println("0. Exit");
			System.out.println("Enter your choice: ");
			choice = sc.nextInt();

			switch (choice) {
			case 1: {
				System.out.println("Enter f: ");
				f = sc.nextDouble();
				System.out.println("Fahrenheit to Celsius: " + fToc(f));
				break;
			}
			case 2: {
				System.out.println("Enter C: ");
				c = sc.nextDouble();
				System.out.println("Celsius to Fahrenheit: " + cTof(c));
				break;
			}
			case 0:
				System.exit(0);
			}
		} while (choice != 0);
	}

}
