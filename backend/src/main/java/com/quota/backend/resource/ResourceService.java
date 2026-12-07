package com.quota.backend.resource;

import java.util.List;
import java.util.UUID;

import com.quota.backend.common.annotation.LogExecutedTime;
import org.springframework.stereotype.Service;

@Service 
public class ResourceService {
    @LogExecutedTime
    public List<Resource> getResources() {
        return ResourceRepository.getResources();
    }

    public Resource findById(UUID id){
        return ResourceRepository.getResourceById(id);
    }
}
