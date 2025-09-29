import java.util.Scanner;
public static void main(String[] args) {Scanner scanner = new Scanner(System.in);
    String[] players = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
String[] stadiums = {"KINGSWEAD", "ST GEORGES", "WANDERERS"};
int[][] runs = new int[3][3];

System.out.println("# SA CHICESTER APPLICATION\n");

// Receives user data

for (int i = 0; i < 3; i++) {
for (int j = 0; j < 3; j++) {
System.out.printf("- Enter runs scored by %s at %s: ", players[j], stadiums[i]);
runs[i][j] = scanner.nextInt();
}
}

//Show the individual report
System.out.println("\n---\n\n## RUNS SCORED REPORT\n");
for (int j = 0; j < 3; j++) {
for (int i = 0; i < 3; i++) {
System.out.printf("- %s runs scored at %s: %d%n", players[j], stadiums[i], runs[i][j]);
}
System.out.println();
};

// Calculates totals by stadium
System.out.println("---\n\n### TOTAL RUNS AT STADIUMS\n");
System.out.println("| Stadium | Total Runs |");
System.out.println("|--------------|------------|");
//
String bestStadium = "";
int mostRuns = 0;
//
for (int i = 0; i < 3; i++) {
int total = runs[i][0] + runs[i][1] + runs[i][2];
System.out.printf("| %-12s | %-10d |%n", stadiums[i], total);

if (total > mostRuns) {
mostRuns = total;
bestStadium = stadiums[i];
}
}

System.out.println("\n---\nSTADIUM WITH THE MOST RUNS: " + bestStadium);
scanner.close();
}

