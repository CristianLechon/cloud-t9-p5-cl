package uce.edu.api.config;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InfoInstancia {
    private static final String HOSTNAME;
    private static final String IP_ADDRESS;

    static {
        String host = "unknown-host";
        String ip = "0.0.0.0";
        try {
            InetAddress localHost = InetAddress.getLocalHost();
            host = localHost.getHostName();
            ip = localHost.getHostAddress();
        } catch (UnknownHostException ignored) {
        }
        HOSTNAME = host;
        IP_ADDRESS = ip;
    }

    public static String getHostname() {
        return HOSTNAME;
    }

    public static String getIpAddress() {
        return IP_ADDRESS;
    }
}
