# hello-back

API Java 8 / Spring Boot 2.7 qui renvoie un message lu dans PostgreSQL.

## Lancer

```bash
docker compose up -d
mvn spring-boot:run
```

## Tester (dans un deuxième terminal)

```bash
curl http://localhost:8080/api/message
```

Résultat attendu : `{"texte":"Hello Java"}`

## Changer le message

```bash
docker compose exec db psql -U hello -d hello -c "UPDATE message SET texte = 'Hello Titi' WHERE id = 1;"
```

## Arrêter la base

```bash
docker compose down
```

Avec `docker compose down -v`, les données sont aussi effacées et `db/init.sql` est rejoué au démarrage suivant.
