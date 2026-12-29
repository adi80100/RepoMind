package com.example.demo.dto;

import java.time.Instant;
import java.util.UUID;

import com.example.demo.model.IndexStatus;

public record IndexStatusResponse(UUID repositoryId,
        IndexStatus indexStatus,
        int filesTotal,
        int filesProcessed,
        int chunkCount,
        Instant indexedAt,
        String errorMessage){
}