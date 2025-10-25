package practice;


import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CSVReader {

    public ArrayList<Student> csvReader() {
        String csvFile = "C:\\Users\\HP\\IdeaProjects\\java8practice\\src\\main\\java\\practice\\student.csv";
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                // Skip header
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                // Split by comma
                String[] parts = line.split(",", -1);
                if (parts.length < 5) continue; // skip invalid lines

                // Create and populate Student object
                Student s = new Student();
                s.setStu_id(Integer.parseInt(parts[0].trim()));
                s.setName(parts[1].trim());
                s.setAge(Integer.parseInt(parts[2].trim()));
                s.setAddress(parts[3].trim());
                s.setIsEligible(Boolean.parseBoolean(parts[4].trim()));

                // Add to list
                students.add(s);
            }

        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
        }
        return students;
    }

}
