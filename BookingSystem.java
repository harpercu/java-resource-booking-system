import java.util.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class BookingSystem {
    static class Booking {
        final int id;
        final String resource, faculty;
        final LocalDate date;
        final LocalTime start, end;
        Booking(int id, String resource, String faculty, LocalDate date, LocalTime start, LocalTime end) {
            this.id=id; this.resource=resource; this.faculty=faculty;
            this.date=date; this.start=start; this.end=end;
        }
        public String toString() {
            return id+" | "+resource+" | "+faculty+" | "+date+" | "+start+"-"+end;
        }
    }
    private final Map<String, List<Booking>> resources = new LinkedHashMap<>();
    private int nextId=1;
    public BookingSystem() {
        for(String name : Arrays.asList("Room 101", "Computer Lab", "Seminar Hall"))
            resources.put(name, new ArrayList<>());
    }
    public Booking book(String resource, String faculty, LocalDate date, LocalTime start, LocalTime end) {
        List<Booking> bookings=resources.get(resource);
        if(bookings==null || faculty.trim().isEmpty() || !start.isBefore(end))
            throw new IllegalArgumentException("Invalid resource, faculty or time interval.");
        for(Booking b: bookings)
            if(b.date.equals(date) && start.isBefore(b.end) && b.start.isBefore(end))
                throw new IllegalArgumentException("Conflict with booking "+b.id);
        Booking b=new Booking(nextId++,resource,faculty,date,start,end);
        bookings.add(b);
        return b;
    }
    public boolean cancel(int id) {
        for(List<Booking> list: resources.values())
            if(list.removeIf(b -> b.id==id)) return true;
        return false;
    }
    public List<Booking> allBookings() {
        List<Booking> result=new ArrayList<>();
        resources.values().forEach(result::addAll);
        result.sort(Comparator.comparing((Booking b)->b.date).thenComparing(b->b.start));
        return result;
    }
    public static void main(String[] args) {
        BookingSystem system=new BookingSystem();
        try(Scanner sc=new Scanner(System.in)) {
            while(true) {
                System.out.println("\n1. Book  2. List bookings  3. Cancel  4. Resources  0. Exit");
                if(!sc.hasNextLine()) return;
                try {
                    switch(sc.nextLine().trim()) {
                        case "1":
                            System.out.println("Resource: "+system.resources.keySet());
                            String resource=sc.nextLine().trim();
                            System.out.println("Faculty name:"); String faculty=sc.nextLine();
                            System.out.println("Date (YYYY-MM-DD):"); LocalDate date=LocalDate.parse(sc.nextLine());
                            System.out.println("Start (HH:mm):"); LocalTime start=LocalTime.parse(sc.nextLine());
                            System.out.println("End (HH:mm):"); LocalTime end=LocalTime.parse(sc.nextLine());
                            System.out.println("Confirmed: "+system.book(resource,faculty,date,start,end)); break;
                        case "2": system.allBookings().forEach(System.out::println); break;
                        case "3": System.out.println("Booking ID:");
                            System.out.println(system.cancel(Integer.parseInt(sc.nextLine()))?"Cancelled":"Not found"); break;
                        case "4": System.out.println(system.resources.keySet()); break;
                        case "0": return;
                        default: System.out.println("Invalid option");
                    }
                } catch(RuntimeException e) { System.out.println("Error: "+e.getMessage()); }
            }
        }
    }
}
