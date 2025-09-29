import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("The cricketer name: ");
        String batsmanName = scanner.nextLine();

        System.out.println("The stadium name: ");
        String stadiumName = scanner.nextLine();

        System.out.println("Total runs scored: ");
        int totalRuns = scanner.nextInt();

        CricketRunsScored crs = new CricketRunsScored(batsmanName, stadiumName, totalRuns);
        crs.printReport();
    }
}
