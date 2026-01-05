package chapter2;

public class DateFormatter {
    public static void main(String[] args) {
        int month = 1;
        String monthNames;
        switch (month) {
            case 1:
                monthNames = "January 1, 2025";
                break;
            case 2:
                monthNames = "February";
                break;
            case 3:
                monthNames = "March";
                break;
            case 4:
                monthNames = "April";
                break;
            case 5:
                monthNames = "May";
                break;
            case 6:
                monthNames = "June";
                break;
            case 7:
                monthNames = "July";
                break;
            case 8:
                monthNames = "August";
                break;
            case 9:
                monthNames = "September";
                break;
            case 10:
                monthNames = "October";
                break;
            case 11:
                monthNames = "November";
                break;
            case 12:
                monthNames = "December";
                break;
            default:
                monthNames = "Invalid month";
                break;
        }
        System.out.println("The month is: " + monthNames);

    }
}
