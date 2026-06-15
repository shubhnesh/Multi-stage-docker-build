import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    private static final String MESSAGE = "Hello, Docker!";

    public static void main(String[] args) {

        GreetingService greetingService = new GreetingService();

        String output = greetingService.generateMessage();

        System.out.println(output);
    }

    public static String getMessage(){
    	return MESSAGE;
    }
}


class GreetingService {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    public String generateMessage() {

        LocalDateTime currentTime = LocalDateTime.now();

        return String.format(
                "%s Current time: %s",
                Main.getMessage(),
                currentTime.format(FORMATTER)
        );
    }
}
