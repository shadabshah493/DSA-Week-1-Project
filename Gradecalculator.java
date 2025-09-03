package calcualator;
import java.util.Scanner;

public class Gradecalculator {
    public static void main(String[] args) {

        Scanner S = new Scanner(System.in);

        int quiz;
        while (true) {
            System.out.println("Enter Quiz Marks Out Of 15:");
            quiz = S.nextInt();

            if (quiz >= 0 && quiz <= 15) {
                break;
            } else {
                System.out.println("Invalid!Quiz Marks must be between 0 and 15. Try again.");
            }
        }

        int assig;
        while (true) {
            System.out.println("Enter Assignment Marks Out Of 10");
            assig = S.nextInt();
            if (assig >= 0 && assig <= 10) {
                break;
            } else {
                System.out.println("Invalid! Assignment Marks must be between 0 and 10. Try again.");
            }
        }

            int mid;
            while (true) {
                System.out.println("Enter Mid-term Marks Out Of 25");
                mid = S.nextInt();
                if (mid >= 0 && mid <= 25) {
                    break;
                } else {
                    System.out.println("Invalid! Mid-Term Marks must be between 0 and 25. Try again.");
                }
            }

                int finalexam;
                while (true) {
                    System.out.println("Enter Final-Term Marks Out Of 50");
                    finalexam = S.nextInt();

                    if (finalexam >= 0 && finalexam <= 50) {
                        break;
                    } else {
                        System.out.println("Invalid! Final Marks must be between 0 and 50. Try again.");
                    }
                }

                    int totalMarks = quiz + assig + mid + finalexam;

                    double average = (double) totalMarks;

                    System.out.println("Total Marks =" + totalMarks);
                    System.out.println("Average =" + average);

                    String grade = "0";

                    if (average >= 85) {
                        grade = "A";
                    } else if (average >= 70 && average < 85) {
                        grade = "B";
                    } else if (average >= 50 && average < 70) {
                        grade = "C";
                    } else if (average < 50) {
                        grade = "Fail";
                    }

                    System.out.println("Grade :" + grade);
                }
                }