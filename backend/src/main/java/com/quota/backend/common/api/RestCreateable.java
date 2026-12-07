package com.quota.backend.common.api;

import org.springframework.http.ResponseEntity;

public interface RestCreateable<T> {
    ResponseEntity<T> create(T data, String version);
}
