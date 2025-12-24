import java.util.Arrays;

public class Company {


    private String companyName;
    private String country;
    private int yearOfFoundation;
    private String founder;
    private Group[] group;

    public Company() {
    }


    public Company(String companyName, String country, int yearOfFoundation, String founder, Group[] group) {
        this.companyName = companyName;
        this.country = country;
        this.yearOfFoundation = yearOfFoundation;
        this.founder = founder;
        this.group = group;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getYearOfFoundation() {
        return yearOfFoundation;
    }

    public void setYearOfFoundation(int yearOfFoundation) {
        this.yearOfFoundation = yearOfFoundation;
    }

    public String getFounder() {
        return founder;
    }

    public void setFounder(String founder) {
        this.founder = founder;
    }

    public Group[] getGroup() {
        return group;
    }

    public void setGroup(Group[] group) {
        this.group = group;
    }


    @Override
    public String toString() {
        return "  Company\n" +
                "companyName='" + companyName + '\n' +
                ", country='" + country + '\n' +
                ", yearOfFoundation=" + yearOfFoundation +
                ", founder='" + founder + '\n' +
                ", group=" + Arrays.toString(group) +"\n";
    }
}