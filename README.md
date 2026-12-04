1. owner_phone då djuren kan byta ägare så kan man råka sätta det nya telefon numret på alla djuren även om det finns djur kvar i systemet som tillhör den gamla ägaren.


2. CREATE använder vi för att skapa databasen och tabellerna INSERT INTO för att placera all information i tabellerna. Sedan kan man använda SELECT * FROM för att verifiera att vår data är korrekt. Vi kan även använda SELSECT * FROM ___ WHERE då vi bara vill se en av kolumnerna i våra tabeller. Om det har blivit något fel använder vi UPDATE, DELETE eller ALTER TABLE beroende på vad som behöver korrigeras.


5.
FOREIGN KEY FAIL

Cannot add or update a Child row: foreig key constraint fails. Det händer för att vi försöker att ge en referens som inte existerar i owner tabellen.

CHECK FAIL

Check constraint 'visit_chk_1' is violated. Händer för att -250 inte är mer eller lika som 0 vilket är värdena vi placerade på CHECK.