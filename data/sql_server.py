#!/usr/bin/env python3
"""
SQL server for the FTP assignment (SPL27 EX3, stage 3 - database integration).

This server is complete. It receives SQL strings from the Java server and executes them
on an SQLite database. You do not need to change it. The SQL strings that the Java server
sends are written by you (see main.tex, section 4.4).

Protocol:
  - Each request is ONE SQL statement, encoded in UTF-8 and terminated by a zero byte ('\\0').
  - Each reply is ONE message, encoded in UTF-8 and terminated by a zero byte.

Replies:
  SUCCESS                   -> a statement that does not return rows (INSERT, UPDATE, DELETE, CREATE...) succeeded
  SUCCESS\\n<row>\\n<row>...  -> a SELECT succeeded. Each row is its values joined with TAB ('\\t'),
                              and a NULL value is written as the text NULL
  ERROR:<message>           -> the statement failed

A statement is treated as a query when it starts with SELECT, and as a command otherwise.

IMPORTANT:
DO NOT CHANGE the server name, the database file name, the port, or the reply format above.
"""

import socket
import sqlite3
import sys
import threading


SERVER_NAME = "FTP_PYTHON_SQL_SERVER"  # DO NOT CHANGE!
DB_FILE = "ftp_server.db"              # DO NOT CHANGE!
DEFAULT_PORT = 7778

# One SQLite connection is shared by all client threads, so every use is protected by a lock.
_db_lock = threading.Lock()
_connection = None


def recv_null_terminated(sock: socket.socket, buffer: bytearray):
    """Returns the next zero-terminated message, or None when the client disconnected.
    'buffer' keeps bytes that arrived after the previous message."""
    while True:
        if 0 in buffer:
            end = buffer.index(0)
            msg = bytes(buffer[:end]).decode("utf-8", errors="replace")
            del buffer[:end + 1]
            return msg
        chunk = sock.recv(4096)
        if not chunk:
            return None
        buffer.extend(chunk)


def init_database():
    """Opens the SQLite database file (created if it does not exist)."""
    global _connection
    _connection = sqlite3.connect(DB_FILE, check_same_thread=False)
    _connection.execute("PRAGMA foreign_keys = ON")
    _connection.commit()
    print(f"[{SERVER_NAME}] Database opened: {DB_FILE}")


def execute_sql_command(sql_command: str) -> str:
    """Executes a statement that does not return rows and commits it."""
    with _db_lock:
        try:
            _connection.execute(sql_command)
            _connection.commit()
            return "SUCCESS"
        except sqlite3.Error as e:
            _connection.rollback()
            return f"ERROR:{e}"


def execute_sql_query(sql_query: str) -> str:
    """Executes a SELECT and returns the rows in the reply format described above."""
    with _db_lock:
        try:
            rows = _connection.execute(sql_query).fetchall()
        except sqlite3.Error as e:
            return f"ERROR:{e}"

    lines = ["SUCCESS"]
    for row in rows:
        lines.append("\t".join("NULL" if value is None else str(value) for value in row))
    return "\n".join(lines)


def execute_sql(sql: str) -> str:
    """Chooses between a query and a command according to the first keyword."""
    if sql.lstrip().upper().startswith("SELECT"):
        return execute_sql_query(sql)
    return execute_sql_command(sql)


def handle_client(client_socket: socket.socket, addr):
    print(f"[{SERVER_NAME}] Client connected from {addr}")
    buffer = bytearray()

    try:
        while True:
            sql = recv_null_terminated(client_socket, buffer)
            if sql is None:
                break

            print(f"[{SERVER_NAME}] Received:")
            print(sql)

            reply = execute_sql(sql)
            client_socket.sendall(reply.encode("utf-8") + b"\0")

    except Exception as e:
        print(f"[{SERVER_NAME}] Error handling client {addr}: {e}")
    finally:
        try:
            client_socket.close()
        except Exception:
            pass
        print(f"[{SERVER_NAME}] Client {addr} disconnected")


def start_server(host="127.0.0.1", port=DEFAULT_PORT):
    server_socket = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
    server_socket.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)

    try:
        server_socket.bind((host, port))
        server_socket.listen(5)
        print(f"[{SERVER_NAME}] Server started on {host}:{port}")
        print(f"[{SERVER_NAME}] Waiting for connections...")

        while True:
            client_socket, addr = server_socket.accept()
            t = threading.Thread(
                target=handle_client,
                args=(client_socket, addr),
                daemon=True
            )
            t.start()

    except KeyboardInterrupt:
        print(f"\n[{SERVER_NAME}] Shutting down server...")
    finally:
        try:
            server_socket.close()
        except Exception:
            pass


if __name__ == "__main__":
    port = DEFAULT_PORT
    if len(sys.argv) > 1:
        raw_port = sys.argv[1].strip()
        try:
            port = int(raw_port)
        except ValueError:
            print(f"Invalid port '{raw_port}', falling back to default {port}")

    init_database()
    start_server(port=port)
