package app;

public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Oleksandr Kolkov", "Java developer", "cool.progger@gmail.com", "+380680808688", 35);
        System.out.println("ПІБ співробітника - " + employee1.getFullName());
        System.out.println("посада: " + employee1.getPosition());
        System.out.println("email: " + employee1.getEmail());
        System.out.println("телефон: " + employee1.getPhone());
        System.out.println("вік: " + employee1.getAge());
        System.out.println();
        Car car1 = new Car();
        car1.start();
    }
}