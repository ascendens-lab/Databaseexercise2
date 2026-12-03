# Del A

### 1.

Erik Holm förekommer två gånger, vilket gör att en förändring baserad på det namnet kommer ändra båda raderna.

### 7.
När jag kör JPAMain får jag den här loggningen från Hibernate:
select p1_0.pet_id,p1_0.owner_id,p1_0.pet_name,p1_0.species from pet p1_0

JDBC använder SQL-frågan, select * from pet, för att hämta samma information.

Hibernate skapar ett alias för tabellen som den använder tillsammans med kolumnnamnen för att hämta
data, medan JDBC använder tabellnamnet och *.



