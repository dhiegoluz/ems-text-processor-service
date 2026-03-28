package com.text.processor.text.processor.service.api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostInput {

    private UUID postId;
    private String title;
    private String body;
    private String author;
}
