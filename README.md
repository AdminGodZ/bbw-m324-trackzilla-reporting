# bbw-m324-trackzilla-reporting

Separates Maven-Projekt aus **M324, Lernaufgabe 14.3 (Aufgabe 07)**. Es konsumiert die Library
[`ch.clip:trackzilla-common`](https://github.com/AdminGodZ/bbw-m324-trackzilla/packages) aus **GitHub Packages**,
nicht aus dem Reactor des Hauptprojekts [bbw-m324-trackzilla](https://github.com/AdminGodZ/bbw-m324-trackzilla).

## Voraussetzungen

- Java 17
- Ein GitHub Personal Access Token (classic) mit `read:packages` in `~/.m2/settings.xml`.
  GitHub Packages verlangt auch beim Lesen öffentlicher Maven-Packages eine Anmeldung.
  Die `<id>` muss mit der `<repository>`-id in der `pom.xml` übereinstimmen:

```xml
<settings>
  <servers>
    <server>
      <id>github</id>
      <username>dein-github-user</username>
      <password>dein-token-mit-read-packages</password>
    </server>
  </servers>
</settings>
```

## Bauen und starten

```bash
./mvnw -U clean package   # lädt trackzilla-common aus GitHub Packages ("Downloading from github")
./mvnw -q exec:java       # gibt einen kleinen Personen-Report mit PersonDto aus
```

Die Version der Library steht im Property `trackzilla-common.version` der `pom.xml`
(aktuell **1.0.1**, Patch-Release aus Aufgabe 09).

> **Hinweis zu `-U`:** Wurde eine Version angefragt, bevor sie veröffentlicht war, merkt sich Maven den
> Fehlschlag (`*.lastUpdated` im lokalen Repository) und fragt nicht erneut nach. `-U` erzwingt die erneute
> Auflösung.

Dokumentation: [Aufgabe 07](https://github.com/AdminGodZ/bbw-m324-trackzilla/blob/main/docs/Aufgabe-07.md),
[Aufgabe 09](https://github.com/AdminGodZ/bbw-m324-trackzilla/blob/main/docs/Aufgabe-09.md)
