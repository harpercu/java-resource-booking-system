import java.time.*;
public class BookingSystemTest {
    public static void main(String[] args) {
        BookingSystem s = new BookingSystem();
        LocalDate d = LocalDate.of(2027,1,10);
        LocalTime a = LocalTime.of(9,0), b = LocalTime.of(10,0), c = LocalTime.of(11,0);
        int id = s.book("Room 101","Faculty A",d,a,b).id;
        try {
            s.book("Room 101","Faculty B",d,a,b);
            throw new AssertionError("Overlap accepted");
        } catch (IllegalArgumentException expected) {}
        s.book("Room 101","Faculty B",d,b,c);
        s.book("Computer Lab","Faculty C",d,a,b);
        if(s.allBookings().size()!=3 || !s.cancel(id) || s.cancel(id))
            throw new AssertionError("Booking or cancellation failed");
        s.book("Room 101","Faculty D",d,a,b);
        try {
            s.book("Room 101","Faculty E",d,c,b);
            throw new AssertionError("Invalid interval accepted");
        } catch (IllegalArgumentException expected) {}
        System.out.println("All tests passed");
    }
}
