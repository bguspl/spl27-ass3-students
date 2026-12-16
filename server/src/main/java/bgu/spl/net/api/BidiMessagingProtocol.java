package bgu.spl.net.api;

import bgu.spl.net.srv.Connections;

public interface BidiMessagingProtocol<T> {

    /**
     * Called once, before the first call to process.
     */
    void start(int connectionId, Connections<T> connections);

    void process(T message);

    /**
     * @return true if the connection should be terminated
     */
    boolean shouldTerminate();
}
