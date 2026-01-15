import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите имя первого пользователя: ");
        Scanner in = new Scanner(System.in);
        String name1 = in.nextLine();
        System.out.println("Введите возраст первого пользователя: ");
        Integer age1 = in.nextInt();
        User user1 = new User(name1, age1);
        in.nextLine();
        System.out.println("Введите имя второго пользователя: ");
        String name2 = in.nextLine();
        System.out.println("Введите возраст второго пользователя: ");
        Integer age2 = in.nextInt();
        User user2 = new User(name2, age2);
        if (age1 < age2){
            System.out.println(user1.toString());
        }
        else if (age1 == age2){
            System.out.println("Возраста двух пользователей равны");
        }
        else System.out.println(user2.toString());
    }
}