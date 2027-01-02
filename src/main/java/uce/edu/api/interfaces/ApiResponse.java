package uce.edu.api.interfaces;

import uce.edu.api.config.InfoInstancia;

public record ApiResponse<T>(
        String HOSTNAME,
        String IP,
        T data
) {
    public static <T> ApiResponse<T> of(T data) {
        return new ApiResponse<>(InfoInstancia.getHostname(), InfoInstancia.getIpAddress(), data);
    }
}
