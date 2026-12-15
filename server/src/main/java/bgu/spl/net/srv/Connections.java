package bgu.spl.net.srv;

/**
 * Maps a unique connection id to every active client connected to the server.
 * This is part of the server pattern, not of the protocol: any protocol that
 * uses BidiMessagingProtocol can run on top of it.
 *
 * @param <T> the message type
 */
public interface Connections<T> {

    /**
     * Sends msg to the client represented by connectionId.
     *
     * @return true if the message was sent, false if no such client is connected
     */
    boolean send(int connectionId, T msg);

    /**
     * Removes the active client connectionId from the map.
     */
    void disconnect(int connectionId);
}
