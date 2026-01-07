package Advance_javaQuestion;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeCalculator_Q4 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter your birthdate (yyyy-mm-dd): ");
        String inputDate = scan.nextLine();

        LocalDate birthDate = LocalDate.parse(inputDate);
        LocalDate currentDate = LocalDate.now();

        Period age = Period.between(birthDate, currentDate);

        System.out.println("Your age is: " + age.getYears() + " years, "
                + age.getMonths() + " months, and "
                + age.getDays() + " days.");
    }
}

