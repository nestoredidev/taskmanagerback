package com.app.jwt_security.utils.pagination;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import org.springframework.data.domain.Page;

import java.util.List;

@Builder
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PagedResponse<T> {
    @JsonProperty("code")
    private Integer code;

    @JsonProperty("message")
    private String message;

    @JsonProperty("content")
    private List<T> content;

    @JsonProperty("page")
    private Integer page;

    @JsonProperty("size")
    private Integer size;

    @JsonProperty("totalElements")
    private Long totalElements;

    @JsonProperty("totalPages")
    private Integer totalPages;

    @JsonProperty("first")
    private Boolean first;

    @JsonProperty("last")
    private Boolean last;

    @JsonProperty("hasNext")
    private Boolean hasNext;

    @JsonProperty("hasPrevious")
    private Boolean hasPrevious;

    // Metodo original para crear respuesta paginada completa
    public static <T> PagedResponse<T> fromPage(Page<T> page) {
        return PagedResponse.<T>builder()
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .build();
    }

    // Metodo para crear respuesta paginada con código y mensaje personalizados
    public static <T> PagedResponse<T> fromPage(Page<T> page, int code, String message) {
        return PagedResponse.<T>builder()
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .code(code)
                .message(message)
                .build();
    }

    // Metodo para respuestas de un solo elemento (sin datos de paginación)
    public static <T> PagedResponse<T> single(T data, int code, String message) {
        return PagedResponse.<T>builder()
                .content(List.of(data))
                .code(code)
                .message(message)
                .build();
    }

    // Metodo para respuestas de múltiples elementos sin paginación
    public static <T> PagedResponse<T> of(List<T> data, int code, String message) {
        return PagedResponse.<T>builder()
                .content(data)
                .code(code)
                .message(message)
                .build();
    }

    // Metodo para respuestas vacias con paginación
    public static <T> PagedResponse<T> empty(Page<?> page, int code, String message) {
        return PagedResponse.<T>builder()
                .content(List.of())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .hasNext(page.hasNext())
                .hasPrevious(page.hasPrevious())
                .code(code)
                .message(message)
                .build();
    }
}