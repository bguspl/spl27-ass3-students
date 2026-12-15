package bgu.spl.net.impl.ftp;

import bgu.spl.net.api.BidiMessagingProtocol;
import bgu.spl.net.srv.Connections;

/**
 * The FTP protocol logic for ONE client connection.
 * One instance is created per connection (by the server's protocol factory).
 *
 * See the instructions (main.tex, section 2) for the commands and replies.
 *
 * TODO (students): implement the protocol. Keep state for:
 *  - the connection id and the Connections object (from start())
 *  - the logged-in user (null when not logged in)
 *  - the pending STOR (the file name whose payload line is expected next)
 *
 * BCAST (main.tex, section 3.7, "Broadcast messages"): after a successful STOR or DELE, send
 * "BCAST add <path>" or "BCAST del <path>" through connections.send(id, msg) to every logged-in
 * client, including this one. Do not return BCAST lines from process().
 */
public class FtpProtocol implements BidiMessagingProtocol<String> {

    private int connectionId;
    private Connections<String> connections;
    private boolean shouldTerminate = false;

    @Override
    public void start(int connectionId, Connections<String> connections) {
        this.connectionId = connectionId;
        this.connections = connections;
    }

    @Override
    public void process(String message) {
        // TODO: parse the command (verb + optional argument), check the login state,
        //       execute it and send the reply with connections.send(connectionId, reply).
        //       For a STOR, the next incoming data block is the text of the file.
    }

    @Override
    public boolean shouldTerminate() {
        return shouldTerminate;
    }
}
