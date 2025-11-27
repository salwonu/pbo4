public class ClockDisplay {
    private NumberDisplay hours;
    private NumberDisplay minutes;
    private NumberDisplay seconds;

    public ClockDisplay() {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        seconds = new NumberDisplay(60);
    }

    public void setTime(int h, int m, int s) {
        hours.setValue(h);
        minutes.setValue(m);
        seconds.setValue(s);
    }

    public void timeTick() {
        seconds.increment();
        if (seconds.getValue() == 0) {
            minutes.increment();
            if (minutes.getValue() == 0) {
                hours.increment();
            }
        }
    }

    public String getTime() {
        return hours.getDisplayValue() + ":" +
               minutes.getDisplayValue() + ":" +
               seconds.getDisplayValue();
    }
}
