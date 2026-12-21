public class SmartThermostat {
    static String getMode(char season, int temp) {
        if (season == 'S') {
            if (temp > 28) {
                return "High Cool";
            } else if (temp >= 23) {
                return "Eco Cool";
            } else {
                return "Fan Only";
            }
        }
        else if (season == 'W') {
            if (temp < 16) {
                return "High Heat";
            } else if (temp <= 22) {
                return "Eco Heat";
            } else {
                return "Fan Only";
            }
        }
        return "Invalid Season";
    }
    public static void main(String[] args) {
        char season = 'S';
        int temp = 26;
        String mode = getMode(season, temp);
        System.out.println("Season: Summer | Temp: " + temp
                + " C -> Mode: " + mode);
    }
}
