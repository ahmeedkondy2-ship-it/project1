// Contest.java
import java.util.ArrayList;

// كلاس أساسي مجرد — ليس public
abstract class Contest {
    private String name;
    private String date;
    private ArrayList<String> participants = new ArrayList<>();

    public Contest(String name, String date) {
        this.name = name;
        this.date = date;
    }

    public String getName() { return name; }
    public String getDate() { return date; }

    public void addParticipant(String p) {
        participants.add(p);
    }

    public void showParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants found.");
        } else {
            System.out.println("Participants:");
            for (String p : participants) System.out.println("- " + p);
        }
    }

    public abstract void showInfo(); // تعدد الأشكال (Polymorphism)
}

// كلاس فرعي — ليس public
class SportContest extends Contest {
    private String type;

    public SportContest(String name, String date, String type) {
        super(name, date);
        this.type = type;
    }

    @Override
    public void showInfo() {
        System.out.println("[Sport Contest]");
        System.out.println("Name: " + getName());
        System.out.println("Date: " + getDate());
        System.out.println("Sport Type: " + type);
    }
}

// كلاس فرعي — ليس public
class ScienceContest extends Contest {
    private String level;

    public ScienceContest(String name, String date, String level) {
        super(name, date);
        this.level = level;
    }

    @Override
    public void showInfo() {
        System.out.println("[Science Contest]");
        System.out.println("Name: " + getName());
        System.out.println("Date: " + getDate());
        System.out.println("Level: " + level);
    }
}