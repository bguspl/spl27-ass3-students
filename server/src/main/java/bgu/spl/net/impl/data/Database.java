package bgu.spl.net.impl.data;

/**
 * Server-side access to the SQL server (data/sql_server.py).
 *
 * The Python SQL server is provided. It listens on 127.0.0.1:7778. Each request is ONE SQL
 * statement terminated by a zero byte ('\0'); the reply is one message terminated by a zero byte:
 * "SUCCESS" (optionally followed by one line per row, values separated by TAB, NULL written as
 * NULL) or "ERROR:<message>". See main.tex, section 4.4.
 *
 * TODO (students):
 *  - a single helper function that sends one SQL string to the Python server and returns the reply
 *    (keep all socket code in this one place)
 *  - the CREATE TABLE statements of your schema, sent when the server starts
 *  - the SQL strings for: registering a user, looking up a user, recording a login, recording a logout,
 *    recording an uploaded file
 *  - escape every value that goes into an SQL string: a single quote (') must be written as ('')
 */
public class Database {

    private static final String SQL_HOST = "127.0.0.1";
    private static final int SQL_PORT = 7778;

    private Database() {
        // TODO: anything that must be initialized once
    }

    public static Database getInstance() {
        return Instance.instance;
    }

    // TODO: add the methods described above

    private static class Instance {
        static final Database instance = new Database();
    }
}
