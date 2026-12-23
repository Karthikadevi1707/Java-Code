import java.time.*;
import java.time.format.DateTimeFormatter;
public class DateTime {

	public static void main(String[] args) {
//		LocalDate t=LocalDate.now();
//		LocalDate t1=LocalDate.of(2026, 12, 30);
//        System.out.println(t1);
//        System.out.println(t1.getDayOfMonth());
//        System.out.println(t1.getYear());
//        System.out.println(t1.getMonth());
//        System.out.println(t1.plusDays(5));
//        System.out.println(t1.isBefore(t));
//        System.out.println(t1.isAfter(t));
//        System.out.println(t1.isEqual(t));
        
//        LocalTime t=LocalTime.now();
//        System.out.println(t);
        
//        LocalTime t1=LocalTime.now(ZoneId.of("Asia/Kolkata"));
//        System.out.println(t1);
		
//		LocalTime t=LocalTime.of(10,45);
//        System.out.println(t);
        
//		LocalDateTime t=LocalDateTime.now();
//		System.out.println(t);
//		System.out.println(t.toLocalDate());
//		System.out.println(t.toLocalTime());
//		
//		LocalDateTime t1=LocalDateTime.of(2025, 1,23,10,45,56);
//		System.out.println(t1.isBefore(t));
		
//		LocalDateTime t=LocalDateTime.of(2026, 12,23,23,45);
//		System.out.println(t.format(DateTimeFormatter.ofPattern("EEEEE dd-MM-yy")));
		
//		LocalDateTime t=LocalDateTime.of(2026, 12,23,23,45);
//		System.out.println(t.format(DateTimeFormatter.ofPattern("E dd-MM-yy")));
		
		LocalDateTime t=LocalDateTime.of(2026, 12,23,23,45);
		System.out.println(t.format(DateTimeFormatter.ofPattern("hh:mm a")));
           
	}
}