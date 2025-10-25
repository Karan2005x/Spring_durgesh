package teststream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountryStateCityExample {
    public static void main(String[] args) {
        // List to hold countries

        List<Map<String, Map<String, List<String>>>> countries = new ArrayList<>();

        // Country: India
        Map<String, Map<String, List<String>>> india = new HashMap<>();

        Map<String, List<String>> indiaStates = new HashMap<>();

        indiaStates.put("Maharashtra", Arrays.asList("Mumbai", "Pune", "Nagpur"));
        indiaStates.put("Karnataka", Arrays.asList("Bengaluru", "Mysuru", "Mangaluru"));
        indiaStates.put("Gujarat", Arrays.asList("Ahmedabad", "Surat", "Vadodara"));

        india.put("India", indiaStates);
        countries.add(india);

        // Country: USA
        Map<String, Map<String, List<String>>> usa = new HashMap<>();

        Map<String, List<String>> usaStates = new HashMap<>();
        usaStates.put("California", Arrays.asList("Los Angeles", "San Francisco", "San Diego"));
        usaStates.put("Texas", Arrays.asList("Houston", "Austin", "Dallas"));
        usaStates.put("New York", Arrays.asList("New York City", "Buffalo", "Rochester"));

        usa.put("USA", usaStates);
        countries.add(usa);

        // Print all countries
/*        for (Map<String, Map<String, List<String>>> country : countries) {
            for (String countryName : country.keySet()) {
                System.out.println("Country: " + countryName);
                Map<String, List<String>> states = country.get(countryName);
                for (String state : states.keySet()) {
                    System.out.println("  State: " + state);
                    List<String> cities = states.get(state);
                    for (String city : cities) {
                        System.out.println("    City: " + city);
                    }
                }
            }
        }*/

        countries.stream().filter(countries2 ->countries2.keySet().contains("India"))
                .collect(Collectors.toList()).forEach(System.out::println);
    }
}
