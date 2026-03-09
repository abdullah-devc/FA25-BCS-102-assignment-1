public class LabDemo {

    public static void main(String[] args) {

        Date d1 = new Date(10,3,2026);
        Date d2 = new Date(15,3,2026);

        // Different constructors
        Lab lab1 = new Lab();
        Lab lab2 = new Lab("A University");
        Lab lab3 = new Lab("B University","Computer Science","BCS-C",
                "Programming Lab",30,5,d1);

        // Copy constructor
        Lab lab4 = new Lab(lab3);

        // Booking
        lab3.bookComputers(10);

        // Cancel booking
        lab3.cancelBooking(3);

        // Compare labs
        System.out.println("Lab1 equals Lab2: " + lab1.equals(lab2));

        // Print details
        System.out.println(lab1);
        System.out.println(lab2);
        System.out.println(lab3);
        System.out.println(lab4);

        // Total labs
        System.out.println("Total Labs Created: " + Lab.getTotalLabs());
    }
}