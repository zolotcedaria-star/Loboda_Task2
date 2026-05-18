public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        int startBalance = 100;
        int updateBalance = 1100;
        int bonus = 0;
        if (updateBalance > 1000) {
            bonus = updateBalance / 100;
        }

        int finalBalance = startBalance + updateBalance + bonus;
        System.out.println(finalBalance);
    }
}