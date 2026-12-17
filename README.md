# Campus Events API

## 1. Descripció del projecte
**Campus Events API** és un projecte backend desenvolupat amb **Spring Boot 3.4.3** i **Java 21**, amb base de dades en memòria **H2** i **Lombok**. 

Fins ara s'ha implementat la base del domini i dels DTOs:
* Els enums `EventStatus` i `RegistrationStatus`.
* Les entitats JPA `Event`, `Participant` i `Registration` amb les seves relacions i restriccions.
* Els DTOs de petició, actualització i resposta per a `event`, `participant` i `registration` amb validacions.

## 2. Com compilar i executar l'aplicació
1. Comprova que el projecte utilitza **Java 21** (`ms-21` / OpenJDK 21) i una versió de Lombok compatible.
2. Compila el projecte des de la terminal dins la carpeta del projecte:
   ```bash
   ./mvnw clean compile
