package bgu.spl.net.impl.ftp;

import bgu.spl.net.api.BidiMessagingProtocol;
import bgu.spl.net.srv.Connections;

public class FtpProtocol implements BidiMessagingProtocol<String> {

    @Override
    public void start(int connectionId, Connections<String> connections) {
        // TODO: implement
    }

    @Override
    public void process(String message) {
        // TODO: implement
    }

    @Override
    public boolean shouldTerminate() {
        // TODO: implement
        return false;
    }
}
