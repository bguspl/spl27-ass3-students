package bgu.spl.net.impl.data;

public class Database {

    private static final String SQL_HOST = "127.0.0.1";
    private static final int SQL_PORT = 7778;

    private static class Instance {
        static final Database instance = new Database();
    }

    private Database() {
    }

    public static Database getInstance() {
        return Instance.instance;
    }

    // TODO: implement
}
