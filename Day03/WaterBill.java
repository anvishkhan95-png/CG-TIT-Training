public class WaterBill {
    static double calculateBill(double usage) {
        double charge = 0;

      if (usage <= 20) {
            charge = usage * 15;
        } else if (usage <= 50) {
            charge = (20 * 15) + ((usage - 20) * 28);
        } else {
            charge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }
        if (usage < 15) {
            charge = charge - 100;
        } else if (usage > 60) {
            charge = charge + (charge * 12 / 100);
        }
        return charge;
    }
    public static void main(String[] args) {
        double usage = 65;
        double bill = calculateBill(usage);
        System.out.println("Water Usage: " + usage + " kL");
        System.out.println("Total Water Bill: Rs. " + bill);
    }
}
