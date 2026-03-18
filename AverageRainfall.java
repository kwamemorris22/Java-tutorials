import java.util.Scanner;

public class AverageRainfall {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double averageRainfall;
        int years;

        do {
            System.out.print("Enter number of years: ");
            years = input.nextInt();
        } while (years < 1);

        int totalMonths = 0;
        double totalRainfall = 0;

        for (int i = 1; i <= years; i++) {
            System.out.println("Year " + i);

            for (int j = 1; j <= 12; j++) {
                double rainfall;

                do {
                    System.out.print("Enter rainfall for month " + j + ": ");
                    rainfall = input.nextDouble();
                } while (rainfall < 0);

                totalRainfall += rainfall;
                totalMonths++;
            }
        }

        averageRainfall = totalRainfall / totalMonths;

        System.out.println("\nTotal months: " + totalMonths);
        System.out.println("Total rainfall: " + totalRainfall);
        System.out.println("Average rainfall: " + averageRainfall);
    }
}