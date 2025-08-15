### Quick commands
- Build & test:
  ```bash
  mvn clean test
  ```
- Run packaged:
  ```bash
  mvn -q -DskipTests package
  java -jar target/minesweeper-1.0.1.jar
  ```
- Run without packaging:
  ```bash
  mvn -q -DskipTests exec:java
  ```
