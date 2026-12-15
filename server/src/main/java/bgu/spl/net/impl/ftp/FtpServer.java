package bgu.spl.net.impl.ftp;

/**
 * Entry point of the FTP server.
 *
 * Usage:  FtpServer <port> <tpc|reactor>
 *   tpc     -> Server.threadPerClient(...)
 *   reactor -> Server.reactor(...)
 *
 * TODO (students): parse the arguments, create the Connections implementation,
 * and start the chosen server with FtpProtocol and FtpEncoderDecoder.
 */
public class FtpServer {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("usage: FtpServer <port> <tpc|reactor>");
            System.exit(1);
        }

        int port = Integer.parseInt(args[0]);
        String mode = args[1];

        // TODO: create the Connections implementation
        // TODO: if mode is "tpc" start Server.threadPerClient(...), if "reactor" start Server.reactor(...)
        System.out.println("TODO: FtpServer not implemented yet (port " + port + ", mode " + mode + ")");
    }
}
