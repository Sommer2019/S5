import os
import psycopg2
from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI()
DB_CFG = dict(
    host=os.getenv("DB_HOST", "postgres-managed"),
    port=5432,
    dbname=os.getenv("DB_NAME", "postgres"),
    user=os.getenv("DB_USER"),
    password=os.getenv("DB_PASS"),
)


def get_conn():
    conn = psycopg2.connect(**DB_CFG)
    with conn.cursor() as cur:
        cur.execute(
            "CREATE TABLE IF NOT EXISTS notes (id SERIAL PRIMARY KEY, text TEXT NOT NULL);"
        )
    conn.commit()
    return conn


class NoteIn(BaseModel):
    text: str


@app.get("/api/notes")
def list_notes():
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute("SELECT id, text FROM notes ORDER BY id DESC;")
        return [{"id": r[0], "text": r[1]} for r in cur.fetchall()]


@app.post("/api/notes")
def add_note(note: NoteIn):
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute("INSERT INTO notes (text) VALUES (%s);", (note.text,))
    return {"status": "saved"}
