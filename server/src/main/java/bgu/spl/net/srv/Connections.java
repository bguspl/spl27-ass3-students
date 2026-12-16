package bgu.spl.net.srv;

public interface Connections<T> {

    /**
     * @return false if there is no active client with this id
     */
    boolean send(int connectionId, T msg);

    void disconnect(int connectionId);
}
