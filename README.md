# Rush Hour

Kétjátékos, parancssoros kirakójáték. Az ember az **A**, a számítógép a **B**
céljárművel nyerhet. A program felülete angol nyelvű.

## Fordítás és indítás

A projekthez **JDK 21** és **Apache Maven** szükséges. A Maven a
függőségeket az első futtatáskor tölti le.

A repository gyökérkönyvtárából, ahol a `pom.xml` és a `List of level`
mappa található:

```sh
java -version
mvn -version
mvn clean install
java -jar target/Rushhour-1.0-SNAPSHOT-jar-with-dependencies.jar
```

A csomagolt JAR tartalmazza a függőségeket. A pályafájlok a JAR-on kívül
maradnak. A program a **munkakönyvtárból** keresi a `List of level`
mappát, ezért a fenti indítási parancsot a projekt gyökeréből kell kiadni.
Ha a JAR-t másik gépre másolod, vidd magaddal a `List of level` mappát is,
és olyan munkakönyvtárból indítsd a JAR-t, amelyben ez a mappa megtalálható.
Figyelj a mappanév kis- és nagybetűire.

## Játékszabályok

- Új játékban az ember kezd. Érvényes lépés után a másik játékos következik.
  A számítógép véletlenszerűen választ a mozgatható járművek, majd az adott
  jármű érvényes lépései közül. Mindkét játékos bármelyik járművet mozgathatja.
- A járművek csak a saját tengelyük mentén csúszhatnak. Nem fordulhatnak el
  és nem haladhatnak át egymáson. A közönséges járművek a táblán maradnak.
  Minden jármű legalább két mező hosszú.
- A vízszintes céljármű kijárata `LEFT` vagy `RIGHT`, a függőlegesé
  `TOP` vagy `BOTTOM`. A két céljármű iránya egymástól független.
- A céljárműnek egyetlen lépéssel, teljesen ki kell jutnia a saját
  kijáratán. Részleges kilépés érvénytelen. A kijutó jármű tulajdonosa nyer,
  függetlenül attól, ki mozgatta. Ha nincs érvényes lépés, a játék döntetlen.

## Konzolparancsok

| Parancs | Művelet |
| --- | --- |
| `move A 2` | Az A jármű elmozdítása két mezővel a saját tengelye mentén |
| `show` | A tábla és a kijáratok kiírása |
| `save proba_1` | A tábla és az aktuális kör mentése a `saves/proba_1.txt` fájlba |
| `highscore` | Az eredménytábla megjelenítése |
| `help` | A parancsok megjelenítése |
| `quit` | Kilépés |

A pozitív lépés jobbra vagy lefelé, a negatív balra vagy felfelé mutat.
A nulla érvénytelen. A járműazonosító kis- és nagybetűi különböznek.
Az érvénytelen lépések és a táblát nem módosító parancsok nem adják át a kört.

A név megadása után az 1–9. pálya választható. Korábbi játék betöltéséhez
válaszd a `0`-t, majd add meg a mentés nevét `.txt` nélkül. A mentés neve
betűket (A–Z, a–z), számokat, kötőjelet és aláhúzást tartalmazhat.
Betöltéskor a mentett kör folytatódik.

## Pálya- és mentésformátum

A program ugyanazt a szöveges formátumot használja a pályákhoz és a
mentésekhez. Példa a 9. pályából:

```text
BOARD 6 8
TURN HUMAN
VEHICLE A 2 V 3 2 true
VEHICLE B 2 V 0 5 true
VEHICLE C 2 H 1 1 false
VEHICLE D 2 H 4 5 false
EXIT A 2 TOP
EXIT B 5 BOTTOM
```

- `BOARD`: sorok és oszlopok száma, ebben a sorrendben.
- `TURN`: a soron következő játékos, `HUMAN` vagy `COMPUTER`.
- `VEHICLE`: azonosító, hossz, tájolás (`H` vagy `V`), kezdősor,
  kezdőoszlop, majd céljárműjelző (`true` vagy `false`).
- `EXIT`: a céljármű azonosítója, koordináta és irány. `LEFT` és `RIGHT`
  esetén a koordináta sor, `TOP` és `BOTTOM` esetén oszlop.
  A sor- és oszlopindexek 0-tól indulnak.

Az 1–6. pálya két vízszintes céljárművet használ. A 7. pályán A vízszintes
és B függőleges, a 8. pályán A függőleges és B vízszintes, a 9. pályán
mindkettő függőleges.

## Eredmények és naplózás

A játék a munkakönyvtárban lévő `rushhour.db` SQLite-adatbázisban tárolja
az emberi győzelmek számát játékosonként. Az eredménytábla a győzelmek száma
szerint csökkenő sorrendben jelenik meg. Azonos eredménynél a név dönt.
A Logback naplófájlja a `logs/rushhour.log` ugyanebben a munkakönyvtárban.

## Tesztelés

```sh
mvn test
mvn clean verify
mvn checkstyle:check
```

A `test` futtatja a JUnit teszteket. A `verify` a tesztek után
elkészíti a JAR-t és a JaCoCo-jelentést, amely a
`target/site/jacoco/index.html` fájlban nyitható meg.
A Checkstyle külön parancs, és a forráskód stílusát ellenőrzi.
A fájl- és adatbázistesztek ideiglenes állományokat vagy tesztobjektumokat
használnak.

## Csomagszerkezet

| Csomag | Feladat |
| --- | --- |
| `org.example` | Belépési pont, névbekérés és a játék indítása |
| `org.example.model` | Tábla, járművek, kijáratok, lépések és a kör állapota |
| `org.example.engine` | Pályák és mentések olvasása, mentések írása |
| `org.example.service` | Pályaválasztás, játékvezérlés és számítógépes lépésválasztás |
| `org.example.ui` | A tábla konzolos megjelenítése |
| `org.example.database` | SQLite és az eredménytábla |
