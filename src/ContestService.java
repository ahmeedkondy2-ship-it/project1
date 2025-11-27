import java.util.ArrayList;
public class ContestService {
 
    private ArrayList<Contest> contests = new ArrayList<>();

    public void addContest(Contest contest) {
        contests.add(contest);
    }

    public Contest findContestByName(String name) {
        for (Contest c : contests) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public void displayAllContests() {
        if (contests.isEmpty()) {
            System.out.println("No contests available.");
            return;
        }
        for (Contest c : contests) {
            c.showInfo();
            System.out.println();
        }
    }
}   

