# Conception d'une API Java pour la gestion de l'accès à différents SGBD

Cette bibliothèque permet de gérer facilement les connexions et les opérations avec différents types de bases de données (MySQL, PostgreSQL et SQL Server) dans vos projets Java.


## Structure du Projet

```
API/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── ma/
    │   │       └── ensa/
    │   │           ├── db/
    │   │           │   ├── DataBaseManager.java
    │   │           │   ├── MySQLDataBase.java
    │   │           │   ├── PostgreSQLDataBase.java
    |   |           |   ├── DBException.java
    │   │           │   └── SQLServerDataBase.java
    │   │           ├── util/
    │   │           │   └── DBConfigLoader.java
    │   │           └── Main.java
    │   └── resources/
    │       └── db.properties
    └── test/
        ├── java/
        │   ├── MySQLTest.java
        │   ├── PostgreSQLTest.java
        │   └──  SQLServerTest.java
        └── resources/
            └── users.csv
```

### Prérequis techniques
- Java 21 ou supérieur
- Drivers JDBC appropriés (inclus dans le JAR)

### Bases de données
- MySQL Server (version 8.0 ou supérieure)
- PostgreSQL (version 12 ou supérieure)
- SQL Server (version 2019 ou supérieure)

### Configuration des bases de données
- MySQL doit être accessible sur le port 3306 (port par défaut)
- PostgreSQL doit être accessible sur le port 5432 (port par défaut)
- SQL Server doit être accessible sur le port 1433 (port par défaut)

## Installation

1. Ajoutez les dépendances suivantes dans votre fichier `pom.xml`  :

```xml
<!-- dependency de MySQL -->
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.33</version>
</dependency>

<!-- dependency de PostgreSQL -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <version>42.7.3</version>
</dependency>

<!-- SQL Server -->
<dependency>
    <groupId>com.microsoft.sqlserver</groupId>
    <artifactId>mssql-jdbc</artifactId>
    <version>12.4.2.jre11</version>
</dependency>
```

2. Créez un fichier `db.properties` dans le dossier `src/main/resources` :

```properties
# MySQL
mysql.url=jdbc:mysql://localhost:3306/database_name
mysql.user=your_username
mysql.password=your_password

# PostgreSQL
postgresql.url=jdbc:postgresql://localhost:5432/database_name
postgresql.user=your_username
postgresql.password=your_password

# SQL Server
sqlserver.url=jdbc:sqlserver://localhost:1433;databaseName=database_name;encrypt=true;trustServerCertificate=true
sqlserver.user=your_username
sqlserver.password=your_password
```

## Build du projet

Pour créer un JAR exécutable avec toutes les dépendances incluses, suivez ces étapes :

1. Assurez-vous d'avoir Maven installé sur votre système
2. Ouvrez un terminal dans le dossier racine du projet
3. Exécutez la commande suivante :

```bash
mvn clean package
```

Le JAR sera créé dans le dossier `target` avec le nom `API-1.0-SNAPSHOT-jar-with-dependencies.jar`

### Utilisation du JAR

Pour utiliser le JAR dans un autre projet :

1. Copiez le fichier JAR généré dans le dossier de votre choix
2. Ajoutez-le comme dépendance dans votre projet :

```xml
<dependency>
    <groupId>org.example</groupId>
    <artifactId>API</artifactId>
    <version>1.0-SNAPSHOT</version>
    <scope>system</scope>
    <systemPath>${project.basedir}/lib/API-1.0-SNAPSHOT-jar-with-dependencies.jar</systemPath>
</dependency>
```
Ou ajoutez-le au classpath lors de l'exécution :

```bash
java -cp API-1.0-SNAPSHOT-jar-with-dependencies.jar:. VotreClasse
```

## Bonnes pratiques

1. **Toujours fermer les connexions** : Utilisez un bloc try-finally pour vous assurer que la connexion est fermée.

2. **Configuration externalisée** : Gardez vos paramètres de connexion dans le fichier `db.properties`.

3. **Sécurité** : Ne committez jamais vos identifiants de base de données. Utilisez des variables d'environnement ou un fichier de configuration externe.

4. **Transactions** : Pour les opérations multiples, assurez-vous d'utiliser des transactions appropriées.


