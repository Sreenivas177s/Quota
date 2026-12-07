package com.quota.backend.common.api;

import org.springframework.http.ResponseEntity;

public interface RestDeleteable {
    ResponseEntity<Void> delete(long id, String version);
}
