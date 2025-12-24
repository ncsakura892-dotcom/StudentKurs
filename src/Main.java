import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //  Company деген класс тузунуз, полелери
        //        (company name, country, year of foundation,
        //        founder, Groups[] groups;).
        //        Group деген класс тузунуз, полелери(group
        //        name, start date, mentor), ушул класс Company
        //        класска поле катары массив болуп барат.
        //        Person деген класс тузунуз, полелери(first
        //        name, last name, date of birth) ушул класс
        //        Group класска поле катары барат (Person[])
        //        people;.
        //        main ден класстардын объектин тузуп
        //        полелерине маани бериниз жана консольго
        //                чыгарыныз/


        Person person1 = new Person("Asan","Asandekov",13);
        Person person2 = new Person("Munar","Munardekov",18);
        Person person3 = new Person("Yson","Ysonov",13);
        Person[] person={person1,person2,person3};

        Group group1 = new Group("Java",21,"Aijan", person);
        Group group2 = new Group("JavaS",19,"Aijan",person);
        Group group3 = new Group("Java",20,"Aijan",person);
        Group[] groups={group1,group2,group3};


        Company company1 = new Company("Java","Esen Niazov",2000,"joma",groups);
        Company company2 = new Company("Java","Esen Niazov",2000,"joma",groups);
        Company company3 = new Company("Java","Esen Niazov",2000,"joma",groups);

    Company[]companies={company1,company2,company3};
        System.out.println(Arrays.toString(companies));



    }
}