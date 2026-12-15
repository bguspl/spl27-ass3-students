package bgu.spl.net.impl.ftp;

/**
 * Entry point of the FTP server.
 *
 * Usage:  FtpServer <port> <tpc|reactor>
 *   tpc     -> Server.threadPerClient(...)
 *   reactor -> Server.reactor(...)
 * Usage:  FtpServer report
 *   prints the report with FtpReport.printReport() and exits (no server is started)
 *
 * TODO (students): parse the arguments, create the Connections implementation,
 * and start the chosen server with FtpProtocol and FtpEncoderDecoder.
 */
public class FtpServer {

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("report")) {
            FtpReport.printReport();
            return;
        }

        if (args.length < 2) {
            System.out.println("usage: FtpServer <port> <tpc|reactor>  or  FtpServer report");
            System.exit(1);
        }

        int port = Integer.parseInt(args[0]);
        String mode = args[1];

        // TODO: create the Connections implementation
        // TODO: if mode is "tpc" start Server.threadPerClient(...), if "reactor" start Server.reactor(...)
        System.out.println("TODO: FtpServer not implemented yet (port " + port + ", mode " + mode + ")");
    }
}
