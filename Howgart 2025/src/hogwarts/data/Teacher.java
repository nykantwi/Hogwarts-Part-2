package hogwarts.data;

public class Teacher {
    private String name;
    private House house;
    private int age;

    public Teacher(String name, House house, int age) {
        this.name = name;
        this.house = house;
        this.age = age;
    }
    public String getName() {
        return name;
    }

    public House getHouse() {
        return house;
    }
    public int getAge() {
        return age;
    }
}
