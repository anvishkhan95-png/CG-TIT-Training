public class TrainArrival {

    public static void calculateArrival(int hour, int minute, int duration) {
        int totalMinutes = (hour * 60) + minute + duration;
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;

        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalHour, arrivalMinute, daysAhead);
    }
    public static void main(String[] args) {
        int hour = 22;
        int minute = 45;
        int duration = 195;

        calculateArrival(hour, minute, duration);
    }
}
