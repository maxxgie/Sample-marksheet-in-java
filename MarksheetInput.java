import java.util.Scanner;
public class MarksheetInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // ---------------- STUDENT 1 ----------------
        String regNo1, fullName1;
        int unit1_1, unit1_2, unit1_3, unit1_4, unit1_5, unit1_6, unit1_7;
        System.out.println("Enter registration number for Student 1:");
        regNo1 = sc.nextLine();

        System.out.println("Enter full name for Student 1:");
        fullName1 = sc.nextLine();

        System.out.println("Enter marks for Unit 1 (CCS2207):");
        unit1_1 = sc.nextInt();
        System.out.println("Enter marks for Unit 2 (SMA2215):");
        unit1_2 = sc.nextInt();
        System.out.println("Enter marks for Unit 3 (CCS2208):");
        unit1_3 = sc.nextInt();
        System.out.println("Enter marks for Unit 4 (CCS2209):");
        unit1_4 = sc.nextInt();
        System.out.println("Enter marks for Unit 5 (CCS2210):");
        unit1_5 = sc.nextInt();
        System.out.println("Enter marks for Unit 6 (CCS2211):");
        unit1_6 = sc.nextInt();
        System.out.println("Enter marks for Unit 7 (CCS2202):");
        unit1_7 = sc.nextInt();
        sc.nextLine(); 

        // ---------------- STUDENT 2 ----------------
        String regNo2, fullName2;
        int unit2_1, unit2_2, unit2_3, unit2_4, unit2_5, unit2_6, unit2_7;

        System.out.println("Enter registration number for Student 2:");
        regNo2 = sc.nextLine();

        System.out.println("Enter full name for Student 2:");
        fullName2 = sc.nextLine();

        System.out.println("Enter marks for Unit 1 (CCS2207):");
        unit2_1 = sc.nextInt();
        System.out.println("Enter marks for Unit 2 (SMA2215):");
        unit2_2 = sc.nextInt();
        System.out.println("Enter marks for Unit 3 (CCS2208):");
        unit2_3 = sc.nextInt();
        System.out.println("Enter marks for Unit 4 (CCS2209):");
        unit2_4 = sc.nextInt();
        System.out.println("Enter marks for Unit 5 (CCS2210):");
        unit2_5 = sc.nextInt();
        System.out.println("Enter marks for Unit 6 (CCS2211):");
        unit2_6 = sc.nextInt();
        System.out.println("Enter marks for Unit 7 (CCS2202):");
        unit2_7 = sc.nextInt();
        sc.nextLine();

        // ---------------- STUDENT 3 ----------------
        String regNo3, fullName3;
        int unit3_1, unit3_2, unit3_3, unit3_4, unit3_5, unit3_6, unit3_7;

        System.out.println("Enter registration number for Student 3:");
        regNo3 = sc.nextLine();

        System.out.println("Enter full name for Student 3:");
        fullName3 = sc.nextLine();

        System.out.println("Enter marks for Unit 1 (CCS2207):");
        unit3_1 = sc.nextInt();
        System.out.println("Enter marks for Unit 2 (SMA2215):");
        unit3_2 = sc.nextInt();
        System.out.println("Enter marks for Unit 3 (CCS2208):");
        unit3_3 = sc.nextInt();
        System.out.println("Enter marks for Unit 4 (CCS2209):");
        unit3_4 = sc.nextInt();
        System.out.println("Enter marks for Unit 5 (CCS2210):");
        unit3_5 = sc.nextInt();
        System.out.println("Enter marks for Unit 6 (CCS2211):");
        unit3_6 = sc.nextInt();
        System.out.println("Enter marks for Unit 7 (CCS2202):");
        unit3_7 = sc.nextInt();
        sc.nextLine();

        // ---------------- STUDENT 4 ----------------
        String regNo4, fullName4;
        int unit4_1, unit4_2, unit4_3, unit4_4, unit4_5, unit4_6, unit4_7;

        System.out.println("Enter registration number for Student 4:");
        regNo4 = sc.nextLine();

        System.out.println("Enter full name for Student 4:");
        fullName4 = sc.nextLine();

        System.out.println("Enter marks for Unit 1 (CCS2207):");
        unit4_1 = sc.nextInt();
        System.out.println("Enter marks for Unit 2 (SMA2215):");
        unit4_2 = sc.nextInt();
        System.out.println("Enter marks for Unit 3 (CCS2208):");
        unit4_3 = sc.nextInt();
        System.out.println("Enter marks for Unit 4 (CCS2209):");
        unit4_4 = sc.nextInt();
        System.out.println("Enter marks for Unit 5 (CCS2210):");
        unit4_5 = sc.nextInt();
        System.out.println("Enter marks for Unit 6 (CCS2211):");
        unit4_6 = sc.nextInt();
        System.out.println("Enter marks for Unit 7 (CCS2202):");
        unit4_7 = sc.nextInt();
        sc.nextLine();

        // ---------------- STUDENT 5 ----------------
        String regNo5, fullName5;
        int unit5_1, unit5_2, unit5_3, unit5_4, unit5_5, unit5_6, unit5_7;

        System.out.println("Enter registration number for Student 5:");
        regNo5 = sc.nextLine();

        System.out.println("Enter full name for Student 5:");
        fullName5 = sc.nextLine();

        System.out.println("Enter marks for Unit 1 (CCS2207):");
        unit5_1 = sc.nextInt();
        System.out.println("Enter marks for Unit 2 (SMA2215):");
        unit5_2 = sc.nextInt();
        System.out.println("Enter marks for Unit 3 (CCS2208):");
        unit5_3 = sc.nextInt();
        System.out.println("Enter marks for Unit 4 (CCS2209):");
        unit5_4 = sc.nextInt();
        System.out.println("Enter marks for Unit 5 (CCS2210):");
        unit5_5 = sc.nextInt();
        System.out.println("Enter marks for Unit 6 (CCS2211):");
        unit5_6 = sc.nextInt();
        System.out.println("Enter marks for Unit 7 (CCS2202):");
        unit5_7 = sc.nextInt();
        sc.nextLine();

        // ---------------- PRINT SCORE SHEET ----------------
        System.out.println("\nStudent Score Sheet");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-25s %-8s %-8s %-8s %-8s %-8s %-8s %-8s %-8s %-8s\n",
                "Reg No.", "Full Name", "CCS2207", "SMA2215", "CCS2208", "CCS2209",
                "CCS2210", "CCS2211", "CCS2202", "TOTAL", "AVERAGE");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------");

        // Print all students
        printStudent(regNo1, fullName1, unit1_1, unit1_2, unit1_3, unit1_4, unit1_5, unit1_6, unit1_7);
        printStudent(regNo2, fullName2, unit2_1, unit2_2, unit2_3, unit2_4, unit2_5, unit2_6, unit2_7);
        printStudent(regNo3, fullName3, unit3_1, unit3_2, unit3_3, unit3_4, unit3_5, unit3_6, unit3_7);
        printStudent(regNo4, fullName4, unit4_1, unit4_2, unit4_3, unit4_4, unit4_5, unit4_6, unit4_7);
        printStudent(regNo5, fullName5, unit5_1, unit5_2, unit5_3, unit5_4, unit5_5, unit5_6, unit5_7);
    }

    // Method to print a single student aligned
    public static void printStudent(String regNo, String fullName,
                                    int u1, int u2, int u3, int u4, int u5, int u6, int u7) {
        int total = u1 + u2 + u3 + u4 + u5 + u6 + u7;
        double average = total / 7.0;
        System.out.printf("%-20s %-25s %-8d %-8d %-8d %-8d %-8d %-8d %-8d %-8d %-8.2f\n",
                regNo, fullName, u1, u2, u3, u4, u5, u6, u7, total, average);
    }
}