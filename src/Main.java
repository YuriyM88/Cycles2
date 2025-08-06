//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");

        int save = 15000;
        int total = 0;
        int month = 0;
        while (total < 2_459_000) {
            month++;
            total += save;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + total + " рублей");
        }
        System.out.println("Потребуется " + month + " месяца для накопления");

        System.out.println("Задача 2");

        int i = 0;
        while (i < 10) {
            i++;
            System.out.print(i + " ");
        }
        System.out.println();
        for (int two = 10; two > 0; two--) {
            System.out.print(two + " ");
        }
        System.out.println();

        System.out.println("Задача 3");

        int populationY = 12_000_000;
        int birthRate = 17;
        int deathRate = 8;
        int years = 10;
        for (int year= 1; year <= years; year++ ) {
            int newBirths = populationY * birthRate / 1000;
            int deaths = populationY * deathRate / 1000;
            populationY = populationY + newBirths - deaths;
            System.out.println("Год " + year + ", численность населения составляет " + populationY);
        }

        System.out.println("Задача 4");
        int contribution = 15000;
        int month1 = 0;
        while (contribution < 12_000_000) {
            month1++;
            contribution = contribution + ((contribution / 100) * 7);
            System.out.println("Потребуется месяцев " + month1 + ", чтобы накопить " + contribution);
        }
        System.out.println("Потребуется " + month1 + " месяцев чтобы накопить");

        System.out.println("Задача 5");

        int contribution1 = 15000;
        int month2 = 0;
        while (contribution1 < 12_000_000) {
            month2++;
            contribution1 = contribution1 + ((contribution1 / 100) * 7);
            if (month2 % 6 == 0) {
                System.out.println("Потребуется месяцев " + month2 + ", чтобы накопить " + contribution1);
            }
        }

        System.out.println("Задача 6");

        int contribution3 = 15000;
        int totalMonth3 = 9 * 12;
        for (int month3 = 1; month3 <= totalMonth3; month3++) {
            contribution3 = contribution3 + ((contribution3 / 100) * 7);
            if (month3 % 6 == 0) {
                System.out.println("Каждые " + month3 + " месяцев. Сумма накоплений  " + contribution3);
            }
        }

        System.out.println("Задача 7");

        int firstFriday = 5;
        int daysInMonth = 31;
        System.out.println("Первая пятница месяца: " + firstFriday + "-е число");
        for (int day = firstFriday; day <= daysInMonth; day += 7) {
            System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
        }

        System.out.println("Задача 8");

        int currentYear = 2023;
        int startYear = currentYear - 200;
        int endYear = currentYear + 100;
        int firstCometYear = 0;

        System.out.println("Годы появления кометы:");

        while (firstCometYear < startYear) {
            firstCometYear += 79;
        }
        firstCometYear -= 79;
        for (int year = firstCometYear; year <= endYear; year += 79) {
            if (year >= startYear) {
                System.out.println(year);
            }
        }

    }
}