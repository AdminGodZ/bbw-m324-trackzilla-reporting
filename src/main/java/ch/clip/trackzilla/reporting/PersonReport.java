package ch.clip.trackzilla.reporting;

import ch.clip.trackzilla.common.PersonDto;

import java.util.List;
import java.util.stream.Collectors;

/** Erstellt einen einfachen Text-Report aus PersonDto-Objekten der Library trackzilla-common. */
public final class PersonReport {

    private PersonReport() {
    }

    public static String line(PersonDto person) {
        return "#%d %-16s %s".formatted(person.id(), person.fullName(), person.role());
    }

    public static String report(List<PersonDto> persons) {
        return persons.stream().map(PersonReport::line).collect(Collectors.joining("\n"));
    }
}
