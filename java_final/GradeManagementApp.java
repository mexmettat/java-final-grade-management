import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;

/**
 * This is the main class where I manage the whole process.
 * It features robust error handling and validation to ensure data integrity.
 */
public class GradeManagementApp {
    private static Scanner myScanner = new Scanner(System.in);
    private static SimpleDateFormat myDateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public static void main(String[] args) {
        try {
            // 1. Getting Department Info
            System.out.println("--- ENTER DEPARTMENT INFORMATION ---");
            String dName = checkStringInput("Department Name: ");
            String dWeb = checkUrlInput("Web Page (e.g., www.duzce.edu.tr): ");
            Date dDate = checkDateInput("Establishment Date (dd/MM/yyyy): ");
            Department myDept = new Department(dName, dWeb, dDate);

            // 2. Getting Student Data
            List<Student> studentList = new ArrayList<>();
            System.out.println("\n--- ENTER STUDENT INFORMATION ---");
            while (true) {
                System.out.print("First Name (Type 'end' to stop): ");
                String nameInput = myScanner.nextLine().trim();
                if (nameInput.equalsIgnoreCase("end")) break;
                
                if (!nameInput.matches("^[a-zA-Z\\sçÇğĞıİöÖşŞüÜ]+$")) {
                    System.out.println("Invalid name! Please use letters only.");
                    continue;
                }

                String surnameInput = checkStringInput("Last Name: ");
                int idInput = checkIntInput("Student ID: ");
                Date birthInput = checkDateInput("Birth Date (dd/MM/yyyy): ");

                studentList.add(new Student(nameInput, surnameInput, idInput, birthInput, myDept));
            }

            // 3. Getting Course Data
            List<Course> lessonList = new ArrayList<>();
            System.out.println("\n--- ENTER COURSE INFORMATION ---");
            while (true) {
                System.out.print("Course Name (Type 'end' to stop): ");
                String lessonName = myScanner.nextLine().trim();
                if (lessonName.equalsIgnoreCase("end")) break;

                if (!lessonName.matches("^[a-zA-Z\\sçÇğĞıİöÖşŞüÜ]+$")) {
                    System.out.println("Invalid course name! Please use letters only.");
                    continue;
                }

                String lessonCode = checkCodeInput("Course Code (e.g., CE445): ");
                int creditAmount = checkIntInput("ECTS: ");
                lessonList.add(new Course(lessonName, lessonCode, creditAmount));
            }

            // 4. Entering Grades and Calculating Results
            if (!studentList.isEmpty() && !lessonList.isEmpty()) {
                for (Student s : studentList) {
                    System.out.println("\nEntering grades for: [" + s.showName() + "]");
                    double weightedSum = 0;
                    int totalCredits = 0;

                    for (Course c : lessonList) {
                        double pointValue = -1.0;
                        while (pointValue == -1.0) {
                            System.out.print("Grade for [" + c.getLessonTitle() + "] (AA, BA, etc.): ");
                            String gradeLabel = myScanner.nextLine().toUpperCase().trim();
                            pointValue = getGradeValue(gradeLabel);
                            if (pointValue == -1.0) {
                                System.out.println("Invalid grade! Use: AA, BA, BB, CB, CC, DC, DD, FD, FF.");
                            }
                        }
                        s.recordGrade(c, pointValue);
                        weightedSum += (pointValue * c.getCreditValue());
                        totalCredits += c.getCreditValue();
                    }
                    s.updateGpa(totalCredits > 0 ? weightedSum / totalCredits : 0.0);
                }
            }

            // 5. Ranking and Saving to File
            if (!studentList.isEmpty()) {
                studentList.sort((o1, o2) -> Double.compare(o2.getOverallGpa(), o1.getOverallGpa()));
                
                PrintWriter myWriter = new PrintWriter(new FileWriter("results.txt"));
                myWriter.println("DEPARTMENT: " + myDept.getDeptName());
                myWriter.println("WEB: " + myDept.getWebUrl());
                myWriter.println("-------------------------------------------");
                myWriter.println("FINAL STUDENT RANKING:");
                
                System.out.println("\n--- FINAL RESULTS ---");
                for (int i = 0; i < studentList.size(); i++) {
                    Student s = studentList.get(i);
                    String line = (i + 1) + ". " + s.showName() + " - GPA: " + String.format("%.2f", s.getOverallGpa());
                    System.out.println(line);
                    myWriter.println(line);
                }
                myWriter.close();
                System.out.println("\nResults successfully saved to results.txt");
            }

        } catch (Exception ex) {
            System.out.println("The program encountered a situation and terminated safely: " + ex.getMessage());
        }
    }

    // --- HELPER METHODS FOR VALIDATION ---

    private static String checkStringInput(String msg) {
        while (true) {
            System.out.print(msg);
            String input = myScanner.nextLine().trim();
            if (input.matches("^[a-zA-Z\\sçÇğĞıİöÖşŞüÜ]+$") && !input.isEmpty()) return input;
            System.out.println("Invalid input! Please use letters only.");
        }
    }

    private static String checkUrlInput(String msg) {
        while (true) {
            System.out.print(msg);
            String input = myScanner.nextLine().trim();
            if (input.contains(".") && !input.contains(" ") && input.length() > 3) return input;
            System.out.println("Invalid URL! Must contain '.' and no spaces.");
        }
    }

    private static String checkCodeInput(String msg) {
        while (true) {
            System.out.print(msg);
            String input = myScanner.nextLine().trim();
            if (input.length() >= 2 && !input.contains(" ")) return input;
            System.out.println("Invalid code! (Min 2 chars, no spaces).");
        }
    }

    private static int checkIntInput(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int value = Integer.parseInt(myScanner.nextLine().trim());
                if (value >= 0) return value;
                System.out.println("Value cannot be negative!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number! Please enter digits only.");
            }
        }
    }

    private static Date checkDateInput(String msg) {
        myDateFormat.setLenient(false);
        while (true) {
            try {
                System.out.print(msg);
                return myDateFormat.parse(myScanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid date! Use dd/MM/yyyy format.");
            }
        }
    }

    private static double getGradeValue(String grade) {
        switch (grade) {
            case "AA": return 4.00; case "BA": return 3.50;
            case "BB": return 3.25; case "CB": return 3.00;
            case "CC": return 2.50; case "DC": return 2.25;
            case "DD": return 2.00; case "FD": return 1.50;
            case "FF": return 0.00;
            default: return -1.0;
        }
    }
}