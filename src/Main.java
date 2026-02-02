import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Добро пожаловать в калькулятор расчёта пошлины для провоза товара!");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите цену товара (в руб.): ");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара (в кг): ");
        int weight = scanner.nextInt();
        System.out.print("Размер пошлины (в руб.) составит: " + calculateCustoms(price, weight));
    }

    public static int calculateCustoms(int price, int weight) {
        int dutyFromPrice = price /100;
        int dutyFromWeight = weight * 100;
        return dutyFromPrice+dutyFromWeight;
    }
}
