# Scala Play Corpus App

Minimal Play Framework web server for the devcontainer setup evaluation corpus.

## Run

```bash
sbt -Dhttp.address=0.0.0.0 -Dhttp.port=${PORT:-9000} run
```

The server listens on `0.0.0.0:${PORT:-9000}`.

## Endpoints

- `GET /`
- `GET /healthz`
