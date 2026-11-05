package server;

import common.commands.Request;
import common.commands.Response;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.util.logging.Logger;

/**
 * server-side udp listener and reponder
 * receives serialized requests and sends back execution results
 */
public class ServerNetworkManager {
    private final DatagramChannel channel;

    private static final Logger logger = Logger.getLogger("ServerNetworkManager");

    /**
     * opens and binds a non-blocking udp channel to the specified port
     * @param port port number to listen on
     * @throws IOException if binding fails
     */
    public ServerNetworkManager(int port) throws IOException {
        this.channel = DatagramChannel.open();
        this.channel.configureBlocking(false);
        this.channel.bind(new InetSocketAddress(port));
        logger.info("Сетевой канал открыт на порту " + port);
    }

    /**
     * receives an incoming datagram and deserializes it into request object
     * attaches sender address for reply routing
     * @return deserialized request or null if no data available
     * @throws IOException if reading fails
     * @throws ClassNotFoundException if packet cannot be parsed
     */
    public Request receive() throws IOException, ClassNotFoundException {
        ByteBuffer buffer = ByteBuffer.allocate(65536);
        InetSocketAddress clientAddress = (InetSocketAddress) channel.receive(buffer);

        if (clientAddress == null) {
            return null;
        }

        logger.fine("Получены данные от: " + clientAddress);

        buffer.flip();
        byte[] data = new byte[buffer.remaining()];
        buffer.get(data);

        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            Request request = (Request) ois.readObject();
            request.setClientAddress(clientAddress);
            return request;
        } catch (ClassNotFoundException e) {
            logger.severe("Ошибка десериализации запроса: " + e.getMessage());
            throw e;
        }
    }

    /**
     * serializes a response and sends it back to the client address
     * @param response result wrapper to send
     * @param clientAddress destination for the datagram
     * @throws IOException if sending fails
     */
    public void send(Response response, InetSocketAddress clientAddress) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(response);
        }

        byte[] data = baos.toByteArray();
        ByteBuffer buffer = ByteBuffer.wrap(data);

        channel.send(buffer, clientAddress);

        logger.fine("Ответ успешно отправлен клиенту " + clientAddress);
    }

    public void close() throws IOException {
        channel.close();
        logger.info("Сетевой канал закрыт");
    }
}