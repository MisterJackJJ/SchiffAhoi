# SchiffAhoi

Schiffe versenken in Java — als Programmierübung von Grund auf umgesetzt.

## Spielidee

Du spielst gegen den Computer auf einem 10x10-Spielfeld (Koordinaten A1–J10).
Beide Flotten werden zufällig platziert:

- 1x Schlachtschiff (5 Felder)
- 1x Kreuzer (4 Felder)
- 2x Zerstörer (3 Felder)
- 3x U-Boot (2 Felder)

Wer zuerst alle gegnerischen Schiffe versenkt, gewinnt.

## Spielen

Voraussetzung: JDK 8+ und Maven.

```bash
mvn compile exec:java -Dexec.mainClass="de.schiffahoi.Main"
```

Oder ganz ohne Maven:

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out de.schiffahoi.Main
```

## Tests

```bash
mvn test
```

## Aufbau

- model — Koordinate, Spielfeld, Schiff und Schusslogik (unabhängig von der UI)
- game — Spielschleife gegen den Computer
- ui — Konsolen-Ein- und -Ausgabe
