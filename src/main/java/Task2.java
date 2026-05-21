import java.io.*;
import java.util.*;

public class Task2 {
    public static void main(String[] args) {
        ArrayList<Toy> toys = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("toys.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(" ");
                String name = data[0];
                double price = Double.parseDouble(data[1]);
                int age = Integer.parseInt(data[2]);

                toys.add(new Toy(name, price, age));
            }
            reader.close();
            double maxPrice = 0;
            for (Toy toy : toys) {
                if (toy.age >= 2 && toy.age <= 5) {
                    if (toy.price > maxPrice) {
                        maxPrice = toy.price;
                    }
                }
            }
            System.out.println("Найдорожчі іграшки:");
            for (Toy toy : toys) {
                if (toy.age >= 2 && toy.age <= 5 &&
                        maxPrice - toy.price <= 1) {
                    System.out.println(
                            toy.name +
                                    " | Ціна: " + toy.price +
                                    " | Вік: " + toy.age
                    );
                }
            }
        } catch (IOException e) {
            System.out.println("Помилка читання файлу");
        }
    }
}
