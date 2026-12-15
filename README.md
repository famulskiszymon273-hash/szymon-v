# Trzy Miecze (Fabric, Minecraft 26.1.2)

## Budowanie .jar
Potrzebujesz JDK 25 (np. Temurin 25) i internetu.

    ./gradlew build        (Windows: gradlew.bat build)

Gotowy plik: `build/libs/swordsmod-1.0.0.jar` (NIE bierz pliku `-sources`).
Wrzuć go do `mods/` razem z Fabric Loader 0.20.1+ i Fabric API (26.1.2).

Test w grze bez instalowania: `./gradlew runClient`

## Miecze
- Miecz Gromu: uderz gracza -> piorun (odnowienie 40 s)
- Miecz Żniwiarza: Ostrość II, każde zabójstwo +1 Ostrość
- Miecz Detonatora: uderz gracza -> 10 TNT obok niego (odnowienie 2 min)

Miecz Żniwiarza z karty kreatywnej nie ma Ostrości II. Dostaniesz go komendą:
    /give @s swordsmod:reaper_sword[enchantments={sharpness:2}]

## Bez instalowania Javy (GitHub)
1. Załóż darmowe repozytorium na github.com i wrzuć do niego CAŁĄ zawartość folderu (razem z ukrytym `.github`).
2. Wejdź w zakładkę Actions, poczekaj aż build się zakończy (kilka minut).
3. Kliknij ostatni przebieg i pobierz `swordsmod-jar` -> w środku jest gotowy .jar.
