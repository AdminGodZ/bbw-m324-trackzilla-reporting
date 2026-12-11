package ch.clip.trackzilla.reporting;

import ch.clip.trackzilla.common.PersonDto;

import java.util.List;

public class ReportingApp {

    public static void main(String[] args) {
        List<PersonDto> persons = List.of(
                new PersonDto(1, "Mary", "Richards", "SW-Engineer"),
                new PersonDto(2, "Toya", "Stewart", "UX-Engineer"));

        System.out.println("TrackZilla-Report (trackzilla-common " + libraryVersion() + ")");
        System.out.println(PersonReport.report(persons));
        System.out.println(persons.get(0));
    }

    /** Version aus dem Manifest/POM der geladenen Library. */
    static String libraryVersion() {
        Package p = PersonDto.class.getPackage();
        String v = p == null ? null : p.getImplementationVersion();
        return v != null ? v : LibraryInfo.version();
    }
}
