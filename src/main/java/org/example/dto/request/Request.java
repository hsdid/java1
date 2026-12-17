package org.example.dto.request;

public record Request<T>(
        T data
) {
}
