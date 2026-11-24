import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    static Items user = new Items();
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        String[] items = new String[8];
        String[] stocks = {"DDR5RAM4gbStickPrice", "rtx5090", "playStation5",  "gta6", "NVMeSSD256GB", "NVMeSSD512GB"
        , "NVMeSSD1tb", "oledmonitor"};
        while (true) {
            try {
                while (true) {
                    user.stocks();
                    System.out.println("NOTE: Write the item the way you see it");
                    System.out.println("Input 'done' to finish ordering.");
                    String item = input.nextLine().toLowerCase();
                    if (checkItems(stocks, item)) {
                        System.out.println("yes");
                        break;
                    } else {
                        System.out.println("no");
                        continue;
                    }


                }
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
    public static boolean checkItems(String[] item, String choice) {
        int num = 0;
        for (String i : item) {
            if (Objects.equals(choice, i)) {
                num = num + 1;
            }
        }
        return num == 1;
    }
}
