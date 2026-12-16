package bgu.spl.net.impl.ftp;

public class FtpServer {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("usage: FtpServer <port> <tpc|reactor>");
            System.exit(1);
        }

        int port = Integer.parseInt(args[0]);
        String mode = args[1];

        // TODO: implement
        System.out.println("FtpServer is not implemented yet (port " + port + ", mode " + mode + ")");
    }
}
