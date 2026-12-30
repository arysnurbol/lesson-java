# Java course workspace

Plan: [ROADMAP.md](ROADMAP.md). Current lesson: [lessons/07-jdbc-transfer.md](lessons/07-jdbc-transfer.md).

| Folder | What is in it |
|---|---|
| `lessons/` | Task for each lesson |
| `mini-apps/` | Week 1: `log-analyzer`, `lru-cache`, `bank-simulator` |
| `payflow/` | Main project, from week 2 |
| `docs/adr/` | Design decisions; copy `0000-template.md` |

## Commands

Run from this folder. `./mvnw` downloads Maven itself, so there is nothing to install.

```bash
./mvnw test                                        # all tests
./mvnw -pl mini-apps/log-analyzer test             # one module

podman-compose -f payflow/compose.yaml up -d       # start PostgreSQL
podman exec -it payflow_postgres_1 psql -U payflow # open a SQL console
podman-compose -f payflow/compose.yaml down        # stop it, data is kept

./mvnw -pl payflow/wallet-service spring-boot:run  # start wallet-service
```
