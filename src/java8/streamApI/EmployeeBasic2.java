package java8.streamApI;

import java.util.List;

public class EmployeeBasic2 {

    String name;
    List<String> phones;

    public EmployeeBasic2(String name, List<String> phones) {
        this.name = name;
        this.phones = phones;
    }

    public List<String> getPhones() {
        return phones;
    }
}
