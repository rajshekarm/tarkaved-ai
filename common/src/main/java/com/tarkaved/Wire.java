package com.tarkaved;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import com.fasterxml.jackson.databind.ObjectMapper;
public final class Wire implements AutoCloseable {
    public record Message(String type, String content) {}
    private final Socket socket;
    private final BufferedReader in;
    private final BufferedWriter out;
    private final ObjectMapper json = new ObjectMapper();
    public Wire(Socket socket) throws IOException {
        this.socket = socket; socket.setSoTimeout(180000);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
    }
    public void send(String type, String content) throws IOException {
        out.write(json.writeValueAsString(new Message(type, content))); out.newLine(); out.flush();
    }
    public Message receive() throws IOException {
        String line = in.readLine(); if (line == null) throw new EOFException();
        return json.readValue(line, Message.class);
    }
    public void close() throws IOException { socket.close(); }
    public static String env(String key, String fallback) { return System.getenv().getOrDefault(key, fallback); }
}
