import java.nio.file.*;

public class Prettifier {

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("-h")) {
            printUsage();
            return;
        }

        boolean colorEnabled = false;

        if (args.length == 4 && "--color".equals(args[3])) {
            colorEnabled = true;
        } else if (args.length != 3) {
            printUsage();
            return;
        }

//        if (args.length != 3) {
//            printUsage();
//            return;
//        }
//
        Path input = Paths.get(args[0]);
        Path output = Paths.get(args[1]);
        Path lookup = Paths.get(args[2]);

        if (!Files.exists(input)) {
            System.out.println("Input not found");
            return;
        }

        if (!Files.exists(lookup)) {
            System.out.println("Airport lookup not found");
            return;
        }

        AirportLookup airportLookup;
        try {
            airportLookup = new AirportLookup(lookup);
        } catch (LookupMalformedException e) {
            System.out.println("Airport lookup malformed");
            return;
        } catch (Exception e) {
            System.out.println("Airport lookup malformed");
            return;
        }

        try {
            String content = Files.readString(input);
            String result = ItineraryProcessor.process(content, airportLookup);
            Files.writeString(output, result);

            if (colorEnabled) {
                System.out.println(ColorFormatter.colorize(result));
            }
        // Per specification: do not create or overwrite output on error
        } catch (Exception e) {
        }
    }

    private static void printUsage() {
        System.out.println("itinerary usage:");
        System.out.println("$ java Prettifier.java ./input.txt ./output.txt ./airport-lookup.csv");
    }
}
