package bgu.spl.net.api;

import bgu.spl.net.srv.Connections;

/**
 * Replaces MessagingProtocol. Allows a protocol to send messages to other
 * clients through the Connections object (responses are sent via Connections,
 * not returned from process()).
 *
 * @param <T> the message type of the protocol
 */
public interface BidiMessagingProtocol<T> {

    /**
     * Initiates the protocol with the connection id of this client and the
     * server's Connections structure. start() must return before process()
     * is called for the first time.
     */
    void start(int connectionId, Connections<T> connections);

    /**
     * Processes a message received from this client. Responses are sent with
     * the send functions of the Connections object (if needed).
     */
    void process(T message);

    /**
     * @return true if the connection should be terminated
     */
    boolean shouldTerminate();
}
