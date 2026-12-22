kubectl run pg-check --rm -it --restart=Never \
  --image=postgres:15 \
  --env="PGPASSWORD=CloudLab2026!" \
  -- psql -h notes-db-mb.cnwm822syom6.eu-central-1.rds.amazonaws.com \
  -U dbadmin \
  -d postgres \
  -c "SELECT * FROM notes ORDER BY id DESC LIMIT 10;"
