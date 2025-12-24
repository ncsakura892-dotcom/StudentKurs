import java.util.Arrays;

public class Group {
    private String name;
    private int startDate;
    private String mentor;
    private Person[] person;

    public Group() {
    }


    public Group(String name, int startDate, String mentor, Person[] person) {
        this.name = name;
        this.startDate = startDate;
        this.mentor = mentor;
        this.person = person;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getStartDate() {
        return startDate;
    }

    public void setStartDate(int startDate) {
        this.startDate = startDate;
    }

    public String getMentor() {
        return mentor;
    }
    public void setMentor(String mentor) {
        this.mentor = mentor;
    }

    @Override
    public String toString() {
        return "Group\n" +
                "name='" + name + '\n' +
                ", startDate=" + startDate +
                ", mentor='" + mentor + '\n' +
                ", person=" + Arrays.toString(person) +"\n";
    }
}
