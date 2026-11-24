import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    static Items user = new Items();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        String[] items = new String[8];
        float sumTotal = 0.0f;
        while (true) {
            try {
                int size = 0;
                user.stocks();
                System.out.println("NOTE: Write the item you want according to its number the exact way you see it.");
                System.out.println("Input '0' to finish ordering.");
                String SChoice = input.nextLine();
                int choice = Integer.parseInt(SChoice);

                if (user.checkItem(choice)) {
                    while (true) {
                        try {
                            double itemPrice = user.getPrice(choice);
                            String itemName = user.getItem(choice);
                            System.out.println("how many do you want to buy");
                            String SItemAmount = input.nextLine();
                            int ItemAmount = Integer.parseInt(SItemAmount);
                            if (ItemAmount <= 0) {
                                System.out.println("You can only get 1 or more");
                                continue;
                            }
                            if (user.getAmount(choice) == 0) {
                                System.out.println("Sorry item have finished");
                                break;
                            } else if (user.getAmount(choice) <= ItemAmount) {
                                System.out.println("Sorry we dont have that amount");
                                continue;
                            }
                            sumTotal = (float) (sumTotal + (itemPrice * ItemAmount));
                            System.out.println(sumTotal);
                            items[size] = itemName;
                            System.out.println("Item added to cart");
                            break;
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                            System.out.println("Press enter to continue...");
                            input.nextLine();

                        }

                    }

                } else if (choice == 0) {
                    System.out.println("Order completed...");
                    while (true) {
                        if (!payment(user, sumTotal)) {
                            System.out.println("Insufficient balance!!!");
                            continue;
                        }
                        payment(user, sumTotal);
                        break;

                    }


                }
                else {
                    System.out.println(choice + " is not available");
                    continue;
                }

            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Press enter to continue...");
                input.nextLine();
            }
        }
    }


    public static boolean payment(Items user, float amount) {
        System.out.println("The total for everything is: $" + amount);
        System.out.println("Input the amount to pay: $");
        String SPay = input.nextLine();
        double pay = Double.parseDouble(SPay);
        if (amount > pay){
            return false;
        } else if (amount == pay) {
            System.out.println("Payment sufficient");
            user.setMoney(user.getMoney() + pay);
            return true;
        }
        double change = pay - amount;
        System.out.println("Here is your change: $" + change);
        amount = (float) (pay - change);
        user.setMoney(user.getMoney() + amount);
        return true;
    }

    public static void reciept(String[] items) {
        System.out.println("Items bought are:");
        int i = 0;
        for (String item : items) {
            i++;
            System.out.println(i + ")." + item);
        }
    }

}
