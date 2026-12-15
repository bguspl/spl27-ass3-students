package bgu.spl.net.impl.ftp;

/**
 * Prints the server report in the terminal.
 *
 * Started by:  FtpServer report   (the only argument is the string "report")
 *
 * The report uses SQL queries only, sent through the Database helper to the SQL server.
 * It must not scan the in-memory structures of the server.
 *
 * TODO (students): run the SELECT queries and print the rows:
 *   - the list of the registered users
 *   - for each user, the login history (login time and logout time)
 *   - for each user, the file names uploaded with STOR
 */
public class FtpReport {

    public static void printReport() {
        // TODO: implement the report using the Database helper
        System.out.println("TODO: FtpReport not implemented yet");
    }
}
