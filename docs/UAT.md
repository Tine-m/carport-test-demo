# Manuel User Acceptance Test – Eksempel

## Acceptkriterier
| ID       | Kriterium |
|----------|---|
| US-1-AK1 | Bredde 240–600 i trin af 30 cm |
| US-1-AK2 | Længde 240–780 i trin af 30 cm |
| US-1-AK3 | Bekræftelse med valgte mål |
| US-1-AK4 | Redskabsrum inden for carportens mål, højde mindst 240 cm |
| US-1-AK5 | Manglende mål giver fejl ved feltet; øvrige valg bevares |
| US-2-AK4 | Spærlængde svarer til bredde |
| US-2-AK6 | Stolpelængde svarer til højde + 90 cm |

## Testresultater
Dato: ______  Tester: ______  Kundegodkendelse: ______
Forudsætning for hver case: Main kører, PostgreSQL er startet, åbn http://localhost:7070 Alle mål i cm.

| Test-ID | AK            | Handling/testdata | Forventet resultat | Faktisk resultat | Status |
|---|---------------|---|---|---|---|
| UAT-01 | US-1-AK1      | Åbn bredde-listen | Præcis 13 valg, 240 til 600, trin 30 (udover tomt valg) | | Ikke udført |
| UAT-02 | US-1-AK2      | Åbn længde-listen | Præcis 19 valg, 240 til 780, trin 30 (udover tomt valg) | | Ikke udført |
| UAT-03 | US-1-AK3      | Vælg 240, 240, 240; send | Forespørgsel sendt, alle tre mål vises korrekt | | Ikke udført |
| UAT-04 | US-1-AK3      | Vælg 600, 780, 270; send | Forespørgsel sendt, alle tre mål vises korrekt | | Ikke udført |
| UAT-05 | US-1-AK5      | Vælg bredde 420 og højde 240; lad længde stå tom; send | Fejl ved længdefelt, øvrige valg bevares, ingen bekræftelse | | Ikke udført |
| UAT-06 | US-1-AK5      | Vælg bredde 420 og længde 480; lad højde stå tom; send | Fejl ved højdefelt, øvrige valg bevares, ingen bekræftelse | | Ikke udført |
| UAT-07 | US-2-AK4, AK6 | Send 600, 780, 270; læs demo-udsnit | Spærlængde 600, stolpelængde 360 | | Ikke udført |

