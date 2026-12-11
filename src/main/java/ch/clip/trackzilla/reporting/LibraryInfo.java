package ch.clip.trackzilla.reporting;

import ch.clip.trackzilla.common.PersonDto;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Liest die Version der Library aus META-INF/maven/.../pom.properties im JAR. */
final class LibraryInfo {

    private LibraryInfo() {
    }

    static String version() {
        try (InputStream in = PersonDto.class.getResourceAsStream(
                "/META-INF/maven/ch.clip/trackzilla-common/pom.properties")) {
            if (in == null) {
                return "unbekannt";
            }
            Properties props = new Properties();
            props.load(in);
            return props.getProperty("version", "unbekannt");
        } catch (IOException e) {
            return "unbekannt";
        }
    }
}
