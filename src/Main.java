import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<UserCreation> userList = new ArrayList<>(); //THIS IS ONLY TEMPORARY.
        EventLogger logger = EventLogger.getInstance();
        logger.log("---System starter---");
        boolean running = true;
        while (running) {
            boolean notLoggedIn = false;
            while (!notLoggedIn) {

            }
        }

        Event event1 = EventFactory.createEvent("workshop","Sådan laver du en banan","","","");
        Event event2 = EventFactory.createEvent("koncert");
        Event event3 = EventFactory.createEvent("konference");

        logger.log("---Events oprettet med factory---");

        System.out.println(event1.getDetails());
        System.out.println(event2.getDetails());
        System.out.println(event3.getDetails());

    }
        public static void methodMenu(){
        }


}





