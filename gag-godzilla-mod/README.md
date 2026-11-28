# GAG – Godzilla (2019) für Minecraft 1.21.11 (Fabric)

Riesiger Godzilla im Stil von *Godzilla: King of the Monsters* (2019): ca. 70 Blöcke hoch,
detailliertes Modell mit Rückenplatten, Zähnen und Krallen, Gebrüll, Atemstrahl und mehr.

## Bauen
1. JDK 21 installieren.
2. Im Projektordner: `./gradlew build` (Windows: `gradlew.bat build`)
3. Die Mod liegt danach in `build/libs/gag-1.0.0.jar` (nicht die `-sources.jar`).
4. Mit **Fabric Loader 0.20.1+** und **Fabric API 0.141.6+1.21.11** in den `mods`-Ordner.
Zum Testen direkt: `./gradlew runClient`

## Befehle
| Befehl | Wirkung |
|---|---|
| `/godzilla spawn` | Godzilla 80 Blöcke vor dir, mit Warnung + Alarm |
| `/godzilla arrive` | Godzilla steigt in ~90-150 Blöcken Entfernung aus dem Meer (Warnung + Alarm) |
| `/godzilla alert` | Nur die Warnung "WARNING TO ALL CITIZENS – GODZILLA HAS ARRIVED" |
| `/godzilla ability <roar\|atomic_breath\|tail_whip\|claw\|bite\|stomp>` | Nächster Godzilla setzt die Fähigkeit sofort ein |
| `/godzilla destruction <true\|false>` | Blockzerstörung an/aus |
| `/godzilla random <true\|false>` | Zufälliges Auftauchen aus dem Meer an/aus (ca. alle 25 Min.) |
| `/godzilla remove` | Alle Godzillas entfernen |
| `/summon gag:godzilla` | Normales Spawnen (ohne Alarm) |

Hinweis: Die Befehle sind nicht auf OPs beschränkt. Für Server bitte selbst absichern.

## Fähigkeiten
- **Atomstrahl**: Rückenplatten leuchten blau, Aufladen, dann blauer Strahl mit Einschlag-Explosionen
- **Gebrüll** mit Schockwelle, **Schwanzschlag** (Drehung), **Krallenhieb**, **Biss**, **Stampfer**
- Schritte mit Bodenerschütterung, zertrampelt Mobs, zerstört Blöcke beim Laufen
- Watet durch Wasser, taucht aus dem Meer auf

## Anpassen
- Größe: `Godzilla.SCALE` (max. 16) in `entity/Godzilla.java`
- Lebenspunkte/Tempo: `createAttributes()` in derselben Datei
- Sounds: eigene `.ogg` (Mono!) in `assets/gag/sounds/godzilla/` mit gleichem Namen ersetzen.
  Die mitgelieferten Sounds sind selbst synthetisiert (Platzhalter).
- Texturen: `assets/gag/textures/entity/godzilla.png` (normal) und `godzilla_charged.png` (Strahl)
- `tools/` enthält die Skripte, die Modell, Texturen und Sounds erzeugt haben.
