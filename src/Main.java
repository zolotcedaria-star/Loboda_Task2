public class Main {
    public static void main(String[] args) {
        int startBalance = 100;
        int updateBalance = 1100;
        int bonus = 0;
        if (updateBalance > 1000) {
            bonus = updateBalance / 100;
        }

        int finalBalance = startBalance + updateBalance + bonus;
        System.out.println("Начисленный бонус: " + bonus + " руб.");
        System.out.println("Итоговый баланс: " + finalBalance + " руб.");
    }
}