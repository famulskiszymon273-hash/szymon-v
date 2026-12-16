# Magic Swords (Fabric mod, Minecraft 26.1.2)

Trzy miecze dostępne w zakładce **Combat** ekwipunku trybu Creative:

| Miecz | Efekt |
|---|---|
| Miecz Pioruna | co 10 s trafienie przeciwnika wywołuje uderzenie pioruna |
| Miecz TNT | co 40 s trafienie przeciwnika tworzy 10 podpalonych TNT obok niego |
| Miecz Teleportacji | co 30 s trafienie przeciwnika teleportuje cię tuż za niego |

Odliczanie (cooldown) liczone jest osobno dla każdego gracza i każdego miecza.

## Przepisy (crafting)

- **Miecz Pioruna**: 3× pręt piorunochronu, trident, 3× sztabka złota
- **Miecz TNT**: 5× TNT, miecz żelazny, 2× pręt blaze
- **Miecz Teleportacji**: netherytowy sztab, 2× miecz diamentowy, 4× blok miedzi

## Budowanie na GitHub

1. Wrzuć całą zawartość tego zip-a jako repo (lub rozpakuj do istniejącego repo).
2. Workflow `.github/workflows/build.yml` uruchomi się automatycznie przy pushu i
   zbuduje `.jar` (Gradle + JDK 25 są instalowane w akcji — nie trzeba niczego
   doinstalowywać lokalnie).
3. Gotowy plik `.jar` znajdziesz w zakładce **Actions** → wybrany przebieg →
   **Artifacts** → `magicswords-jar`.

Lokalnie (jeśli masz zainstalowany Gradle i JDK 25):

```
gradle build
```

Plik wynikowy pojawi się w `build/libs/magicswords-1.0.0.jar`.

## Uwaga dot. wersji 26.1.2

Minecraft 26.1.2 jest bardzo świeżą, nieobfuskowaną wersją działającą na
oficjalnych mapowaniach Mojanga (nie Yarn). Projekt jest skonfigurowany zgodnie
z oficjalnym przewodnikiem portowania Fabric na 26.1
(https://docs.fabricmc.net/develop/porting/), ale ze względu na to, jak nowa
jest ta wersja, pojedyncze nazwy klas/metod w Fabric API mogły się jeszcze
zmienić. Jeśli build w Actions się wysypie na konkretnej linii, to niemal
zawsze drobna zmiana nazwy – GitHub pokaże dokładnie, w którym miejscu.
