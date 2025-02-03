public class Park {
    private String name; // Название парка

    // Конструктор
    public Park(String name) {
        this.name = name;
    }


    public class Attraction {
        private String title; // Название
        private String hours; // Время работы
        private double price; // Стоимость

        // Конструктор внутреннего класса Attraction
        public Attraction(String title, String hours, double price) {
            this.title = title;
            this.hours = hours;
            this.price = price;
        }

        // Метод для информации о аттракционе
        public void displayInfo() {
            System.out.println("Аттракцион: " + title);
            System.out.println("Время работы: " + hours);
            System.out.println("Стоимость: " + price + " руб.");
            System.out.println(); // Пустая строка для разделения
        }
    }

    // Метод для вывода информации о парке
    public void displayParkInfo() {
        System.out.println("Парк: " + name);
        System.out.println();
    }

    public static void main(String[] args) {
        // Создаем объект парка
        Park amusementPark = new Park("Смайл Парк");

        // Выводим информацию о парке
        amusementPark.displayParkInfo();

        // Создаем аттракционы
        Park.Attraction rollerCoaster = amusementPark.new Attraction("Американские горки", "09:00 - 18:00", 1250);
        Park.Attraction ferrisWheel = amusementPark.new Attraction("Колесо обозрения", "10:00 - 23:00", 3000);
        Park.Attraction bumperCars = amusementPark.new Attraction("Батуты", "09:00 - 18:00", 1001);

        // Выводим информацию об аттракционах
        rollerCoaster.displayInfo();
        ferrisWheel.displayInfo();
        bumperCars.displayInfo();
    }
}