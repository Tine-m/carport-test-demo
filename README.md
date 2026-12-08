# Fog carport – testdemo 

### US-1 – Opret forespørgsel på carport

**User story:**  
Som kunde vil jeg kunne sende en forespørgsel med mine ønskede
carportmål, så jeg kan få et tilbud på en carport.

#### Acceptkriterier

- **AK1:** **Givet** at jeg er på "Bestil carport",
  **når** jeg åbner listen med bredde,
  **så** kan jeg kun vælge mellem 240 og 600 cm i trin af 30 cm.

- **AK2:** **Givet** at jeg er på "Bestil carport",
  **når** jeg åbner listen med længde,
  **så** kan jeg kun vælge mellem 240 og 780 cm i trin af 30 cm.

- **AK3:** **Givet** at jeg har valgt gyldige værdier
  for bredde, længde og højde,
  **når** jeg sender forespørgslen,
  **så** oprettes forespørgslen med de valgte mål,
  og jeg får vist en bekræftelse med disse mål.

- **AK4:** **Givet** at jeg mangler at vælge et mål,
  **når** jeg sender forespørgsel,
  **så** ser jeg en fejlbesked ved feltet,
  og det, jeg har valgt, står der stadig.

---

### US-2 – Beregning af materialedimensioner

**User story:**  
Som sælger vil jeg have beregnet længden på stolper og spær
ud fra kundens carportmål, så jeg ikke selv skal beregne
disse materialedimensioner.

#### Acceptkriterier

- **AK1:** **Givet** en forespørgsel med en gyldig carportbredde,
  **når** materialedimensionerne beregnes,
  **så** svarer spærenes længde til carportens bredde.

- **AK2:** **Givet** en forespørgsel med en gyldig carporthøjde,
  **når** materialedimensionerne beregnes,
  **så** svarer stolpernes længde til carportens højde
  plus 90 cm.
---

## Start i IntelliJ
1. Åbn mappen som Maven-projekt, vælg JDK 21 og importér Maven-afhængigheder.
2. Kør `docker compose up -d --wait` i projektmappen. PostgreSQL er lokal på port 15432. SQL-scriptet opretter public og test ved første initialisering.
3. Kør `app.Main` (eller `mvn exec:java` efter `mvn compile`). Åbn http://localhost:7070.
4. Kør `mvn test` (unit tests, ingen database nødvendig). Kør `mvn verify` (unit + integration, kræver PostgreSQL). I IntelliJ kan begge testklasser og OrderMapperIT køres direkte.
5. Stop Main og kør `docker compose down` efter demoen. `docker compose down -v` sletter den lokale demodatabase; brug kun hvis du vil starte forfra.

Kun lokale demo-loginoplysninger er hardkodet. Brug ikke disse i produktion. Testen nulstiller test.orders før hver test.

## Demonstrationsrækkefølge
- 0–5 min: Vis US-1 og US-5 samt docs/UAT.md. Forklar forskellen mellem testtyper.
- 5–15 min: Åbn CarportValidator og CarportValidatorTest. Vis @CsvSource og forventede resultater. Kør uden database. Fjern midlertidigt `width % 30 == 0` og se testen fejle; gendan koden.
- 15–25 min: Start PostgreSQL. Vis Main, ConnectionPool, OrderMapper og OrderMapperIT. Sammenlign currentSchema=public og test. Vis @BeforeEach (TRUNCATE + INSERT), @AfterEach og tests. Forklar at CHECK-constraints er en bevidst ekstra beskyttelse i demoen, ikke et dokumenteret krav om databasevalidering. Vis SQLState 23514.
- 25–35 min: Vis OrderService.calculatePostLengthBefore og integrationstesten. Sammenlign med calculatePostLength og CarportCalculatorTest. Beregningslogikken kan nu testes uden database, men service-metoden som helhed kræver stadig mapper/database. Begge versioner findes side om side kun til demonstration.
- 35–42 min: Start Main, udfør UAT-eksempler i browseren. Registrer faktiske resultater. Diskutér den bevidste afvigelse ved fejlbesked.
- 42–45 min: Vis dokumentationstabellen nedenfor. Diskutér hvorfor grønne tests ikke alene betyder at story er accepteret.

## Dokumentationseksempel
| Klasse | Metode | Type | Dækning af cases |
|---|---|---|---|
| CarportValidator | isValidWidth, isValidLength | Unit | Gyldige, ugyldige, grænser, trin |
| CarportCalculator | calculatePostLength, calculateRafterLength | Unit | Kendte mål og forventede længder |
| OrderMapper | insertOrder | Integration | Lagring, min/max, CHECK-afvisning |
| OrderMapper | getOrderById | Integration | Kendt og ukendt ID |
| OrderService | calculatePostLengthBefore, calculatePostLength | Integration | Samme resultat med kendte data |

## Afgrænsninger
Kun bredde, længde og højde samt to simple materialelængder. Ingen bruger, redskabsrum, pris, fuld stykliste eller autorisation. Højde > 0 er en demoregel, ikke en fastlagt Fog-regel. US-5 vises som et mærket demo-udsnit på bekræftelsessiden, ikke som den rigtige sælgerfunktion. US-1-AK5 kræver feltvis fejlbesked; demoen har bevidst kun fælles fejlbesked, så en UAT kan afsløre forskellen. Ingen påstand om at hele stories er opfyldt. Koden er ikke kørt med Maven/PostgreSQL i genereringsmiljøet.
