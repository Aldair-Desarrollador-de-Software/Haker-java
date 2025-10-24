package com.mycompany.haker;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class Haker {

    public static void main(String[] args) {
        // Pedir la URL al usuario
        String urlString = JOptionPane.showInputDialog("Ingresa la URL que deseas analizar:");

        if (urlString == null || urlString.isEmpty()) {
            JOptionPane.showMessageDialog(null, "URL no válida. Cerrando el programa.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Obtener la dirección IP
            InetAddress inetAddress = InetAddress.getByName(new URL(urlString).getHost());
            String ipAddress = inetAddress.getHostAddress();

            // Escanear puertos comunes
            scanPorts(ipAddress);

            // Obtener encabezados HTTP
            String serverType = getHeaderField(urlString, "Server");
            String xPoweredBy = getHeaderField(urlString, "X-Powered-By");
            String xFrameOptions = getHeaderField(urlString, "X-Frame-Options");
            String contentType = getHeaderField(urlString, "Content-Type");
            String contentLength = getHeaderField(urlString, "Content-Length");
            String connection = getHeaderField(urlString, "Connection");
            String date = getHeaderField(urlString, "Date");

            // Verificar si es un sitio WordPress
            boolean isWordPress = isWordPressSite(urlString);

            // Mostrar los resultados en una ventana
            showResults(urlString, ipAddress, serverType, xPoweredBy, xFrameOptions, contentType, contentLength, connection, date, isWordPress);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void scanPorts(String ipAddress) {
        int[] ports = {21, 22, 25, 53, 80, 110, 143, 443, 465, 587, 993, 995, 3306, 5432, 8080};
        StringBuilder result = new StringBuilder("Puertos abiertos:\n");

        for (int port : ports) {
            if (isPortOpen(ipAddress, port)) {
                result.append("Puerto ").append(port).append(" abierto\n");
            }
        }

        JOptionPane.showMessageDialog(null, result.toString(), "Escaneo de Puertos", JOptionPane.INFORMATION_MESSAGE);
    }

    private static boolean isPortOpen(String ipAddress, int port) {
        try (Socket socket = new Socket()) {
            socket.connect(new java.net.InetSocketAddress(ipAddress, port), 2000);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static String getHeaderField(String urlString, String headerName) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("HEAD");
            String headerValue = connection.getHeaderField(headerName);
            connection.disconnect();
            return headerValue != null ? headerValue : "No disponible";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    private static boolean isWordPressSite(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        try (BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
            String inputLine;
            StringBuilder content = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                content.append(inputLine);
            }
            // Buscar indicadores de WordPress en el contenido
            Pattern pattern = Pattern.compile("(wp-content|wp-includes|wordpress)", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(content.toString());
            return matcher.find();
        }
    }

    private static void showResults(String url, String ipAddress, String serverType, String xPoweredBy, String xFrameOptions, String contentType, String contentLength, String connection, String date, boolean isWordPress) {
        StringBuilder result = new StringBuilder();
        result.append("Análisis de la URL: ").append(url).append("\n\n");
        result.append("Dirección IP: ").append(ipAddress).append("\n");
        result.append("Tipo de Servidor: ").append(serverType).append("\n");
        result.append("X-Powered-By: ").append(xPoweredBy).append("\n");
        result.append("X-Frame-Options: ").append(xFrameOptions).append("\n");
        result.append("Content-Type: ").append(contentType).append("\n");
        result.append("Content-Length: ").append(contentLength).append("\n");
        result.append("Connection: ").append(connection).append("\n");
        result.append("Date: ").append(date).append("\n");
        result.append("Es un sitio WordPress: ").append(isWordPress).append("\n");

        JOptionPane.showMessageDialog(null, result.toString(), "Resultados del Análisis", JOptionPane.INFORMATION_MESSAGE);
    }
}