abstract class Ticket {
    private static int totalBookings = 0;
    private final int seatNumber;
    private String movieName;

    public Ticket(String movieName, int seatNumber) {
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        totalBookings++;
    }

    public String getMovieName() {
        return movieName;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public static int getTotalBookings() {
        return totalBookings;
    }

    public abstract double calculatePrice();
}

class RegularTicket extends Ticket {
    public RegularTicket(String movieName, int seatNumber) {
        super(movieName, seatNumber);
    }

    public double calculatePrice() {
        return 350.0;
    }
}

class PremiumTicket extends Ticket {
    private double serviceCharge;

    public PremiumTicket(String movieName, int seatNumber, double serviceCharge) {
        super(movieName, seatNumber);
        this.serviceCharge = serviceCharge;
    }

    public double calculatePrice() {
        return 1250.0 + serviceCharge;
    }
}

class StudentTicket extends Ticket {
    private double discount;

    public StudentTicket(String movieName, int seatNumber, double discount) {
        super(movieName, seatNumber);
        this.discount = discount;
    }

    public double calculatePrice() {
        return 300.0 - discount;
    }
}

public class main {
    public static void main(String[] args) {
        Ticket t1 = new RegularTicket("SPIRIT", 10);
        Ticket t2 = new PremiumTicket("VARANASI", 5, 80);
        Ticket t3 = new StudentTicket("ANIMAL", 8, 30);
        Ticket t4 = new PremiumTicket("SALAAR 2", 7, 70);
        Ticket t5 = new RegularTicket("ANIMAL PARK", 18);

        System.out.println(t1.getMovieName() + " Price: " + t1.calculatePrice());
        System.out.println(t2.getMovieName() + " Price: " + t2.calculatePrice());
        System.out.println(t3.getMovieName() + " Price: " + t3.calculatePrice());
        System.out.println(t4.getMovieName() + " Price: " + t4.calculatePrice());
        System.out.println(t5.getMovieName() + " Price: " + t5.calculatePrice());

        System.out.println("Total Bookings: " + Ticket.getTotalBookings());
    }
}