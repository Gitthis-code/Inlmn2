1. owner_phone då telefon numret är sparat på flera platser så måste man uppdatera datan i flera kolumner annars blir det fel 


2. CREATE använder vi för att skapa databasen och tabellerna INSERT INTO för att placera all information i tabellerna. Sedan kan man använda SELECT * FROM för att verifiera att vår data är korrekt. Vi kan även använda SELSECT * FROM ___ WHERE då vi bara vill se en av kolumnerna i våra tabeller. Om det har blivit något fel använder vi UPDATE, DELETE eller ALTER TABLE beroende på vad som behöver korrigeras.


5.
FOREIGN KEY FAIL

Cannot add or update a Child row: foreig key constraint fails. Det händer för att vi försöker att ge en referens som inte existerar i owner tabellen.

CHECK FAIL

Check constraint 'visit_chk_1' is violated. Händer för att -250 inte är mer eller lika som 0 vilket är värdena vi placerade på CHECK.

7.
Jdbc = select * from pet where pet_name = name;

JPA = select 
p1_0.pet_id,
p1_0.owner_id,
p1_0.pet_name,
p1_0.species
from
pet p1_0

jpa definerar all fälten som den ska skicka med för att den är skapad av en class med de parametrarna. Jdbc kan använda * för att ta emot all fälten istället. 

