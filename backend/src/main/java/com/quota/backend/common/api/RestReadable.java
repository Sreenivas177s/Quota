package com.quota.backend.common.api;

import org.springframework.http.ResponseEntity;


public interface RestReadable<T> extends RestModifiable<T>, RestDeleteable {
    public ResponseEntity<T> get(long id, String version);
}

