package ch.clip.trackzilla.reporting;

import ch.clip.trackzilla.common.PersonDto;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonReportTest {

    @Test
    void gibtPersonDtoAusDerLibraryAus() {
        PersonDto mary = new PersonDto(1, "Mary", "Richards", "SW-Engineer");

        System.out.println("PersonDto aus trackzilla-common " + LibraryInfo.version() + ": " + mary);

        assertEquals("Mary Richards", mary.fullName());
        assertEquals("#1 Mary Richards    SW-Engineer", PersonReport.line(mary));
    }

    @Test
    void reportEnthaeltEineZeileProPerson() {
        String report = PersonReport.report(List.of(
                new PersonDto(1, "Mary", "Richards", "SW-Engineer"),
                new PersonDto(2, "Toya", "Stewart", "UX-Engineer")));

        assertEquals(2, report.lines().count());
    }
}
