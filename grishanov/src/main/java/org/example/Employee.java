public class Employee {
    private String fullName;
    private String position;
    private String email;
    private String phone;
    private double salary;
    private int age;

    public Employee(String fullName, String position, String email, String phone, double salary, int age) {
        this.fullName = fullName;
        this.position = position;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.age = age;
    }

    public void printInfo() {
        System.out.println("ФИО: " + fullName +
                ", Должность: " + position +
                ", Email: " + email +
                ", Телефон: " + phone +
                ", Зарплата: " + salary +
                ", Возраст: " + age);
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        Employee[] empArray = new Employee[5];

        empArray[0] = new Employee("Ivanov Ivan", "Engineer", "iv@mail.com", "8912121212", 30000, 30);
        empArray[1] = new Employee("Petrov Petra", "Manager", "petrov@mail.com", "8913131313", 50000, 45);
        empArray[2] = new Employee("Sidorov Ivan", "Technician", "sidorov@mail.com", "89214141414", 40000, 39);
        empArray[3] = new Employee("Popov Tolya", "Analyst", "popov@mail.com", "89151511515", 35000, 38);
        empArray[4] = new Employee("Sol Masha", "Director", "sol@mail.com", "891616161616", 70000, 42);

        System.out.println("Сотрудники старше 40 лет:");
        for (Employee emp : empArray) {
            if (emp.getAge() > 40) {
                emp.printInfo();
            }
        }
    }
}
