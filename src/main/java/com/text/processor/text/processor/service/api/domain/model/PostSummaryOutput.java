package com.text.processor.text.processor.service.api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostSummaryOutput {

    private String id;
    private String title;
    private String summary;
    private String author;

}
