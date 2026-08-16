import java.util.Scanner;

public class MainAbstract{
	public static void main(String[] args) throws InterruptedException {
		
		Scanner lg = new Scanner(System.in);
		
		
		//TITLE
		System.out.println("======================================");
		System.out.println("======== FNB STAFF MAMAGEMENT ========");
		System.out.println("======================================");
		System.out.println(" ");
		
		//LOGIN SYSTEM
        System.out.print("Create a username: ");
        String username = lg.next();

        System.out.print("Create a password: ");
        String password = lg.next();

        int tries = 3;

        while (tries > 0) {

            System.out.println("\nLogin:");
            System.out.print("Enter username: ");
            String details = lg.next();

            System.out.print("Enter password: ");
            String details2 = lg.next();

            if (details.equals(username) && details2.equals(password)) {
                System.out.println("Login Successful");
                break;
            } else {
                tries--;
                System.out.println("Wrong details. Attempts left: " + tries);
            }
        }

        if (tries == 0) {
            System.out.println("Account locked");
            lg.close();
            return;
        }
		
		System.out.print("  Loading your profile  [          ]");
        String[] blocks = { "#", "##", "###", "####", "#####", "######", "#######", "########", "#########", "##########" };
        for (int i = 0; i < blocks.length; i++) {
            Thread.sleep(150);
            System.out.print("\r  Loading your profile  [" + String.format("%-10s", blocks[i]) + "]");
        }
        Thread.sleep(200);
        System.out.println("\r  Loading your profile  [  DONE!  ]   ");
        System.out.println();
        Thread.sleep(300);
		
		String position;
		
		//SPECIFIC NAMES FOR ROLES
		if(username.equalsIgnoreCase("Ntokozo") ||
		username.equalsIgnoreCase("Meshack") ||
		username.equalsIgnoreCase("Kele")){
			position = "Developer";
		} else {  //Everyone else
			position = "Manager";
		}
		
		System.out.println("\nWelcome " + username);
		System.out.println("Position: " + position);
		System.out.println(" ");
		System.out.println(" ");
		
		boolean running = true;
		
		Developer dr = new Developer();
		Manager mr = new Manager();

		dr.nameDeveloper = username;
		//dr.idDeveloper = "7411045678086";
		dr.salaryDeveloper = "R 35000";

		mr.nameManager = username;
		//mr.idManager = "7508175849084";
		mr.salaryManager = "R 26000";
		
		while(running) {

            //DEVELOPER MENU
            if(position.equals("Developer")) {

                System.out.println("\n===== DEVELOPER MENU =====");
                System.out.println("1. View Employees");
                System.out.println("2. Generate Salary Report");
                System.out.println("3. View System Logs");
                System.out.println("4. Exit");

                System.out.print("Choose option: ");
                int choice = lg.nextInt();

                switch(choice) {

                    case 1:
                        displayEmployees(dr, mr);
                        break;

                    case 2:
						System.out.println("\nGenerating salary report...");
                        break;

                    case 3:
                        System.out.println("\nViewing system logs...");
                        break;

                    case 4:
                        System.out.println("\nGoodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("\nInvalid option.");
                }
            }

            //MANAGER MENU
            else {

                System.out.println("\n===== MANAGER MENU =====");
                System.out.println("1. View Employees");
                System.out.println("2. Search Employee");
                System.out.println("3. Exit");

                System.out.print("Choose option: ");
                int choice = lg.nextInt();

                switch(choice) {

                    case 1:
						displayEmployees(dr, mr);
                        break;

                    case 2:
                        System.out.println("\nSearching employee...");
                        break;

                    case 3:
                        System.out.println("\nGoodbye!");
                        running = false;
                        break;

                    default:
                        System.out.println("\nInvalid option.");
                }
		
	}
		}
	}
	
	public static void displayEmployees(Developer dr, Manager mr) {

    System.out.println("\n========== FNB EMPLOYEE DATABASE ==========");

    dr.displayInfo();
    dr.calculateSalary();

    System.out.println("----------------------");

    mr.displayInfo();
    mr.calculateSalary();

    System.out.println("----------------------");
}
}
