//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("1е задание. Вывод строки после конкатенации строке в консоль");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — "+fullName);

        System.out.println("2е задание - Напишите программу, которая изменит написание Ф. И. О. сотрудника с Ivanov Ivan Ivanovich на полностью заглавные буквы");
        System.out.println("Ф. И. О. сотрудника — " + fullName.toUpperCase());

        System.out.println("3е задание - Напишите программу, которая заменяет символ «ё» на символ «е».");
        fullName = "Иванов Семён Семёнович";
        System.out.println(fullName.replace("ё", "е"));
    }
}