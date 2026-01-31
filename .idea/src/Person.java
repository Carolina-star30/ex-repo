public class Person {
    String fulName;
    int age;

    public void move() {
        System.out.println("Persoana  se misca ...");
    }
    public void talk() {
        System.out.println("Persoana  vorbeste ...");
    }

    public Person() {

    }

    public Person(String fulName, int age) {

        this.fulName = fulName;
        this.age = age;
    }

    public static void main(String[] args) {
        Person p1 = new Person();
        Person p2 = new Person("Ion Dan",36);

        p1.fulName = "Mihai";

        p1.move();
        p2.talk();

    }

}
