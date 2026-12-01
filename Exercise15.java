import java.time.LocalDateTime;import java.time.format.DateTimeFormatter;
public class Exercise15 {
 public static void main(String[] args) {
  LocalDateTime now=LocalDateTime.now();
  System.out.println("Current Date and Time :");
  System.out.println(now.format(DateTimeFormatter.ofPattern("MMMM d, yyyy")));
  System.out.println(now.format(DateTimeFormatter.ofPattern("h:mm a")).toLowerCase());
 }
}
