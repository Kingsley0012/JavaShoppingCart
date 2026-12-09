import java.math.BigDecimal;

public class Items {
    private double DDR5RAM4gbStickPrice = 210_099.99;
    private double RTX5090 = 2_560_049.99;
    private double playStation5 = 1_000_099.99;
    private double GTA6 = 150_599.99;
    private double NVMeSSD256GB = 64_999.99;
    private double NVMeSSD512GB = 128_999.99;
    private double NVMeSSD1tb = 256_999.99;
    private double OledMonitor = 178_569.99;
    private BigDecimal money = new BigDecimal("0");



    private int AmountDDR5RAM4gbStickPrice = 100;
    private int AmountRTX5090 = 100;
    private int AmountPlayStation5 = 100;
    private int AmountGTA6 = 100;
    private int AmountNVMeSSD256GB = 100;
    private int AmountNVMeSSD512GB = 100;
    private int AmountNVMeSSD1tb = 100;
    private int AmountOledMonitor = 100;

    public Items() {

    }

    public Items(double DDR5RAM4gbStickPrice, double RTX5090, double playStation5, double GTA6, double NVMeSSD256GB,
                 double NVMeSSD512GB, double NVMeSSD1tb, double OledMonitor) {
        this.DDR5RAM4gbStickPrice = DDR5RAM4gbStickPrice;
        this.RTX5090 = RTX5090;
        this.playStation5 = playStation5;
        this.GTA6 = GTA6;
        this.NVMeSSD256GB = NVMeSSD256GB;
        this.NVMeSSD512GB = NVMeSSD512GB;
        this.NVMeSSD1tb = NVMeSSD1tb;
        this.OledMonitor = OledMonitor;
    }

    public String getItem(int item) {
        return switch (item) {
            case 1 -> "DDR5RAM4gbStickPrice";
            case 2 -> "RTX5090";
            case 3 -> "playStation5";
            case 4 -> "GTA6";
            case 5 -> "NVMeSSD256GB";
            case 6 -> "NVMeSSD512GB";
            case 7 -> "NVMeSSD1tb";
            case 8 -> "OledMonitor";
            default -> "Item not found";
        };
    }

    public int getItemNumber(String item) {
        return switch (item) {
            case "DDR5RAM4gbStickPrice" -> 1;
            case "RTX5090" -> 2;
            case "playStation5" -> 3;
            case "GTA6" -> 4;
            case "NVMeSSD256GB" -> 5;
            case "NVMeSSD512GB" -> 6;
            case "NVMeSSD1tb" -> 7;
            case "OledMonitor" -> 8;
            default -> 0;
        };
    }

    public double getPrice(int item) {
        return switch (item) {
            case 1 -> DDR5RAM4gbStickPrice;
            case 2 -> RTX5090;
            case 3 -> playStation5;
            case 4 -> GTA6;
            case 5 -> NVMeSSD256GB;
            case 6 -> NVMeSSD512GB;
            case 7 -> NVMeSSD1tb;
            case 8 -> OledMonitor;
            default -> -1;
        };
    }

    public boolean checkItem(int item) {
        return ((item > 0) && (item <= 8));
    }

    public int getAmount(int item) {
        return switch (item) {
            case 1 -> AmountDDR5RAM4gbStickPrice;
            case 2 -> AmountRTX5090;
            case 3 -> AmountPlayStation5;
            case 4 -> AmountGTA6;
            case 5 -> AmountNVMeSSD256GB;
            case 6 -> AmountNVMeSSD512GB;
            case 7 -> AmountNVMeSSD1tb;
            case 8 -> AmountOledMonitor;
            default -> -1;
        };
    }

