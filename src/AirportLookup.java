import java.nio.file.*;
import java.util.*;

public class AirportLookup {

    private final Map<String, Airport> iataMap = new HashMap<>();
    private final Map<String, Airport> icaoMap = new HashMap<>();

    public AirportLookup(Path csvPath) throws Exception {
        List<String> lines = Files.readAllLines(csvPath);
        if (lines.isEmpty()) throw new LookupMalformedException();

        String[] headers = lines.get(0).split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
        Map<String, Integer> index = new HashMap<>();

        for (int i = 0; i < headers.length; i++) {
            index.put(headers[i].trim(), i);
        }

        String[] required = {
            "name", "iso_country", "municipality",
            "icao_code", "iata_code", "coordinates"
        };

        for (String r : required) {
            if (!index.containsKey(r)) throw new LookupMalformedException();
        }

        for (int i = 1; i < lines.size(); i++) {
            String[] cols = lines.get(i).split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

            if (cols.length < headers.length) {
                throw new LookupMalformedException();
            }

            for (String r : required) {
                int idx = index.get(r);
                if (cols[idx].isBlank()) {
                    throw new LookupMalformedException();
                }
            }

            Airport airport = new Airport(
                cols[index.get("name")],
                cols[index.get("municipality")],
                cols[index.get("iata_code")],
                cols[index.get("icao_code")]
            );

            iataMap.put(airport.iata, airport);
            icaoMap.put(airport.icao, airport);
        }
    }

    public Airport byIATA(String code) {
        return iataMap.get(code);
    }

    public Airport byICAO(String code) {
        return icaoMap.get(code);
    }
}
