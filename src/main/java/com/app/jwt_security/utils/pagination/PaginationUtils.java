package com.app.jwt_security.utils.pagination;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;


public class PaginationUtils {
    public static Pageable createPageable(int page, int size) {
        return PageRequest.of(page, size);
    }

    public static Pageable createPageable(int page, int size, String sortBy) {
        return PageRequest.of(page, size, Sort.by(sortBy));
    }

    public static Pageable createPageable(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return PageRequest.of(page, size, sort);
    }

    public static <T> PagedResponse<T> createResponse(Page<T> page) {
        return PagedResponse.<T>fromPage(page);
    }

    public static <T> PagedResponse<T> createResponse(T data, String message, int code) {
        return PagedResponse.<T>single(data, code, message);
    }
}
