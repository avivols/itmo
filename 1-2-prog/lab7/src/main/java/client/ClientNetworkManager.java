package client;

import common.commands.Request;
import common.commands.Response;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;

public class ClientNetworkManager implements AutoCloseable {
    private final DatagramChannel channel;
    private static final int TIMEOUT_MS = 3000;
    private static final int POLL_INTERVAL_MS = 100;

    public ClientNetworkManager() throws IOException {
        channel = DatagramChannel.open();
        channel.configureBlocking(false);
    }

    public Response sendRequest(Request request, InetSocketAddress serverAddr)
            throws IOException, ClassNotFoundException {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(request);
        }
        ByteBuffer sendBuf = ByteBuffer.wrap(baos.toByteArray());
        channel.send(sendBuf, serverAddr);

        long deadline = System.currentTimeMillis() + TIMEOUT_MS;
        ByteBuffer receiveBuf = ByteBuffer.allocate(65507);

        while (System.currentTimeMillis() < deadline) {
            receiveBuf.clear();
            InetSocketAddress from = (InetSocketAddress) channel.receive(receiveBuf);

            if (from != null) {
                receiveBuf.flip();
                try (ObjectInputStream ois = new ObjectInputStream(
                        new ByteArrayInputStream(receiveBuf.array(), 0, receiveBuf.limit()))) {
                    return (Response) ois.readObject();
                }
            }

            try { Thread.sleep(POLL_INTERVAL_MS); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }

        throw new java.net.SocketTimeoutException("Сервер не ответил в течение " + (TIMEOUT_MS / 1000) + " сек.");
    }

    @Override
    public void close() throws IOException {
        if (channel != null && channel.isOpen()) {
            channel.close();
        }
    }
}