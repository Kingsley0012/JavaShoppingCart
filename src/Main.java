import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    static Items user = new Items();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        BigDecimal sumTotal = new BigDecimal("0");
        BigDecimal[] itemArray = {new BigDecimal("0.0"), new BigDecimal("0.0"), new BigDecimal("0.0"),
                new BigDecimal("0.0"),new BigDecimal("0.0"),new BigDecimal("0.0"), new BigDecimal("0.0"),
                new BigDecimal("0.0")};

        boolean GameOver = true;
        while (GameOver) {
            try {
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
                            int ArrayPosition = (choice - 1);
                            BigDecimal itemTotal = new BigDecimal("0");
                            System.out.print("how many do you want to buy? ");
                            String StringItem = input.nextLine();
                            int ItemAmount = Integer.parseInt(StringItem);
                            if (ItemAmount <= 0) {
                                System.out.println("You can only get 1 or more");
                                continue;
                            }
                            if (user.getAmount(choice) == 0) {
                                System.out.println("Sorry "+ choice +" have finished");
                                break;
                            } else if (user.getAmount(choice) <= ItemAmount) {
                                System.out.println("Sorry we dont have that amount");
                                continue;
                            }
                            itemTotal = itemTotal.add(BigDecimal.valueOf(itemPrice)).add(BigDecimal.valueOf(ItemAmount));
                            double mulItemPriceAndAmount = (itemPrice * ItemAmount);
                            sumTotal = sumTotal.add(BigDecimal.valueOf(mulItemPriceAndAmount));
                            System.out.printf("%s Total price for %d is : %s",itemName,ItemAmount,itemTotal);

                            System.out.printf("""
                                    %d, %s added successfully
                                    Press enter to continue...
                                    """, ItemAmount, itemName);
                            /*switch (choice){
                                case 1 -> DDR5RAM4gbStickPrice += sumTotal;
                                case 2 -> RTX5090 += sumTotal;
                                case 3 -> playStation5 += sumTotal;
                                case 4 -> GTA6 += sumTotal;
                                case 5 -> NVMeSSD256GB += sumTotal;
                                case 6 -> NVMeSSD512GB += sumTotal;
                                case 7 -> NVMeSSD1tb += sumTotal;
                                case 8 -> OledMonitor += sumTotal;
                                default -> {
                                    return;
                                }
                            }*/
                            itemArray[ArrayPosition] = itemArray[ArrayPosition].add(BigDecimal.valueOf(mulItemPriceAndAmount));
                            input.nextLine();
                            System.out.print("\n".repeat(20));
                            break;
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                            System.out.println("Press enter to continue...");
                            input.nextLine();

                        }
                        break;
                    }

                } else if (choice == 0) {
                    System.out.println("Order completed...");
                    while (true) {
                        if (!payment(user, sumTotal,itemArray, sumTotal)) {
                            System.out.println("Insufficient balance!!!");
                            continue;
                        }
                        payment(user, sumTotal, itemArray, sumTotal);
                        GameOver = false;
                        break;

                    }


                }
                else {
                    System.out.println(choice + " is not available");
                    continue;
                }

            } catch (Exception e) {
                System.out.println(e);
                System.out.println("Press enter to continue...");
                input.nextLine();
            }
        }
    }


    public static boolean payment(Items user, BigDecimal amount, BigDecimal[] itemArray, BigDecimal sumTotal) {
        System.out.println("The total for everything is: $" + amount);
        System.out.println("Input the amount to pay: $");
        String SPay = input.nextLine();
        BigDecimal pay = new BigDecimal(SPay);
//        if (amount > pay){nextLine
        if (amount.compareTo(pay) > 0) {
            return false;
        } else if (amount.compareTo(pay) == 0) {
            System.out.println("Payment sufficient");
//            user.setMoney(user.getMoney() + pay);
            user.setMoney(user.getMoney().add(pay));
            receipt(user, itemArray, sumTotal);
            return true;
        }
        BigDecimal change = pay.subtract(amount);
        System.out.printf("Here is your change: $%.3f",change);
        user.setMoney(user.getMoney().add(pay));
        receipt(user, itemArray, sumTotal);
        return true;
    }

    public static void receipt(Items user, BigDecimal[] itemArray, BigDecimal sumTotal) {
        System.out.println("Items bought are:");
        int i = 0;
        int j = 0;
        for (BigDecimal item : itemArray) {
            j++;
            if (item.compareTo(BigDecimal.ZERO) == 0){
                continue;
            }
            i++;
            String itemName = user.getItem(i);
//            int itemNumber = user.getItemNumber(String.valueOf(item));
            BigDecimal numOfItem = new BigDecimal("0");
            numOfItem = numOfItem.add(BigDecimal.valueOf(user.getPrice(j)));
            numOfItem = itemArray[j -1].divide(numOfItem, 3 , RoundingMode.HALF_UP);
            System.out.printf("""
                    %d).Item name: %s
                        Number of item bought: %.0f
                        The price total all the item bought: $%.3f
                    """, i,itemName,  numOfItem, itemArray[j-1]);
        }
        System.out.print("\nThe total price for everything is: $" + sumTotal);
    }

}
