public class Date {

    private int day;
    private int month;
    private int year;

    // Parameterized constructor
    public Date(int day, int month, int year) {
        setDay(day);
        setMonth(month);
        setYear(year);
    }

    // Copy constructor
    public Date(Date other) {
        this.day = other.getDay();
        this.month = other.getMonth();
        this.year = other.getYear();
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        if(day >= 1 && day <= 31)
            this.day = day;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        if(month >= 1 && month <= 12)
            this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if(year > 0)
            this.year = year;
    }

    public boolean equals(Date other){
        return this.day == other.day &&
               this.month == other.month &&
               this.year == other.year;
    }

    @Override
    public String toString() {
        return String.format("%02d-%02d-%d", day, month, year);
    }
}