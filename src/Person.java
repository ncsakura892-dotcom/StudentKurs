public class Person {
    private String name;
    private  String LAstNaem;
    private int dataJfBirth;

    public Person() {
    }


    public Person(String name, String LAstNaem, int dataJfBirth) {
        this.name = name;
        this.LAstNaem = LAstNaem;
        this.dataJfBirth = dataJfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLAstNaem() {
        return LAstNaem;
    }

    public void setLAstNaem(String LAstNaem) {
        this.LAstNaem = LAstNaem;
    }

    public int getDataJfBirth() {
        return dataJfBirth;
    }

    public void setDataJfBirth(int dataJfBirth) {
        this.dataJfBirth = dataJfBirth;
    }


    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\n' +
                ", LAstNaem='" + LAstNaem +"\n" +
                ", dataJfBirth=" + dataJfBirth +"\n";
    }
}
















