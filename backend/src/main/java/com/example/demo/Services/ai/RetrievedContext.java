package com.example.demo.Services.ai;

import java.util.List;

import com.example.demo.dto.CitationDto;

public record RetrievedContext(
        List<CitationDto> citations,
        String contextText) {
}