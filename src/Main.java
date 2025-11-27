// Main.java
import java.util.Scanner;

public class Main { // ← public إلزامي
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ContestService service = new ContestService();

        while (true) {
            System.out.println("\n===== Contest System =====");
            System.out.println("1- Add Contest");
            System.out.println("2- Show All Contests");
            System.out.println("3- Search Contest");
            System.out.println("4- Add Participant");
            System.out.println("5- Show Participants");
            System.out.println("0- Exit");
            System.out.print("Choose: ");

            int ch = input.nextInt();
            input.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Contest Name: ");
                    String name = input.nextLine();
                    System.out.print("Contest Date: ");
                    String date = input.nextLine();
                    System.out.println("Contest Type: 1- Sport   2- Science");
                    int t = input.nextInt();
                    input.nextLine();

                    if (t == 1) {
                        System.out.print("Sport Type: ");
                        String type = input.nextLine();
                        service.addContest(new SportContest(name, date, type));
                    } else {
                        System.out.print("Science Level: ");
                        String level = input.nextLine();
                        service.addContest(new ScienceContest(name, date, level));
                    }
                    System.out.println("Contest added successfully.");
                    break;

                case 2:
                    service.displayAllContests();
                    break;

                case 3:
                    System.out.print("Enter contest name: ");
                    Contest c = service.findContestByName(input.nextLine());
                    if (c != null) c.showInfo();
                    else System.out.println("Contest not found.");
                    break;

                case 4:
                    System.out.print("Contest Name: ");
                    c = service.findContestByName(input.nextLine());
                    if (c != null) {
                        System.out.print("Participant Name: ");
                        c.addParticipant(input.nextLine());
                        System.out.println("Participant added.");
                    } else {
                        System.out.println("Contest not found.");
                    }
                    break;

                case 5:
                    System.out.print("Contest Name: ");
                    c = service.findContestByName(input.nextLine());
                    if (c != null) c.showParticipants();
                    else System.out.println("Contest not found.");
                    break;

                case 0:
                    System.out.println("Exiting...");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}