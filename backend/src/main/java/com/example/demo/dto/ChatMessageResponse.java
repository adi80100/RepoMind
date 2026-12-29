package com.example.demo.dto;



import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.example.demo.model.MessageRole;



public record ChatMessageResponse(
        UUID id,
        MessageRole role,
        String content,
        List<CitationDto> citations,
        Instant createdAt) {
}