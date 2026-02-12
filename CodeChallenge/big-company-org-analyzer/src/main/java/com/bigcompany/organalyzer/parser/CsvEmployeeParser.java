import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.bigcompany.organalyzer.model.Employee;

public class CsvEmployeeParser {

    private String filePath;

    public CsvEmployeeParser(String filePath) {
        this.filePath = filePath;
    }

    public List<Employee> parse() {
        List<Employee> employees = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Skip the header
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length < 5) continue; // Skip if not enough data
                
                int id = Integer.parseInt(values[0].trim());
                String firstName = values[1].trim();
                String lastName = values[2].trim();
                double salary = Double.parseDouble(values[3].trim());
                Integer managerId = values[4].isEmpty() ? null : Integer.parseInt(values[4].trim());

                Employee employee = new Employee(id, firstName, lastName, salary, managerId);
                employees.add(employee);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return employees;
    }
}