    public void stocks() {
        System.out.println("Here are the items available:");
        System.out.println("1).DDR5 ram 4gb sticks: $" +  DDR5RAM4gbStickPrice);
        System.out.println("2).RTX5090: $" + RTX5090);
        System.out.println("3).playstation5: $" + playStation5);
        System.out.println("4).GTA6: $" + GTA6);
        System.out.println("5).NVMeSSD256GB: $" + NVMeSSD256GB);
        System.out.println("6).NVMeSSD512GB: $" + NVMeSSD512GB);
        System.out.println("7).NVMeSSD1tb: $" + NVMeSSD1tb);
        System.out.println("8).OledMonitor: $" + OledMonitor);
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = this.money.add(money) ;
    }

    public double getDDR5RAM4gbStickPrice() {
        return DDR5RAM4gbStickPrice;
    }

    public void setDDR5RAM4gbStickPrice(double DDR5RAM4gbStickPrice) {
        this.DDR5RAM4gbStickPrice = DDR5RAM4gbStickPrice;
    }

    public double getRTX5090() {
        return RTX5090;
    }

    public void setRTX5090(double RTX5090) {
        this.RTX5090 = RTX5090;
    }

    public double getPlayStation5() {
        return playStation5;
    }

    public void setPlayStation5(double playStation5) {
        this.playStation5 = playStation5;
    }

    public double getGTA6() {
        return GTA6;
    }

    public void setGTA6(double GTA6) {
        this.GTA6 = GTA6;
    }

    public double getNVMeSSD256GB() {
        return NVMeSSD256GB;
    }

    public void setNVMeSSD256GB(double NVMeSSD256GB) {
        this.NVMeSSD256GB = NVMeSSD256GB;
    }

    public double getNVMeSSD512GB() {
        return NVMeSSD512GB;
    }

    public void setNVMeSSD512GB(double NVMeSSD512GB) {
        this.NVMeSSD512GB = NVMeSSD512GB;
    }

    public double getNVMeSSD1tb() {
        return NVMeSSD1tb;
    }

    public void setNVMeSSD1tb(double NVMeSSD1tb) {
        this.NVMeSSD1tb = NVMeSSD1tb;
    }

    public double getOledMonitor() {
        return OledMonitor;
    }

    public void setOledMonitor(double oledMonitor) {
        OledMonitor = oledMonitor;
    }

    public int getAmountDDR5RAM4gbStickPrice() {
        return AmountDDR5RAM4gbStickPrice;
    }

    public void setAmountDDR5RAM4gbStickPrice(int amountDDR5RAM4gbStickPrice) {
        AmountDDR5RAM4gbStickPrice = amountDDR5RAM4gbStickPrice;
    }

    public int getAmountRTX5090() {
        return AmountRTX5090;
    }

    public void setAmountRTX5090(int amountRTX5090) {
        AmountRTX5090 = amountRTX5090;
    }

    public int getAmountPlayStation5() {
        return AmountPlayStation5;
    }

    public void setAmountPlayStation5(int amountPlayStation5) {
        AmountPlayStation5 = amountPlayStation5;
    }

    public int getAmountGTA6() {
        return AmountGTA6;
    }

    public void setAmountGTA6(int amountGTA6) {
        AmountGTA6 = amountGTA6;
    }

    public int getAmountNVMeSSD256GB() {
        return AmountNVMeSSD256GB;
    }

    public void setAmountNVMeSSD256GB(int amountNVMeSSD256GB) {
        AmountNVMeSSD256GB = amountNVMeSSD256GB;
    }

    public int getAmountNVMeSSD512GB() {
        return AmountNVMeSSD512GB;
    }

    public void setAmountNVMeSSD512GB(int amountNVMeSSD512GB) {
        AmountNVMeSSD512GB = amountNVMeSSD512GB;
    }

    public int getAmountNVMeSSD1tb() {
        return AmountNVMeSSD1tb;
    }

    public void setAmountNVMeSSD1tb(int amountNVMeSSD1tb) {
        AmountNVMeSSD1tb = amountNVMeSSD1tb;
    }

    public int getAmountOledMonitor() {
        return AmountOledMonitor;
    }

    public void setAmountOledMonitor(int amountOledMonitor) {
        AmountOledMonitor = amountOledMonitor;
    }
}
