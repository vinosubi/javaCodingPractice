package java8.streamApI;

public class EmployeeBasic3DTO
{
    private String name;
    private int age;

    public EmployeeBasic3DTO(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    @Override
    public String toString() {
        return "EmployeeBasic3DTO{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
