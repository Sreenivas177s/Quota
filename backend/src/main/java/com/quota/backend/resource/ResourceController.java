package com.quota.backend.resource;

import com.quota.backend.common.api.RestCreateable;
import com.quota.backend.common.api.RestDeleteable;
import com.quota.backend.common.api.RestModifiable;
import com.quota.backend.common.api.RestReadable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/{version}/resources")
public class ResourceController implements RestCreateable<Resource>, RestReadable<Resource>, RestModifiable<Resource>, RestDeleteable {
    
    final ResourceService rService;

    ResourceController(ResourceService rService) {
        this.rService = rService;
    }

    @PostMapping
    @Override
    public ResponseEntity<Resource> create(@RequestBody Resource data, @PathVariable String version) {
        return null;
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<Resource> get(@PathVariable long id, @PathVariable String version) {
        return null;
    }

    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<Void> delete(@PathVariable long id, @PathVariable String version) {
        return null;
    }

    @PatchMapping("/{id}")
    @Override
    public ResponseEntity<Resource> patch(@RequestBody Resource updatedData, @PathVariable long id, @PathVariable String version) {
        return null;
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<Resource> put(@RequestBody Resource updatedData, @PathVariable long id, @PathVariable String version) {
        return null;
    }
}
