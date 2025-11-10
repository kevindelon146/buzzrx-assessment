package com.project.medicine.coupans.be.models.generic;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class ApiResponse<T> {

    private int statusCode;
    private T data;
    private String message;
    private boolean success;
    private PaginationMeta pagination;

    public ApiResponse(HttpStatus status, T data, String message) {
        this.statusCode = status.value();
        this.data = data;
        this.message = message;
        success = true;
    }

    public ApiResponse(HttpStatus status, T data, String message, Boolean success) {
        this.statusCode = status.value();
        this.data = data;
        this.message = message;
        this.success = success;
    }

    public static <T> ApiResponse<T> success(HttpStatus status, String message) {
        return new ApiResponse<>(status, null, message);
    }

    public static <T> ApiResponse<T> success(T data, HttpStatus status, String message) {
        return new ApiResponse<>(status, data, message);
    }

    public static <T> ApiResponse<T> failure(T data, HttpStatus status, String message) {
        return new ApiResponse<>(status, data, message, false);
    }

    public static <T> ApiResponse<T> paged(Page<T> pageData, HttpStatus status, String message) {
        ApiResponse<T> response = new ApiResponse<>(status, (T) pageData.getContent(), message);
        response.setPagination(new PaginationMeta(
                pageData.getNumber(),
                pageData.getSize(),
                pageData.getTotalElements(),
                pageData.getTotalPages()
        ));
        return response;
    }

    @Getter
    @Setter
    public static class PaginationMeta {
        private int pageNumber;
        private int pageSize;
        private long totalElements;
        private int totalPages;

        public PaginationMeta(int pageNumber, int pageSize, long totalElements, int totalPages) {
            this.pageNumber = pageNumber;
            this.pageSize = pageSize;
            this.totalElements = totalElements;
            this.totalPages = totalPages;
        }
}}
