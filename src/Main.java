public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");
        int clientOS = 1;
        switch (clientOS) {
            case 0:
                System.out.println("Установите версию приложения для iOS по ссылке");
                break;
            case 1:
                System.out.println("Установите версию приложения для Android по ссылке");
                break;
            default:
                System.out.println("Доступно только для iOS и Android");
                break;

        }
        System.out.println("Задание 2");

        int clientDeviceYear = 2016;
        int oS = 0;

        switch (oS) {
            case 0 -> {
                if (clientDeviceYear < 2015) {
                    System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                } else {
                    System.out.println("Установите версию приложения для iOS по ссылке");
                }
            }
            case 1 -> {
                if (clientDeviceYear < 2015) {
                    System.out.println("Установите облегченную версию приложения для Android по ссылке");
                } else {
                    System.out.println("Установите версию приложения для Android по ссылке");
                }
            }
            default -> System.out.println("Доступно только для iOS и Android");
        }
        System.out.println("Задание 3");

        int year = 2024;

        if (year < 1584) {
            System.out.println("Григорианский календарь еще не был введен");
        } else if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " год високосный");
        } else {
            System.out.println(year + " год не является високосным");
        }
        System.out.println("Задание 4");

        Integer deliveryDistance = 15;
        int day = 1;


        switch (deliveryDistance) {
            case Integer d when d < 20 -> System.out.println("Потребуется дней: " + day);
            case Integer d when d >= 20 && d <= 60 -> System.out.println("Потребуется дней: " + (day + 1));
            case Integer d when d > 60 && d <= 100 -> System.out.println("Потребуется дней: " + (day + 2));
            default -> System.out.println("На такое расстояние не возим");
        }
        System.out.println("Задание 5");
        int monthNumber = 5;
        switch (monthNumber) {
            case 12, 1, 2 -> System.out.println("Зима");
            case 3, 4, 5 -> System.out.println("Весна");
            case 6, 7, 8 -> System.out.println("Лето");
            case 9, 10, 11 -> System.out.println("Осень");
            default -> System.out.println("Такого месяца не существует");

        }


    }


}
