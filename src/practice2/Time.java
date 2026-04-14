package practice2;

public class Time {

    private int hour;
    private int minute;
    private int second;

    
    public Time(int hour, int minute, int second) {
        setTime(hour, minute, second);
    }

    
    public void setTime(int hour, int minute, int second) {
        if (hour < 0 || hour > 23 ||
            minute < 0 || minute > 59 ||
            second < 0 || second > 59) {

            this.hour = 0;
            this.minute = 0;
            this.second = 0;
        } else {
            this.hour = hour;
            this.minute = minute;
            this.second = second;
        }
    }

   
    public String toUniversal() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }

  
    public String toStandard() {
        int standardHour = hour % 12;
        if (standardHour == 0) {
            standardHour = 12;
        }

        String amPm = (hour < 12) ? "AM" : "PM";

        return String.format("%02d:%02d:%02d %s",
                standardHour, minute, second, amPm);
    }

    // Add another Time object (non-static)
    public void add(Time other) {
        this.second += other.second;
        this.minute += other.minute + this.second / 60;
        this.second %= 60;

        this.hour += other.hour + this.minute / 60;
        this.minute %= 60;

        this.hour %= 24;
    }

    public static void main(String[] args) {

        Time t = new Time(23, 5, 6);
        System.out.println(t.toUniversal());  // 23:05:06
        System.out.println(t.toStandard());   // 11:05:06 PM

        Time t2 = new Time(4, 24, 33);
        t.add(t2);

        System.out.println(t.toUniversal());  // result after addition
    }
}
