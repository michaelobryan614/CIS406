//Michael O'Bryan CIS406 Vacation Diary 1 Lab//
package vacationdiary1;

import java.util.Scanner;

public class VacationDiary1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Vacation Diary");
		System.out.println();
		
		System.out.print("Enter the vacation start date (mm/dd/yyy): ");
		String startDate = input.nextLine();
		
		System.out.print("Enter the vacation city: ");
		String city = input.nextLine();
		
		System.out.print("Enter the vacation country: ");
		String country = input.nextLine();
		
		System.out.print("Enter the number of days you vacationed: ");
		int vacationDays = input.nextInt();
		input.nextLine();
		
		System.out.print("Enter the method of travel (car, airplane, ship, train,bus): ");
		String travelMethod = input.nextLine();
		
		System.out.println("");
		System.out.println("Details of your trip:");
		System.out.println("Date: " + startDate);
		System.out.println("City: " + city);
		System.out.println("Country: " + country);
		System.out.println("Number of days: " + vacationDays);
		System.out.println("Traveled by: " + travelMethod);
		System.out.println("Bye!!!");
		
		input.close();
	}

}
