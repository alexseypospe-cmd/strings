public class Main {
    public static void main(String[] args) {

        // Задание 1
        System.out.println("Задание 1");
        String firstName = "Ivan"; // имя
        String middleName = "Ivanovich"; //отчество
        String lastName = "Ivanov"; // фамилия
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф. И. О. сотрудника — " + fullName);

        // Задание 2
        System.out.println("Задание 2");
        String bigfullName = fullName.toUpperCase();
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — "+ bigfullName);

        // Задание 3
        System.out.println("Задание 3");
        String fullName1 = "Иванов Семён Семёнович";
        fullName = fullName1.replace("ё", "е");
        System.out.println("Данные Ф. И. О. сотрудника — " + fullName);
    }
}

