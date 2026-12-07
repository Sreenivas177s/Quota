package com.quota.backend.common.api;

import org.springframework.http.ResponseEntity;

public interface RestModifiable<T> {
    ResponseEntity<T> patch(T updatedData, long id, String version);
    ResponseEntity<T> put(T updatedData, long id, String version);

}
