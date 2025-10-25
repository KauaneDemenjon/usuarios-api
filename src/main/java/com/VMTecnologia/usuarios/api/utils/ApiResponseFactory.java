package com.VMTecnologia.usuarios.api.utils;

import com.VMTecnologia.usuarios.api.model.dto.response.ApiResponse;
import org.springframework.stereotype.Component;

@Component
public class ApiResponseFactory {

    protected <T> ApiResponse<T> createApiResponse(T data) {
        ApiResponse<T> apiResponseDTO = new ApiResponse<>();
        if (data != null) apiResponseDTO.setData(data);
        return apiResponseDTO;
    }

    public <T> ApiResponse<T> getSuccess(T data, String message) {
        ApiResponse<T> apiResponseDTO = this.createApiResponse(data);

        apiResponseDTO.setMessage(message != null ? message : "Sucesso ao realizar operação");
        apiResponseDTO.setSuccess(true);

        return apiResponseDTO;
    }

    public <T> ApiResponse<T> getError(T data, String message) {
        ApiResponse<T> apiResponseDTO = this.createApiResponse(data);

        apiResponseDTO.setMessage(message != null ? message : "Sucesso ao realizar operação");
        apiResponseDTO.setSuccess(false);

        return apiResponseDTO;
    }

    public <T> ApiResponse<T> getSuccessMessage(String message) {
        return this.getSuccess(null, message);
    }

    public <T> ApiResponse<T> getSuccess(T data) {
        return this.getSuccess(data, null);
    }

    public <T> ApiResponse<T> getSuccess() {
        return this.getSuccess(null, null);
    }

    public <T> ApiResponse<T> getError(String message) {
        return this.getError(null, message);
    }

    public <T> ApiResponse<T> getError() {
        return this.getError(null, null);
    }
}
