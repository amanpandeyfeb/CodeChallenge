import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CsvEmployeeParserTest {

    private CsvEmployeeParser csvEmployeeParser;

    @BeforeEach
    void setUp() {
        csvEmployeeParser = new CsvEmployeeParser();
    }

    @Test
    void testParseValidCsv() throws IOException {
        List<Employee> employees = csvEmployeeParser.parse(new File("src/main/resources/employees.csv"));
        assertEquals(5, employees.size());
        assertEquals("Joe", employees.get(0).getFirstName());
        assertEquals(60000, employees.get(0).getSalary());
        assertNull(employees.get(0).getManagerId());
    }

    @Test
    void testParseEmptyCsv() throws IOException {
        List<Employee> employees = csvEmployeeParser.parse(new File("src/main/resources/empty.csv"));
        assertTrue(employees.isEmpty());
    }

    @Test
    void testParseInvalidCsv() {
        assertThrows(IOException.class, () -> {
            csvEmployeeParser.parse(new File("src/main/resources/invalid.csv"));
        });
    }
}